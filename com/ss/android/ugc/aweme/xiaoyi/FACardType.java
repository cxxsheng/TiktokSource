package com.ss.android.ugc.aweme.xiaoyi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class FACardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FACardType[] $VALUES;
    public static final FACardType ONE_MULTI_TWO;
    public static final FACardType TWO_MULTI_TWO;
    public final String formDimension;
    public final String formName;

    public static EnumEntries<FACardType> getEntries() {
        return $ENTRIES;
    }

    public final String getFormDimension() {
        return this.formDimension;
    }

    public final String getFormName() {
        return this.formName;
    }

    public static FACardType[] values() {
        return (FACardType[]) $VALUES.clone();
    }

    static {
        FACardType fACardType = new FACardType("ONE_MULTI_TWO", 0, "1*2", "OneMultiTwoSizeCard");
        ONE_MULTI_TWO = fACardType;
        FACardType fACardType2 = new FACardType("TWO_MULTI_TWO", 1, "2*2", "TwoMultiTwoSizeCard");
        TWO_MULTI_TWO = fACardType2;
        FACardType[] fACardTypeArr = {fACardType, fACardType2};
        $VALUES = fACardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fACardTypeArr);
    }

    public static FACardType valueOf(String str) {
        return (FACardType) Enum.valueOf(FACardType.class, str);
    }

    public FACardType(String str, int i, String str2, String str3) {
        this.formDimension = str2;
        this.formName = str3;
    }
}
