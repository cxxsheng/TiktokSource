package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ITypeEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ITypeEnumParam[] $VALUES;
    public static final ITypeEnumParam AUDIO;
    public static final ITypeEnumParam VIDEO;

    public static EnumEntries<ITypeEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static ITypeEnumParam[] values() {
        return (ITypeEnumParam[]) $VALUES.clone();
    }

    static {
        ITypeEnumParam iTypeEnumParam = new ITypeEnumParam("AUDIO", 0);
        AUDIO = iTypeEnumParam;
        ITypeEnumParam iTypeEnumParam2 = new ITypeEnumParam("VIDEO", 1);
        VIDEO = iTypeEnumParam2;
        ITypeEnumParam[] iTypeEnumParamArr = {iTypeEnumParam, iTypeEnumParam2};
        $VALUES = iTypeEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iTypeEnumParamArr);
    }

    public static ITypeEnumParam valueOf(String str) {
        return (ITypeEnumParam) Enum.valueOf(ITypeEnumParam.class, str);
    }

    public ITypeEnumParam(String str, int i) {
    }
}
