package com.ss.android.ugc.aweme.dislike.demension;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PanelViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelViewType[] $VALUES;
    public static final PanelViewType TYPE_V1;
    public static final PanelViewType TYPE_V2;
    public static final PanelViewType TYPE_V3;

    public static EnumEntries<PanelViewType> getEntries() {
        return $ENTRIES;
    }

    public static PanelViewType[] values() {
        return (PanelViewType[]) $VALUES.clone();
    }

    static {
        PanelViewType panelViewType = new PanelViewType("TYPE_V1", 0);
        TYPE_V1 = panelViewType;
        PanelViewType panelViewType2 = new PanelViewType("TYPE_V2", 1);
        TYPE_V2 = panelViewType2;
        PanelViewType panelViewType3 = new PanelViewType("TYPE_V3", 2);
        TYPE_V3 = panelViewType3;
        PanelViewType[] panelViewTypeArr = {panelViewType, panelViewType2, panelViewType3};
        $VALUES = panelViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelViewTypeArr);
    }

    public static PanelViewType valueOf(String str) {
        return (PanelViewType) Enum.valueOf(PanelViewType.class, str);
    }

    public PanelViewType(String str, int i) {
    }
}
