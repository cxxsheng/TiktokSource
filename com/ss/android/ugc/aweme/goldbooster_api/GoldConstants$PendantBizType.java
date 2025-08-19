package com.ss.android.ugc.aweme.goldbooster_api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GoldConstants$PendantBizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GoldConstants$PendantBizType[] $VALUES;
    public static final GoldConstants$PendantBizType DEFAULT;
    public static final GoldConstants$PendantBizType UN_ACTIVATE;
    public final String type;

    public static EnumEntries<GoldConstants$PendantBizType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static GoldConstants$PendantBizType[] values() {
        return (GoldConstants$PendantBizType[]) $VALUES.clone();
    }

    static {
        GoldConstants$PendantBizType goldConstants$PendantBizType = new GoldConstants$PendantBizType("DEFAULT", 0, "default");
        DEFAULT = goldConstants$PendantBizType;
        GoldConstants$PendantBizType goldConstants$PendantBizType2 = new GoldConstants$PendantBizType("UN_ACTIVATE", 1, "unlogin");
        UN_ACTIVATE = goldConstants$PendantBizType2;
        GoldConstants$PendantBizType[] goldConstants$PendantBizTypeArr = {goldConstants$PendantBizType, goldConstants$PendantBizType2};
        $VALUES = goldConstants$PendantBizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(goldConstants$PendantBizTypeArr);
    }

    public static GoldConstants$PendantBizType valueOf(String str) {
        return (GoldConstants$PendantBizType) Enum.valueOf(GoldConstants$PendantBizType.class, str);
    }

    public GoldConstants$PendantBizType(String str, int i, String str2) {
        this.type = str2;
    }
}
