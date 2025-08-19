package com.bytedance.ies.ugc.statisticlogger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Irrelevant {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Irrelevant[] $VALUES;
    public static final Irrelevant INSTANCE;

    public static EnumEntries<Irrelevant> getEntries() {
        return $ENTRIES;
    }

    public static Irrelevant[] values() {
        return (Irrelevant[]) $VALUES.clone();
    }

    static {
        Irrelevant irrelevant = new Irrelevant();
        INSTANCE = irrelevant;
        Irrelevant[] irrelevantArr = {irrelevant};
        $VALUES = irrelevantArr;
        $ENTRIES = EnumEntriesKt.enumEntries(irrelevantArr);
    }

    public static Irrelevant valueOf(String str) {
        return (Irrelevant) Enum.valueOf(Irrelevant.class, str);
    }
}
