package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ClientEnableTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClientEnableTabType[] $VALUES;
    public static final ClientEnableTabType BOTTOM_BAR;
    public static final ClientEnableTabType TOP_AND_BOTTOM_BAR;
    public static final ClientEnableTabType TOP_BAR;

    public static EnumEntries<ClientEnableTabType> getEntries() {
        return $ENTRIES;
    }

    public static ClientEnableTabType[] values() {
        return (ClientEnableTabType[]) $VALUES.clone();
    }

    static {
        ClientEnableTabType clientEnableTabType = new ClientEnableTabType("TOP_BAR", 0);
        TOP_BAR = clientEnableTabType;
        ClientEnableTabType clientEnableTabType2 = new ClientEnableTabType("BOTTOM_BAR", 1);
        BOTTOM_BAR = clientEnableTabType2;
        ClientEnableTabType clientEnableTabType3 = new ClientEnableTabType("TOP_AND_BOTTOM_BAR", 2);
        TOP_AND_BOTTOM_BAR = clientEnableTabType3;
        ClientEnableTabType[] clientEnableTabTypeArr = {clientEnableTabType, clientEnableTabType2, clientEnableTabType3};
        $VALUES = clientEnableTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clientEnableTabTypeArr);
    }

    public static ClientEnableTabType valueOf(String str) {
        return (ClientEnableTabType) Enum.valueOf(ClientEnableTabType.class, str);
    }

    public ClientEnableTabType(String str, int i) {
    }
}
