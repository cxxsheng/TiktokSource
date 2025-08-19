package com.ss.android.ugc.aweme.closefriends.browse;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class GuidePanelViewType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuidePanelViewType[] $VALUES;
    public static final GuidePanelViewType TYPE_1;
    public static final GuidePanelViewType TYPE_2;

    public static EnumEntries<GuidePanelViewType> getEntries() {
        return $ENTRIES;
    }

    public static GuidePanelViewType[] values() {
        return (GuidePanelViewType[]) $VALUES.clone();
    }

    static {
        GuidePanelViewType guidePanelViewType = new GuidePanelViewType("TYPE_1", 0);
        TYPE_1 = guidePanelViewType;
        GuidePanelViewType guidePanelViewType2 = new GuidePanelViewType("TYPE_2", 1);
        TYPE_2 = guidePanelViewType2;
        GuidePanelViewType[] guidePanelViewTypeArr = {guidePanelViewType, guidePanelViewType2};
        $VALUES = guidePanelViewTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guidePanelViewTypeArr);
    }

    public static GuidePanelViewType valueOf(String str) {
        return (GuidePanelViewType) Enum.valueOf(GuidePanelViewType.class, str);
    }

    public GuidePanelViewType(String str, int i) {
    }
}
