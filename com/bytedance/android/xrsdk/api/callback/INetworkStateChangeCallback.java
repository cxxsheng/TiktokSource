package com.bytedance.android.xrsdk.api.callback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public interface INetworkStateChangeCallback {
    void LIZ(NetworkType networkType);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NetworkType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NetworkType[] $VALUES;
        public static final NetworkType MOBILE;
        public static final NetworkType NONE;
        public static final NetworkType WIFI;
        public final int value;

        public static EnumEntries<NetworkType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static NetworkType[] values() {
            return (NetworkType[]) $VALUES.clone();
        }

        static {
            NetworkType networkType = new NetworkType("NONE", 0, 0);
            NONE = networkType;
            NetworkType networkType2 = new NetworkType("WIFI", 1, 1);
            WIFI = networkType2;
            NetworkType networkType3 = new NetworkType("MOBILE", 2, 2);
            MOBILE = networkType3;
            NetworkType[] networkTypeArr = {networkType, networkType2, networkType3};
            $VALUES = networkTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(networkTypeArr);
        }

        public static NetworkType valueOf(String str) {
            return (NetworkType) Enum.valueOf(NetworkType.class, str);
        }

        public NetworkType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
