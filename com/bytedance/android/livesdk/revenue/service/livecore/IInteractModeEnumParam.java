package com.bytedance.android.livesdk.revenue.service.livecore;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class IInteractModeEnumParam {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IInteractModeEnumParam[] $VALUES;
    public static final IInteractModeEnumParam GAME_AUDIO;
    public static final IInteractModeEnumParam MULTI_ANCHOR;
    public static final IInteractModeEnumParam NORMAL;
    public static final IInteractModeEnumParam PK;

    public static EnumEntries<IInteractModeEnumParam> getEntries() {
        return $ENTRIES;
    }

    public static IInteractModeEnumParam[] values() {
        return (IInteractModeEnumParam[]) $VALUES.clone();
    }

    static {
        IInteractModeEnumParam iInteractModeEnumParam = new IInteractModeEnumParam("MULTI_ANCHOR", 0);
        MULTI_ANCHOR = iInteractModeEnumParam;
        IInteractModeEnumParam iInteractModeEnumParam2 = new IInteractModeEnumParam("PK", 1);
        PK = iInteractModeEnumParam2;
        IInteractModeEnumParam iInteractModeEnumParam3 = new IInteractModeEnumParam("GAME_AUDIO", 2);
        GAME_AUDIO = iInteractModeEnumParam3;
        IInteractModeEnumParam iInteractModeEnumParam4 = new IInteractModeEnumParam("NORMAL", 3);
        NORMAL = iInteractModeEnumParam4;
        IInteractModeEnumParam[] iInteractModeEnumParamArr = {iInteractModeEnumParam, iInteractModeEnumParam2, iInteractModeEnumParam3, iInteractModeEnumParam4};
        $VALUES = iInteractModeEnumParamArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iInteractModeEnumParamArr);
    }

    public static IInteractModeEnumParam valueOf(String str) {
        return (IInteractModeEnumParam) Enum.valueOf(IInteractModeEnumParam.class, str);
    }

    public IInteractModeEnumParam(String str, int i) {
    }
}
