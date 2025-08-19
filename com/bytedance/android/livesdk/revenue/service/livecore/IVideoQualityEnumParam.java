package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IVideoQualityEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IVideoQualityEnumParam[] $VALUES;
    public static final IVideoQualityEnumParam ANCHOR_HIGH;
    public static final IVideoQualityEnumParam ANCHOR_NORMAL;
    public static final IVideoQualityEnumParam GUEST_HIGH;
    public static final IVideoQualityEnumParam GUEST_NORMAL;
    public static final IVideoQualityEnumParam HORIZONTAL_16_9;
    public static final IVideoQualityEnumParam HORIZONTAL_4_3;
    public static final IVideoQualityEnumParam MIN;

    public static EnumEntries<IVideoQualityEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static IVideoQualityEnumParam[] values() {
        return (IVideoQualityEnumParam[]) $VALUES.clone();
    }

    static {
        IVideoQualityEnumParam iVideoQualityEnumParam = new IVideoQualityEnumParam("MIN", 0);
        MIN = iVideoQualityEnumParam;
        IVideoQualityEnumParam iVideoQualityEnumParam2 = new IVideoQualityEnumParam("GUEST_NORMAL", 1);
        GUEST_NORMAL = iVideoQualityEnumParam2;
        IVideoQualityEnumParam iVideoQualityEnumParam3 = new IVideoQualityEnumParam("GUEST_HIGH", 2);
        GUEST_HIGH = iVideoQualityEnumParam3;
        IVideoQualityEnumParam iVideoQualityEnumParam4 = new IVideoQualityEnumParam("ANCHOR_NORMAL", 3);
        ANCHOR_NORMAL = iVideoQualityEnumParam4;
        IVideoQualityEnumParam iVideoQualityEnumParam5 = new IVideoQualityEnumParam("ANCHOR_HIGH", 4);
        ANCHOR_HIGH = iVideoQualityEnumParam5;
        IVideoQualityEnumParam iVideoQualityEnumParam6 = new IVideoQualityEnumParam("HORIZONTAL_4_3", 5);
        HORIZONTAL_4_3 = iVideoQualityEnumParam6;
        IVideoQualityEnumParam iVideoQualityEnumParam7 = new IVideoQualityEnumParam("HORIZONTAL_16_9", 6);
        HORIZONTAL_16_9 = iVideoQualityEnumParam7;
        IVideoQualityEnumParam[] iVideoQualityEnumParamArr = {iVideoQualityEnumParam, iVideoQualityEnumParam2, iVideoQualityEnumParam3, iVideoQualityEnumParam4, iVideoQualityEnumParam5, iVideoQualityEnumParam6, iVideoQualityEnumParam7};
        $VALUES = iVideoQualityEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iVideoQualityEnumParamArr);
    }

    public static IVideoQualityEnumParam valueOf(String str) {
        return (IVideoQualityEnumParam) Enum.valueOf(IVideoQualityEnumParam.class, str);
    }

    public IVideoQualityEnumParam(String str, int i) {
    }
}
