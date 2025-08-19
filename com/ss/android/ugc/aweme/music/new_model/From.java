package com.ss.android.ugc.aweme.music.new_model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class From {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ From[] $VALUES;
    public static final From EXTRACT;
    public static final From LOCAL;
    public static final From UNKNOWN;

    public static EnumEntries<From> getEntries() {
        return $ENTRIES;
    }

    public static From[] values() {
        return (From[]) $VALUES.clone();
    }

    static {
        From from = new From("UNKNOWN", 0);
        UNKNOWN = from;
        From from2 = new From("EXTRACT", 1);
        EXTRACT = from2;
        From from3 = new From("LOCAL", 2);
        LOCAL = from3;
        From[] fromArr = {from, from2, from3};
        $VALUES = fromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fromArr);
    }

    public static From valueOf(String str) {
        return (From) Enum.valueOf(From.class, str);
    }

    public From(String str, int i) {
    }
}
