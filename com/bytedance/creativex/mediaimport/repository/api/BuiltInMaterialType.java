package com.bytedance.creativex.mediaimport.repository.api;

import X.C0GRD;
import X.InterfaceC546960LQl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class BuiltInMaterialType implements C0GRD, InterfaceC546960LQl {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuiltInMaterialType[] $VALUES;
    public static final BuiltInMaterialType ALL;
    public static final BuiltInMaterialType IMAGE;
    public static final BuiltInMaterialType VIDEO;

    public static EnumEntries<BuiltInMaterialType> getEntries() {
        return $ENTRIES;
    }

    public static BuiltInMaterialType[] values() {
        return (BuiltInMaterialType[]) $VALUES.clone();
    }

    static {
        BuiltInMaterialType builtInMaterialType = new BuiltInMaterialType("VIDEO", 0);
        VIDEO = builtInMaterialType;
        BuiltInMaterialType builtInMaterialType2 = new BuiltInMaterialType("IMAGE", 1);
        IMAGE = builtInMaterialType2;
        BuiltInMaterialType builtInMaterialType3 = new BuiltInMaterialType("ALL", 2);
        ALL = builtInMaterialType3;
        BuiltInMaterialType[] builtInMaterialTypeArr = {builtInMaterialType, builtInMaterialType2, builtInMaterialType3};
        $VALUES = builtInMaterialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(builtInMaterialTypeArr);
    }

    public static BuiltInMaterialType valueOf(String str) {
        return (BuiltInMaterialType) Enum.valueOf(BuiltInMaterialType.class, str);
    }

    public BuiltInMaterialType(String str, int i) {
    }
}
