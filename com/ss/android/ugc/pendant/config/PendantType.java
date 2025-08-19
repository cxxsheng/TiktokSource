package com.ss.android.ugc.pendant.config;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class PendantType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PendantType[] $VALUES;
    public static final PendantType COUNT_DOWN;
    public static final PendantType DEFAULT_VIDEO;
    public static final PendantType ECOM;
    public static final PendantType E_COMMERCE_2;
    public static final PendantType NEW_GIFT;
    public static final PendantType NONE;
    public static final PendantType PLAYLET_VIDEO_PLAY;
    public static final PendantType SHOPPING_ALLOWANCE;
    public static final PendantType SHOPPING_INNER;
    public static final PendantType TOPVIEW;
    public static final PendantType VIDEO;
    public final String key;

    public static EnumEntries<PendantType> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static PendantType[] values() {
        return (PendantType[]) $VALUES.clone();
    }

    static {
        PendantType pendantType = new PendantType("NONE", 0, "none");
        NONE = pendantType;
        PendantType pendantType2 = new PendantType("VIDEO", 1, UGCMonitor.TYPE_VIDEO);
        VIDEO = pendantType2;
        PendantType pendantType3 = new PendantType("ECOM", 2, "ecom");
        ECOM = pendantType3;
        PendantType pendantType4 = new PendantType("TOPVIEW", 3, "topview");
        TOPVIEW = pendantType4;
        PendantType pendantType5 = new PendantType("COUNT_DOWN", 4, "countdown");
        COUNT_DOWN = pendantType5;
        PendantType pendantType6 = new PendantType("E_COMMERCE_2", 5, "ecom_newbie_read_bubble");
        E_COMMERCE_2 = pendantType6;
        PendantType pendantType7 = new PendantType("NEW_GIFT", 6, "new_gift");
        NEW_GIFT = pendantType7;
        PendantType pendantType8 = new PendantType("SHOPPING_ALLOWANCE", 7, "shopping_allowance");
        SHOPPING_ALLOWANCE = pendantType8;
        PendantType pendantType9 = new PendantType("SHOPPING_INNER", 8, "shopping_inner");
        SHOPPING_INNER = pendantType9;
        PendantType pendantType10 = new PendantType("PLAYLET_VIDEO_PLAY", 9, "playlet_video");
        PLAYLET_VIDEO_PLAY = pendantType10;
        PendantType pendantType11 = new PendantType("DEFAULT_VIDEO", 10, "default_video");
        DEFAULT_VIDEO = pendantType11;
        PendantType[] pendantTypeArr = {pendantType, pendantType2, pendantType3, pendantType4, pendantType5, pendantType6, pendantType7, pendantType8, pendantType9, pendantType10, pendantType11};
        $VALUES = pendantTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pendantTypeArr);
    }

    public static PendantType valueOf(String str) {
        return (PendantType) Enum.valueOf(PendantType.class, str);
    }

    public PendantType(String str, int i, String str2) {
        this.key = str2;
    }
}
