package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class RevisitAreaBizTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevisitAreaBizTag[] $VALUES;
    public static final RevisitAreaBizTag APPOINT;
    public static final RevisitAreaBizTag FOLLOW;
    public static final RevisitAreaBizTag HISTORY_RECORD;
    public static final RevisitAreaBizTag OFTEN_WATCH;
    public static final RevisitAreaBizTag OPERATION;
    public static final RevisitAreaBizTag REVISIT_MULTI_TAB;
    public static final RevisitAreaBizTag TOP_BAR;
    public final int tag;

    public static EnumEntries<RevisitAreaBizTag> getEntries() {
        return $ENTRIES;
    }

    public final int getTag() {
        return this.tag;
    }

    public static RevisitAreaBizTag[] values() {
        return (RevisitAreaBizTag[]) $VALUES.clone();
    }

    static {
        RevisitAreaBizTag revisitAreaBizTag = new RevisitAreaBizTag("APPOINT", 0, 0);
        APPOINT = revisitAreaBizTag;
        RevisitAreaBizTag revisitAreaBizTag2 = new RevisitAreaBizTag("OFTEN_WATCH", 1, 1);
        OFTEN_WATCH = revisitAreaBizTag2;
        RevisitAreaBizTag revisitAreaBizTag3 = new RevisitAreaBizTag("HISTORY_RECORD", 2, 2);
        HISTORY_RECORD = revisitAreaBizTag3;
        RevisitAreaBizTag revisitAreaBizTag4 = new RevisitAreaBizTag("FOLLOW", 3, 3);
        FOLLOW = revisitAreaBizTag4;
        RevisitAreaBizTag revisitAreaBizTag5 = new RevisitAreaBizTag("REVISIT_MULTI_TAB", 4, 4);
        REVISIT_MULTI_TAB = revisitAreaBizTag5;
        RevisitAreaBizTag revisitAreaBizTag6 = new RevisitAreaBizTag("TOP_BAR", 5, 5);
        TOP_BAR = revisitAreaBizTag6;
        RevisitAreaBizTag revisitAreaBizTag7 = new RevisitAreaBizTag("OPERATION", 6, 6);
        OPERATION = revisitAreaBizTag7;
        RevisitAreaBizTag[] revisitAreaBizTagArr = {revisitAreaBizTag, revisitAreaBizTag2, revisitAreaBizTag3, revisitAreaBizTag4, revisitAreaBizTag5, revisitAreaBizTag6, revisitAreaBizTag7};
        $VALUES = revisitAreaBizTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revisitAreaBizTagArr);
    }

    public static RevisitAreaBizTag valueOf(String str) {
        return (RevisitAreaBizTag) Enum.valueOf(RevisitAreaBizTag.class, str);
    }

    public RevisitAreaBizTag(String str, int i, int i2) {
        this.tag = i2;
    }
}
