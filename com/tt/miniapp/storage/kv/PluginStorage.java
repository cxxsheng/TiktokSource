package com.tt.miniapp.storage.kv;

import com.xiaomi.clientreport.data.Config;

/* loaded from: classes30.dex */
public class PluginStorage extends AbsKVStorage {
    public PluginStorage(String str) {
        super(str, "tma_plugin_storage_", 10485760L, Config.DEFAULT_MAX_FILE_LENGTH);
    }
}
