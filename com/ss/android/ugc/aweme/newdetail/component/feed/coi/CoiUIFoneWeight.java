package com.ss.android.ugc.aweme.newdetail.component.feed.coi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CoiUIFoneWeight {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoiUIFoneWeight[] $VALUES;
    public static final CoiUIFoneWeight BOLD;
    public final String weight = "bold";

    public static EnumEntries<CoiUIFoneWeight> getEntries() {
        return $ENTRIES;
    }

    public final String getWeight() {
        return this.weight;
    }

    public static CoiUIFoneWeight[] values() {
        return (CoiUIFoneWeight[]) $VALUES.clone();
    }

    static {
        CoiUIFoneWeight coiUIFoneWeight = new CoiUIFoneWeight();
        BOLD = coiUIFoneWeight;
        CoiUIFoneWeight[] coiUIFoneWeightArr = {coiUIFoneWeight};
        $VALUES = coiUIFoneWeightArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coiUIFoneWeightArr);
    }

    public static CoiUIFoneWeight valueOf(String str) {
        return (CoiUIFoneWeight) Enum.valueOf(CoiUIFoneWeight.class, str);
    }
}
