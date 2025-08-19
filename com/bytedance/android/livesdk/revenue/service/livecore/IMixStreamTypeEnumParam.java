package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IMixStreamTypeEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMixStreamTypeEnumParam[] $VALUES;
    public static final IMixStreamTypeEnumParam CLIENT_MIX;
    public static final IMixStreamTypeEnumParam RTC_CLIENT_MIX;
    public static final IMixStreamTypeEnumParam SERVER_MIX;

    public static EnumEntries<IMixStreamTypeEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static IMixStreamTypeEnumParam[] values() {
        return (IMixStreamTypeEnumParam[]) $VALUES.clone();
    }

    static {
        IMixStreamTypeEnumParam iMixStreamTypeEnumParam = new IMixStreamTypeEnumParam("SERVER_MIX", 0);
        SERVER_MIX = iMixStreamTypeEnumParam;
        IMixStreamTypeEnumParam iMixStreamTypeEnumParam2 = new IMixStreamTypeEnumParam("CLIENT_MIX", 1);
        CLIENT_MIX = iMixStreamTypeEnumParam2;
        IMixStreamTypeEnumParam iMixStreamTypeEnumParam3 = new IMixStreamTypeEnumParam("RTC_CLIENT_MIX", 2);
        RTC_CLIENT_MIX = iMixStreamTypeEnumParam3;
        IMixStreamTypeEnumParam[] iMixStreamTypeEnumParamArr = {iMixStreamTypeEnumParam, iMixStreamTypeEnumParam2, iMixStreamTypeEnumParam3};
        $VALUES = iMixStreamTypeEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMixStreamTypeEnumParamArr);
    }

    public static IMixStreamTypeEnumParam valueOf(String str) {
        return (IMixStreamTypeEnumParam) Enum.valueOf(IMixStreamTypeEnumParam.class, str);
    }

    public IMixStreamTypeEnumParam(String str, int i) {
    }
}
