package com.ss.android.ugc.aweme.fund.transfer.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class VerifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VerifyType[] $VALUES;
    public static final VerifyType ConfirmCheck;
    public static final VerifyType LiveDetection;
    public static final VerifyType NewRisk;
    public final String value;

    public static EnumEntries<VerifyType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static VerifyType[] values() {
        return (VerifyType[]) $VALUES.clone();
    }

    static {
        VerifyType verifyType = new VerifyType("LiveDetection", 0, "LiveDetection");
        LiveDetection = verifyType;
        VerifyType verifyType2 = new VerifyType("ConfirmCheck", 1, "ConfirmCheck");
        ConfirmCheck = verifyType2;
        VerifyType verifyType3 = new VerifyType("NewRisk", 2, "NewRisk");
        NewRisk = verifyType3;
        VerifyType[] verifyTypeArr = {verifyType, verifyType2, verifyType3};
        $VALUES = verifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(verifyTypeArr);
    }

    public static VerifyType valueOf(String str) {
        return (VerifyType) Enum.valueOf(VerifyType.class, str);
    }

    public VerifyType(String str, int i, String str2) {
        this.value = str2;
    }
}
