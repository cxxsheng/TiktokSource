package com.ss.android.ugc.aweme.familiar.innerview.titlebar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class FamiliarTitleBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FamiliarTitleBarType[] $VALUES;
    public static final FamiliarTitleBarType DEFAULT;
    public static final FamiliarTitleBarType IM;
    public static final FamiliarTitleBarType MULTI_TAB;
    public static final FamiliarTitleBarType STORY;

    public static EnumEntries<FamiliarTitleBarType> getEntries() {
        return $ENTRIES;
    }

    public static FamiliarTitleBarType[] values() {
        return (FamiliarTitleBarType[]) $VALUES.clone();
    }

    static {
        FamiliarTitleBarType familiarTitleBarType = new FamiliarTitleBarType("MULTI_TAB", 0);
        MULTI_TAB = familiarTitleBarType;
        FamiliarTitleBarType familiarTitleBarType2 = new FamiliarTitleBarType("IM", 1);
        IM = familiarTitleBarType2;
        FamiliarTitleBarType familiarTitleBarType3 = new FamiliarTitleBarType("DEFAULT", 2);
        DEFAULT = familiarTitleBarType3;
        FamiliarTitleBarType familiarTitleBarType4 = new FamiliarTitleBarType("STORY", 3);
        STORY = familiarTitleBarType4;
        FamiliarTitleBarType[] familiarTitleBarTypeArr = {familiarTitleBarType, familiarTitleBarType2, familiarTitleBarType3, familiarTitleBarType4};
        $VALUES = familiarTitleBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(familiarTitleBarTypeArr);
    }

    public static FamiliarTitleBarType valueOf(String str) {
        return (FamiliarTitleBarType) Enum.valueOf(FamiliarTitleBarType.class, str);
    }

    public FamiliarTitleBarType(String str, int i) {
    }
}
