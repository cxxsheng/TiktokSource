package com.bytedance.android.livesdk.revenue.service.livecore.main;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IRTCStreamIndexEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IRTCStreamIndexEnumParam[] $VALUES;
    public static final IRTCStreamIndexEnumParam STREAM_INDEX_MAIN;

    public static EnumEntries<IRTCStreamIndexEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static IRTCStreamIndexEnumParam[] values() {
        return (IRTCStreamIndexEnumParam[]) $VALUES.clone();
    }

    static {
        IRTCStreamIndexEnumParam iRTCStreamIndexEnumParam = new IRTCStreamIndexEnumParam();
        STREAM_INDEX_MAIN = iRTCStreamIndexEnumParam;
        IRTCStreamIndexEnumParam[] iRTCStreamIndexEnumParamArr = {iRTCStreamIndexEnumParam};
        $VALUES = iRTCStreamIndexEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iRTCStreamIndexEnumParamArr);
    }

    public static IRTCStreamIndexEnumParam valueOf(String str) {
        return (IRTCStreamIndexEnumParam) Enum.valueOf(IRTCStreamIndexEnumParam.class, str);
    }
}
