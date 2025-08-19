package com.bytedance.ies.im.core.api.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class NetworkType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetworkType[] $VALUES;
    public static final NetworkType MOBILE;
    public static final NetworkType UNKNOWN;
    public static final NetworkType WIFI;

    public static EnumEntries<NetworkType> getEntries() {
        return $ENTRIES;
    }

    public static NetworkType[] values() {
        return (NetworkType[]) $VALUES.clone();
    }

    static {
        NetworkType networkType = new NetworkType("WIFI", 0);
        WIFI = networkType;
        NetworkType networkType2 = new NetworkType("MOBILE", 1);
        MOBILE = networkType2;
        NetworkType networkType3 = new NetworkType("UNKNOWN", 2);
        UNKNOWN = networkType3;
        NetworkType[] networkTypeArr = {networkType, networkType2, networkType3};
        $VALUES = networkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(networkTypeArr);
    }

    public static NetworkType valueOf(String str) {
        return (NetworkType) Enum.valueOf(NetworkType.class, str);
    }

    public NetworkType(String str, int i) {
    }
}
