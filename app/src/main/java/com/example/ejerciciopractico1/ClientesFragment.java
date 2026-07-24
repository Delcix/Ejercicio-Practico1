package com.example.ejerciciopractico1;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class ClientesFragment extends Fragment {

    private final List<ClientItem> allClients = new ArrayList<>();
    private final List<ClientItem> filteredClients = new ArrayList<>();
    private final List<String> clientNames = new ArrayList<>();

    private ClientListAdapter clientsListAdapter;
    private TextView txtNoClients;

    public ClientesFragment() {
        super(R.layout.fragment_clientes);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        MaterialAutoCompleteTextView autoCompleteClientes = view.findViewById(R.id.autoCompleteClientes);
        ListView listClientes = view.findViewById(R.id.listClientes);
        txtNoClients = view.findViewById(R.id.txtNoClients);

        loadClients();

        clientsListAdapter = new ClientListAdapter(
                requireContext(),
                filteredClients
        );
        listClientes.setAdapter(clientsListAdapter);

        ArrayAdapter<String> dropDownAdapter = new ArrayAdapter<>(
                requireContext(),
                R.layout.item_client_dropdown,
                R.id.txtClientDropdown,
                clientNames
        );
        autoCompleteClientes.setAdapter(dropDownAdapter);
        autoCompleteClientes.setThreshold(1);

        autoCompleteClientes.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterClients(s == null ? "" : s.toString().trim());
                if (autoCompleteClientes.hasFocus()) {
                    autoCompleteClientes.showDropDown();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        autoCompleteClientes.setOnItemClickListener((parent, v, position, id) -> {
            String selected = dropDownAdapter.getItem(position);
            if (selected != null) {
                autoCompleteClientes.setText(selected, false);
                autoCompleteClientes.setSelection(selected.length());
                filterClients(selected);
            }
        });

        filterClients("");
    }

    private void loadClients() {
        allClients.clear();
        allClients.addAll(Arrays.asList(
                new ClientItem(getString(R.string.client_name_1), getString(R.string.client_description_1)),
                new ClientItem(getString(R.string.client_name_2), getString(R.string.client_description_2)),
                new ClientItem(getString(R.string.client_name_3), getString(R.string.client_description_3)),
                new ClientItem(getString(R.string.client_name_4), getString(R.string.client_description_4)),
                new ClientItem(getString(R.string.client_name_5), getString(R.string.client_description_5)),
                new ClientItem(getString(R.string.client_name_6), getString(R.string.client_description_6)),
                new ClientItem(getString(R.string.client_name_7), getString(R.string.client_description_7)),
                new ClientItem(getString(R.string.client_name_8), getString(R.string.client_description_8))
        ));

        Collections.sort(allClients, Comparator.comparing(item -> item.name.toLowerCase(Locale.ROOT)));

        clientNames.clear();
        for (ClientItem client : allClients) {
            clientNames.add(client.name);
        }
    }

    private void filterClients(String query) {
        filteredClients.clear();

        if (query.isEmpty()) {
            filteredClients.addAll(allClients);
        } else {
            String queryLower = query.toLowerCase(Locale.ROOT);
            for (ClientItem client : allClients) {
                if (client.matches(queryLower)) {
                    filteredClients.add(client);
                }
            }
        }

        clientsListAdapter.notifyDataSetChanged();
        txtNoClients.setVisibility(filteredClients.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private static class ClientItem {
        private final String name;
        private final String description;

        private ClientItem(String name, String description) {
            this.name = name;
            this.description = description;
        }

        private boolean matches(String queryLower) {
            return name.toLowerCase(Locale.ROOT).contains(queryLower)
                    || description.toLowerCase(Locale.ROOT).contains(queryLower);
        }
    }

    private class ClientListAdapter extends ArrayAdapter<ClientItem> {
        private final LayoutInflater inflater;

        private ClientListAdapter(@NonNull android.content.Context context, @NonNull List<ClientItem> items) {
            super(context, 0, items);
            inflater = LayoutInflater.from(context);
        }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            View itemView = convertView;
            if (itemView == null) {
                itemView = inflater.inflate(R.layout.item_client, parent, false);
            }

            ClientItem client = getItem(position);
            if (client != null) {
                TextView txtClientName = itemView.findViewById(R.id.txtClientName);
                TextView txtClientDescription = itemView.findViewById(R.id.txtClientDescription);
                txtClientName.setText(client.name);
                txtClientDescription.setText(client.description);
            }

            return itemView;
        }
    }
}
