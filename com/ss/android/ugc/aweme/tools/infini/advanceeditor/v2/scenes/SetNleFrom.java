package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class SetNleFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SetNleFrom[] $VALUES;
    public static final SetNleFrom INIT;
    public static final SetNleFrom UPDATE;

    public static EnumEntries<SetNleFrom> getEntries() {
        return $ENTRIES;
    }

    public static SetNleFrom[] values() {
        return (SetNleFrom[]) $VALUES.clone();
    }

    static {
        SetNleFrom setNleFrom = new SetNleFrom("INIT", 0);
        INIT = setNleFrom;
        SetNleFrom setNleFrom2 = new SetNleFrom("UPDATE", 1);
        UPDATE = setNleFrom2;
        SetNleFrom[] setNleFromArr = {setNleFrom, setNleFrom2};
        $VALUES = setNleFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(setNleFromArr);
    }

    public static SetNleFrom valueOf(String str) {
        return (SetNleFrom) Enum.valueOf(SetNleFrom.class, str);
    }

    public SetNleFrom(String str, int i) {
    }
}
