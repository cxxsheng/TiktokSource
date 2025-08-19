package com.ss.android.ugc.aweme.shortvideo.infini.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Where {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Where[] $VALUES;
    public static final Where ALL;
    public static final Where CREATION_DATA;
    public static final Where EDIT_MODEL;

    public static EnumEntries<Where> getEntries() {
        return $ENTRIES;
    }

    public static Where[] values() {
        return (Where[]) $VALUES.clone();
    }

    static {
        Where where = new Where("ALL", 0);
        ALL = where;
        Where where2 = new Where("EDIT_MODEL", 1);
        EDIT_MODEL = where2;
        Where where3 = new Where("CREATION_DATA", 2);
        CREATION_DATA = where3;
        Where[] whereArr = {where, where2, where3};
        $VALUES = whereArr;
        $ENTRIES = EnumEntriesKt.enumEntries(whereArr);
    }

    public static Where valueOf(String str) {
        return (Where) Enum.valueOf(Where.class, str);
    }

    public Where(String str, int i) {
    }
}
