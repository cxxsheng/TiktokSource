package com.bytedance.android.shopping.store.utils.screenAdapt.unit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class Subunits {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Subunits[] $VALUES;
    public static final Subunits IN;
    public static final Subunits MM;
    public static final Subunits NONE;
    public static final Subunits PT;

    public static EnumEntries<Subunits> getEntries() {
        return $ENTRIES;
    }

    public static Subunits[] values() {
        return (Subunits[]) $VALUES.clone();
    }

    static {
        Subunits subunits = new Subunits("NONE", 0);
        NONE = subunits;
        Subunits subunits2 = new Subunits("PT", 1);
        PT = subunits2;
        Subunits subunits3 = new Subunits("IN", 2);
        IN = subunits3;
        Subunits subunits4 = new Subunits("MM", 3);
        MM = subunits4;
        Subunits[] subunitsArr = {subunits, subunits2, subunits3, subunits4};
        $VALUES = subunitsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subunitsArr);
    }

    public static Subunits valueOf(String str) {
        return (Subunits) Enum.valueOf(Subunits.class, str);
    }

    public Subunits(String str, int i) {
    }
}
