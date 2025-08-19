package com.ss.android.ugc.aweme.fund.transfer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelType[] $VALUES;
    public static final PanelType DETAIL;
    public static final PanelType GROUP_THIRDPARTY;
    public static final PanelType RECEIVER_UNRECEIVE;
    public static final PanelType SENDER_UNRECEIVE;
    public static final PanelType UNINITIALIZED;

    public static EnumEntries<PanelType> getEntries() {
        return $ENTRIES;
    }

    public static PanelType[] values() {
        return (PanelType[]) $VALUES.clone();
    }

    static {
        PanelType panelType = new PanelType("UNINITIALIZED", 0);
        UNINITIALIZED = panelType;
        PanelType panelType2 = new PanelType("SENDER_UNRECEIVE", 1);
        SENDER_UNRECEIVE = panelType2;
        PanelType panelType3 = new PanelType("RECEIVER_UNRECEIVE", 2);
        RECEIVER_UNRECEIVE = panelType3;
        PanelType panelType4 = new PanelType("DETAIL", 3);
        DETAIL = panelType4;
        PanelType panelType5 = new PanelType("GROUP_THIRDPARTY", 4);
        GROUP_THIRDPARTY = panelType5;
        PanelType[] panelTypeArr = {panelType, panelType2, panelType3, panelType4, panelType5};
        $VALUES = panelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelTypeArr);
    }

    public static PanelType valueOf(String str) {
        return (PanelType) Enum.valueOf(PanelType.class, str);
    }

    public PanelType(String str, int i) {
    }
}
