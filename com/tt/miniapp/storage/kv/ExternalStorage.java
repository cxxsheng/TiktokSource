package com.tt.miniapp.storage.kv;

import com.xiaomi.clientreport.data.Config;

/* loaded from: classes30.dex */
public class ExternalStorage extends AbsKVStorage {
    public ExternalStorage(String str) {
        super(str, "tma_storage_", 10485760L, Config.DEFAULT_MAX_FILE_LENGTH);
    }
}
