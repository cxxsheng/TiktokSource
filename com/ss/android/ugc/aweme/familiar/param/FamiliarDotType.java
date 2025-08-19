package com.ss.android.ugc.aweme.familiar.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FamiliarDotType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FamiliarDotType[] $VALUES;
    public static final FamiliarDotType FAKE_YELLOW_DOT;
    public static final FamiliarDotType TRUE_DOT_UNREAD;
    public static final FamiliarDotType TRUE_NUMBER_DOT_NEW_FRIEND;

    public static EnumEntries<FamiliarDotType> getEntries() {
        return $ENTRIES;
    }

    public static FamiliarDotType[] values() {
        return (FamiliarDotType[]) $VALUES.clone();
    }

    static {
        FamiliarDotType familiarDotType = new FamiliarDotType("TRUE_DOT_UNREAD", 0);
        TRUE_DOT_UNREAD = familiarDotType;
        FamiliarDotType familiarDotType2 = new FamiliarDotType("TRUE_NUMBER_DOT_NEW_FRIEND", 1);
        TRUE_NUMBER_DOT_NEW_FRIEND = familiarDotType2;
        FamiliarDotType familiarDotType3 = new FamiliarDotType("FAKE_YELLOW_DOT", 2);
        FAKE_YELLOW_DOT = familiarDotType3;
        FamiliarDotType[] familiarDotTypeArr = {familiarDotType, familiarDotType2, familiarDotType3};
        $VALUES = familiarDotTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(familiarDotTypeArr);
    }

    public static FamiliarDotType valueOf(String str) {
        return (FamiliarDotType) Enum.valueOf(FamiliarDotType.class, str);
    }

    public FamiliarDotType(String str, int i) {
    }
}
