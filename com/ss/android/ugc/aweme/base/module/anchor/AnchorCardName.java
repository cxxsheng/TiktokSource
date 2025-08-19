package com.ss.android.ugc.aweme.base.module.anchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class AnchorCardName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorCardName[] $VALUES;
    public static final AnchorCardName GROUP_ON;
    public static final AnchorCardName MICRO_APP;
    public static final AnchorCardName MICRO_GAME;
    public static final AnchorCardName POI;
    public static final AnchorCardName POI_LIST;
    public final String value;

    public static EnumEntries<AnchorCardName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AnchorCardName[] values() {
        return (AnchorCardName[]) $VALUES.clone();
    }

    static {
        AnchorCardName anchorCardName = new AnchorCardName("POI", 0, "poi");
        POI = anchorCardName;
        AnchorCardName anchorCardName2 = new AnchorCardName("MICRO_GAME", 1, "anchor_micro_game");
        MICRO_GAME = anchorCardName2;
        AnchorCardName anchorCardName3 = new AnchorCardName("MICRO_APP", 2, "anchor_micro_app");
        MICRO_APP = anchorCardName3;
        AnchorCardName anchorCardName4 = new AnchorCardName("GROUP_ON", 3, "anchor_groupon");
        GROUP_ON = anchorCardName4;
        AnchorCardName anchorCardName5 = new AnchorCardName("POI_LIST", 4, "anchor_poi_list");
        POI_LIST = anchorCardName5;
        AnchorCardName[] anchorCardNameArr = {anchorCardName, anchorCardName2, anchorCardName3, anchorCardName4, anchorCardName5};
        $VALUES = anchorCardNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorCardNameArr);
    }

    public static AnchorCardName valueOf(String str) {
        return (AnchorCardName) Enum.valueOf(AnchorCardName.class, str);
    }

    public AnchorCardName(String str, int i, String str2) {
        this.value = str2;
    }
}
