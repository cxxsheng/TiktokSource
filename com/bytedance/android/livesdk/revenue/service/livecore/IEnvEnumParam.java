package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IEnvEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IEnvEnumParam[] $VALUES;
    public static final IEnvEnumParam ENV_BOE;
    public static final IEnvEnumParam ENV_PRODUCT;
    public static final IEnvEnumParam ENV_TEST;

    public static EnumEntries<IEnvEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static IEnvEnumParam[] values() {
        return (IEnvEnumParam[]) $VALUES.clone();
    }

    static {
        IEnvEnumParam iEnvEnumParam = new IEnvEnumParam("ENV_BOE", 0);
        ENV_BOE = iEnvEnumParam;
        IEnvEnumParam iEnvEnumParam2 = new IEnvEnumParam("ENV_PRODUCT", 1);
        ENV_PRODUCT = iEnvEnumParam2;
        IEnvEnumParam iEnvEnumParam3 = new IEnvEnumParam("ENV_TEST", 2);
        ENV_TEST = iEnvEnumParam3;
        IEnvEnumParam[] iEnvEnumParamArr = {iEnvEnumParam, iEnvEnumParam2, iEnvEnumParam3};
        $VALUES = iEnvEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iEnvEnumParamArr);
    }

    public static IEnvEnumParam valueOf(String str) {
        return (IEnvEnumParam) Enum.valueOf(IEnvEnumParam.class, str);
    }

    public IEnvEnumParam(String str, int i) {
    }
}
