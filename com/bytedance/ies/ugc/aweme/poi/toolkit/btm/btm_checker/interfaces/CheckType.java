package com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class CheckType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckType[] $VALUES;
    public static final CheckType COVER;
    public static final CheckType VALID;

    public static EnumEntries<CheckType> getEntries() {
        return $ENTRIES;
    }

    public static CheckType[] values() {
        return (CheckType[]) $VALUES.clone();
    }

    static {
        CheckType checkType = new CheckType("COVER", 0);
        COVER = checkType;
        CheckType checkType2 = new CheckType("VALID", 1);
        VALID = checkType2;
        CheckType[] checkTypeArr = {checkType, checkType2};
        $VALUES = checkTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkTypeArr);
    }

    public static CheckType valueOf(String str) {
        return (CheckType) Enum.valueOf(CheckType.class, str);
    }

    public CheckType(String str, int i) {
    }
}
