package com.bytedance.android.livesdkapi.host;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HostDataKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HostDataKey[] $VALUES;
    public static final HostDataKey NETWORK_QUALITY;

    public static EnumEntries<HostDataKey> getEntries() {
        return $ENTRIES;
    }

    public static HostDataKey[] values() {
        return (HostDataKey[]) $VALUES.clone();
    }

    static {
        HostDataKey hostDataKey = new HostDataKey();
        NETWORK_QUALITY = hostDataKey;
        HostDataKey[] hostDataKeyArr = {hostDataKey};
        $VALUES = hostDataKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hostDataKeyArr);
    }

    public static HostDataKey valueOf(String str) {
        return (HostDataKey) Enum.valueOf(HostDataKey.class, str);
    }
}
