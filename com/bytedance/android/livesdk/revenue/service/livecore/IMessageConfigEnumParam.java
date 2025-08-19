package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IMessageConfigEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMessageConfigEnumParam[] $VALUES;
    public static final IMessageConfigEnumParam MessageConfigReliableOrdered;

    public static EnumEntries<IMessageConfigEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static IMessageConfigEnumParam[] values() {
        return (IMessageConfigEnumParam[]) $VALUES.clone();
    }

    static {
        IMessageConfigEnumParam iMessageConfigEnumParam = new IMessageConfigEnumParam();
        MessageConfigReliableOrdered = iMessageConfigEnumParam;
        IMessageConfigEnumParam[] iMessageConfigEnumParamArr = {iMessageConfigEnumParam};
        $VALUES = iMessageConfigEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMessageConfigEnumParamArr);
    }

    public static IMessageConfigEnumParam valueOf(String str) {
        return (IMessageConfigEnumParam) Enum.valueOf(IMessageConfigEnumParam.class, str);
    }
}
