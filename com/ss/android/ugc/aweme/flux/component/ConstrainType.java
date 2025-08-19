package com.ss.android.ugc.aweme.flux.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ConstrainType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConstrainType[] $VALUES;
    public static final ConstrainType CONTROL;
    public static final ConstrainType FORCE;
    public static final ConstrainType FREEDOM;

    public static EnumEntries<ConstrainType> getEntries() {
        return $ENTRIES;
    }

    public static ConstrainType[] values() {
        return (ConstrainType[]) $VALUES.clone();
    }

    static {
        ConstrainType constrainType = new ConstrainType("FREEDOM", 0);
        FREEDOM = constrainType;
        ConstrainType constrainType2 = new ConstrainType("CONTROL", 1);
        CONTROL = constrainType2;
        ConstrainType constrainType3 = new ConstrainType("FORCE", 2);
        FORCE = constrainType3;
        ConstrainType[] constrainTypeArr = {constrainType, constrainType2, constrainType3};
        $VALUES = constrainTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constrainTypeArr);
    }

    public static ConstrainType valueOf(String str) {
        return (ConstrainType) Enum.valueOf(ConstrainType.class, str);
    }

    public ConstrainType(String str, int i) {
    }
}
