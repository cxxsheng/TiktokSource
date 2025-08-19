package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C2560709ty;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class ResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResultType[] $VALUES;
    public static final C2560709ty Companion;
    public static final ResultType DRAW;
    public static final ResultType FAIL;
    public static final ResultType NONE;
    public static final ResultType VICTORY;
    public final int value;

    public static EnumEntries<ResultType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ResultType[] values() {
        return (ResultType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.09ty] */
    static {
        ResultType resultType = new ResultType("NONE", 0, 0);
        NONE = resultType;
        ResultType resultType2 = new ResultType("VICTORY", 1, 1);
        VICTORY = resultType2;
        ResultType resultType3 = new ResultType("FAIL", 2, 2);
        FAIL = resultType3;
        ResultType resultType4 = new ResultType("DRAW", 3, 3);
        DRAW = resultType4;
        ResultType[] resultTypeArr = {resultType, resultType2, resultType3, resultType4};
        $VALUES = resultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resultTypeArr);
        Companion = new Object() { // from class: X.09ty
        };
    }

    public static ResultType valueOf(String str) {
        return (ResultType) Enum.valueOf(ResultType.class, str);
    }

    public ResultType(String str, int i, int i2) {
        this.value = i2;
    }
}
