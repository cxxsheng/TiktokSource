package com.ss.ugc.android.editor.track.frame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class RefreshFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RefreshFrom[] $VALUES;
    public static final RefreshFrom UNKNOWN = new RefreshFrom("UNKNOWN", 0);
    public static final RefreshFrom INIT = new RefreshFrom("INIT", 1);

    public static final /* synthetic */ RefreshFrom[] $values() {
        return new RefreshFrom[]{UNKNOWN, INIT};
    }

    public static EnumEntries<RefreshFrom> getEntries() {
        return $ENTRIES;
    }

    public static RefreshFrom[] values() {
        return (RefreshFrom[]) $VALUES.clone();
    }

    static {
        RefreshFrom[] refreshFromArr$values = $values();
        $VALUES = refreshFromArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(refreshFromArr$values);
    }

    public static RefreshFrom valueOf(String str) {
        return (RefreshFrom) Enum.valueOf(RefreshFrom.class, str);
    }

    public RefreshFrom(String str, int i) {
    }
}
