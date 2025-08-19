package com.bytedance.applog.isolate;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class DataIsolateKey {
    public static final /* synthetic */ DataIsolateKey[] $VALUES;
    public static final DataIsolateKey USER_ID;
    public final String key = "user_id";

    public String getKey() {
        return this.key;
    }

    static {
        DataIsolateKey dataIsolateKey = new DataIsolateKey();
        USER_ID = dataIsolateKey;
        $VALUES = new DataIsolateKey[]{dataIsolateKey};
    }

    public static DataIsolateKey[] values() {
        return (DataIsolateKey[]) $VALUES.clone();
    }

    public static DataIsolateKey valueOf(String str) {
        return (DataIsolateKey) Enum.valueOf(DataIsolateKey.class, str);
    }

    public static DataIsolateKey fromKey(String str) {
        for (DataIsolateKey dataIsolateKey : values()) {
            if (dataIsolateKey.getKey().equals(str)) {
                return dataIsolateKey;
            }
        }
        return null;
    }
}
