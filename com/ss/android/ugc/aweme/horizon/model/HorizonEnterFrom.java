package com.ss.android.ugc.aweme.horizon.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class HorizonEnterFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HorizonEnterFrom[] $VALUES;
    public static final HorizonEnterFrom FEED = new HorizonEnterFrom("FEED", 0);
    public static final HorizonEnterFrom DETAIL = new HorizonEnterFrom("DETAIL", 1);
    public static final HorizonEnterFrom SEARCH = new HorizonEnterFrom("SEARCH", 2);
    public static final HorizonEnterFrom GAME_PROMOTE = new HorizonEnterFrom("GAME_PROMOTE", 3);
    public static final HorizonEnterFrom PIP = new HorizonEnterFrom("PIP", 4);
    public static final HorizonEnterFrom DPP_SC = new HorizonEnterFrom("DPP_SC", 5);
    public static final HorizonEnterFrom FLOW_DETAIL = new HorizonEnterFrom("FLOW_DETAIL", 6);
    public static final HorizonEnterFrom FEED_PIP = new HorizonEnterFrom("FEED_PIP", 7);
    public static final HorizonEnterFrom C2_FEED_PIP = new HorizonEnterFrom("C2_FEED_PIP", 8);
    public static final HorizonEnterFrom FOLLOW_NEW_FEED = new HorizonEnterFrom("FOLLOW_NEW_FEED", 9);
    public static final HorizonEnterFrom COMPILATION_FLOW = new HorizonEnterFrom("COMPILATION_FLOW", 10);
    public static final HorizonEnterFrom C2_RECOMMEND_OUTER = new HorizonEnterFrom("C2_RECOMMEND_OUTER", 11);
    public static final HorizonEnterFrom HUNTER = new HorizonEnterFrom("HUNTER", 12);
    public static final HorizonEnterFrom QUESTION = new HorizonEnterFrom("QUESTION", 13);
    public static final HorizonEnterFrom DEFAULT = new HorizonEnterFrom("DEFAULT", 14);

    public static final /* synthetic */ HorizonEnterFrom[] $values() {
        return new HorizonEnterFrom[]{FEED, DETAIL, SEARCH, GAME_PROMOTE, PIP, DPP_SC, FLOW_DETAIL, FEED_PIP, C2_FEED_PIP, FOLLOW_NEW_FEED, COMPILATION_FLOW, C2_RECOMMEND_OUTER, HUNTER, QUESTION, DEFAULT};
    }

    public static EnumEntries<HorizonEnterFrom> getEntries() {
        return $ENTRIES;
    }

    public static HorizonEnterFrom[] values() {
        return (HorizonEnterFrom[]) $VALUES.clone();
    }

    static {
        HorizonEnterFrom[] horizonEnterFromArr$values = $values();
        $VALUES = horizonEnterFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(horizonEnterFromArr$values);
    }

    public static HorizonEnterFrom valueOf(String str) {
        return (HorizonEnterFrom) Enum.valueOf(HorizonEnterFrom.class, str);
    }

    public HorizonEnterFrom(String str, int i) {
    }
}
