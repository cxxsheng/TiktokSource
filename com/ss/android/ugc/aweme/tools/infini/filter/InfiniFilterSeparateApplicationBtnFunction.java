package com.ss.android.ugc.aweme.tools.infini.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class InfiniFilterSeparateApplicationBtnFunction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InfiniFilterSeparateApplicationBtnFunction[] $VALUES;
    public static final InfiniFilterSeparateApplicationBtnFunction APPLY_TO_ALL;
    public static final InfiniFilterSeparateApplicationBtnFunction TO_SEPARATE_APPLICATION_PAGE;

    public static EnumEntries<InfiniFilterSeparateApplicationBtnFunction> getEntries() {
        return $ENTRIES;
    }

    public static InfiniFilterSeparateApplicationBtnFunction[] values() {
        return (InfiniFilterSeparateApplicationBtnFunction[]) $VALUES.clone();
    }

    static {
        InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunction = new InfiniFilterSeparateApplicationBtnFunction("APPLY_TO_ALL", 0);
        APPLY_TO_ALL = infiniFilterSeparateApplicationBtnFunction;
        InfiniFilterSeparateApplicationBtnFunction infiniFilterSeparateApplicationBtnFunction2 = new InfiniFilterSeparateApplicationBtnFunction("TO_SEPARATE_APPLICATION_PAGE", 1);
        TO_SEPARATE_APPLICATION_PAGE = infiniFilterSeparateApplicationBtnFunction2;
        InfiniFilterSeparateApplicationBtnFunction[] infiniFilterSeparateApplicationBtnFunctionArr = {infiniFilterSeparateApplicationBtnFunction, infiniFilterSeparateApplicationBtnFunction2};
        $VALUES = infiniFilterSeparateApplicationBtnFunctionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(infiniFilterSeparateApplicationBtnFunctionArr);
    }

    public static InfiniFilterSeparateApplicationBtnFunction valueOf(String str) {
        return (InfiniFilterSeparateApplicationBtnFunction) Enum.valueOf(InfiniFilterSeparateApplicationBtnFunction.class, str);
    }

    public InfiniFilterSeparateApplicationBtnFunction(String str, int i) {
    }
}
