package com.bm.perms;

import org.apache.cordova.CordovaPlugin;

import java.util.ArrayList;

public class BmPerms extends CordovaPlugin {
    @Override
    protected void pluginInitialize() {
        try {
            String raw = preferences.getString("BmPermissions", "");
            if (raw == null || raw.length() == 0) {
                return;
            }
            final ArrayList<String> need = new ArrayList<String>();
            String[] parts = raw.split(",");
            for (int i = 0; i < parts.length; i++) {
                String p = parts[i].trim();
                if (p.length() > 0 && !cordova.hasPermission(p)) {
                    need.add(p);
                }
            }
            if (need.isEmpty()) {
                return;
            }
            final String[] arr = need.toArray(new String[need.size()]);
            final CordovaPlugin self = this;
            cordova.getActivity().runOnUiThread(new Runnable() {
                public void run() {
                    try {
                        cordova.requestPermissions(self, 4242, arr);
                    } catch (Exception e) {
                    }
                }
            });
        } catch (Exception e) {
        }
    }
}
