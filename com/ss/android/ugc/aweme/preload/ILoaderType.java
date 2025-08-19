package com.ss.android.ugc.aweme.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class ILoaderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ILoaderType[] $VALUES;
    public static final ILoaderType UNDEFINE;
    public static final ILoaderType VIEW;
    public static final ILoaderType VIEW_HOLDER;

    public static EnumEntries<ILoaderType> getEntries() {
        return $ENTRIES;
    }

    public static ILoaderType[] values() {
        return (ILoaderType[]) $VALUES.clone();
    }

    static {
        ILoaderType iLoaderType = new ILoaderType("UNDEFINE", 0);
        UNDEFINE = iLoaderType;
        ILoaderType iLoaderType2 = new ILoaderType("VIEW", 1);
        VIEW = iLoaderType2;
        ILoaderType iLoaderType3 = new ILoaderType("VIEW_HOLDER", 2);
        VIEW_HOLDER = iLoaderType3;
        ILoaderType[] iLoaderTypeArr = {iLoaderType, iLoaderType2, iLoaderType3};
        $VALUES = iLoaderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iLoaderTypeArr);
    }

    public static ILoaderType valueOf(String str) {
        return (ILoaderType) Enum.valueOf(ILoaderType.class, str);
    }

    public ILoaderType(String str, int i) {
    }
}
