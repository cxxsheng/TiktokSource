package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ICharacterEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ICharacterEnumParam[] $VALUES;
    public static final ICharacterEnumParam ANCHOR;
    public static final ICharacterEnumParam GUEST;

    public static EnumEntries<ICharacterEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static ICharacterEnumParam[] values() {
        return (ICharacterEnumParam[]) $VALUES.clone();
    }

    static {
        ICharacterEnumParam iCharacterEnumParam = new ICharacterEnumParam("ANCHOR", 0);
        ANCHOR = iCharacterEnumParam;
        ICharacterEnumParam iCharacterEnumParam2 = new ICharacterEnumParam("GUEST", 1);
        GUEST = iCharacterEnumParam2;
        ICharacterEnumParam[] iCharacterEnumParamArr = {iCharacterEnumParam, iCharacterEnumParam2};
        $VALUES = iCharacterEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iCharacterEnumParamArr);
    }

    public static ICharacterEnumParam valueOf(String str) {
        return (ICharacterEnumParam) Enum.valueOf(ICharacterEnumParam.class, str);
    }

    public ICharacterEnumParam(String str, int i) {
    }
}
