package com.ss.android.ugc.aweme.shortvideo.publish.pageparams;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class StartPublishPageFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StartPublishPageFrom[] $VALUES;
    public static final StartPublishPageFrom ALBUM;
    public static final StartPublishPageFrom DRAFT;
    public static final StartPublishPageFrom EDIT;
    public static final StartPublishPageFrom OUTER;
    public static final StartPublishPageFrom REEDIT;
    public static final StartPublishPageFrom SAVE_EDIT;
    public static final StartPublishPageFrom UNKNOWN;

    public static EnumEntries<StartPublishPageFrom> getEntries() {
        return $ENTRIES;
    }

    public static StartPublishPageFrom[] values() {
        return (StartPublishPageFrom[]) $VALUES.clone();
    }

    static {
        StartPublishPageFrom startPublishPageFrom = new StartPublishPageFrom("UNKNOWN", 0);
        UNKNOWN = startPublishPageFrom;
        StartPublishPageFrom startPublishPageFrom2 = new StartPublishPageFrom("OUTER", 1);
        OUTER = startPublishPageFrom2;
        StartPublishPageFrom startPublishPageFrom3 = new StartPublishPageFrom("EDIT", 2);
        EDIT = startPublishPageFrom3;
        StartPublishPageFrom startPublishPageFrom4 = new StartPublishPageFrom("REEDIT", 3);
        REEDIT = startPublishPageFrom4;
        StartPublishPageFrom startPublishPageFrom5 = new StartPublishPageFrom("ALBUM", 4);
        ALBUM = startPublishPageFrom5;
        StartPublishPageFrom startPublishPageFrom6 = new StartPublishPageFrom("DRAFT", 5);
        DRAFT = startPublishPageFrom6;
        StartPublishPageFrom startPublishPageFrom7 = new StartPublishPageFrom("SAVE_EDIT", 6);
        SAVE_EDIT = startPublishPageFrom7;
        StartPublishPageFrom[] startPublishPageFromArr = {startPublishPageFrom, startPublishPageFrom2, startPublishPageFrom3, startPublishPageFrom4, startPublishPageFrom5, startPublishPageFrom6, startPublishPageFrom7};
        $VALUES = startPublishPageFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(startPublishPageFromArr);
    }

    public static StartPublishPageFrom valueOf(String str) {
        return (StartPublishPageFrom) Enum.valueOf(StartPublishPageFrom.class, str);
    }

    public StartPublishPageFrom(String str, int i) {
    }
}
