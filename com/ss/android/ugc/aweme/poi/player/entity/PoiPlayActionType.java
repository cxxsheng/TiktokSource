package com.ss.android.ugc.aweme.poi.player.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class PoiPlayActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PoiPlayActionType[] $VALUES;
    public static final PoiPlayActionType AUTO_PLAY;
    public static final PoiPlayActionType MANUAL_PLAY;
    public static final PoiPlayActionType SLIDE;
    public static final PoiPlayActionType UNKNOWN;
    public final String type;

    public static EnumEntries<PoiPlayActionType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static PoiPlayActionType[] values() {
        return (PoiPlayActionType[]) $VALUES.clone();
    }

    static {
        PoiPlayActionType poiPlayActionType = new PoiPlayActionType("AUTO_PLAY", 0, "auto_play");
        AUTO_PLAY = poiPlayActionType;
        PoiPlayActionType poiPlayActionType2 = new PoiPlayActionType("MANUAL_PLAY", 1, "manual_play");
        MANUAL_PLAY = poiPlayActionType2;
        PoiPlayActionType poiPlayActionType3 = new PoiPlayActionType("SLIDE", 2, "slide");
        SLIDE = poiPlayActionType3;
        PoiPlayActionType poiPlayActionType4 = new PoiPlayActionType("UNKNOWN", 3, "unknown");
        UNKNOWN = poiPlayActionType4;
        PoiPlayActionType[] poiPlayActionTypeArr = {poiPlayActionType, poiPlayActionType2, poiPlayActionType3, poiPlayActionType4};
        $VALUES = poiPlayActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(poiPlayActionTypeArr);
    }

    public static PoiPlayActionType valueOf(String str) {
        return (PoiPlayActionType) Enum.valueOf(PoiPlayActionType.class, str);
    }

    public PoiPlayActionType(String str, int i, String str2) {
        this.type = str2;
    }
}
