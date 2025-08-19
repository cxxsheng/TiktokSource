package com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Loop {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Loop[] $VALUES;
    public static final Loop LIST;
    public static final Loop NONE;
    public static final Loop SHUFFLE;
    public static final Loop SINGLE;
    public final String value;

    public static EnumEntries<Loop> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static Loop[] values() {
        return (Loop[]) $VALUES.clone();
    }

    static {
        Loop loop = new Loop("SINGLE", 0, "single");
        SINGLE = loop;
        Loop loop2 = new Loop("SHUFFLE", 1, "shuffle");
        SHUFFLE = loop2;
        Loop loop3 = new Loop("LIST", 2, "list");
        LIST = loop3;
        Loop loop4 = new Loop("NONE", 3, "none");
        NONE = loop4;
        Loop[] loopArr = {loop, loop2, loop3, loop4};
        $VALUES = loopArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loopArr);
    }

    public static Loop valueOf(String str) {
        return (Loop) Enum.valueOf(Loop.class, str);
    }

    public Loop(String str, int i, String str2) {
        this.value = str2;
    }
}
