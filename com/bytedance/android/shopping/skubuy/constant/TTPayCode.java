package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class TTPayCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TTPayCode[] $VALUES;
    public static final TTPayCode CANCEL_PAY;
    public static final TTPayCode INSUFFICIENT_BALANCE;
    public static final TTPayCode IS_PAY_PROGRESS;
    public static final TTPayCode NEW_BANK_CARD_SHARE_SUCCESS;
    public static final TTPayCode SUCCESS;
    public static final TTPayCode TT_CJ_PAY_ANTI_FRAUD_CANCELED;
    public static final TTPayCode WECHAT_NOT_INSTALLED;
    public final int rawValue;

    public static EnumEntries<TTPayCode> getEntries() {
        return $ENTRIES;
    }

    public final int getRawValue() {
        return this.rawValue;
    }

    public static TTPayCode[] values() {
        return (TTPayCode[]) $VALUES.clone();
    }

    static {
        TTPayCode tTPayCode = new TTPayCode("SUCCESS", 0, 0);
        SUCCESS = tTPayCode;
        TTPayCode tTPayCode2 = new TTPayCode("TT_CJ_PAY_ANTI_FRAUD_CANCELED", 1, 116);
        TT_CJ_PAY_ANTI_FRAUD_CANCELED = tTPayCode2;
        TTPayCode tTPayCode3 = new TTPayCode("INSUFFICIENT_BALANCE", 2, 113);
        INSUFFICIENT_BALANCE = tTPayCode3;
        TTPayCode tTPayCode4 = new TTPayCode("NEW_BANK_CARD_SHARE_SUCCESS", 3, 118);
        NEW_BANK_CARD_SHARE_SUCCESS = tTPayCode4;
        TTPayCode tTPayCode5 = new TTPayCode("IS_PAY_PROGRESS", 4, 9);
        IS_PAY_PROGRESS = tTPayCode5;
        TTPayCode tTPayCode6 = new TTPayCode("CANCEL_PAY", 5, 4);
        CANCEL_PAY = tTPayCode6;
        TTPayCode tTPayCode7 = new TTPayCode("WECHAT_NOT_INSTALLED", 6, 119);
        WECHAT_NOT_INSTALLED = tTPayCode7;
        TTPayCode[] tTPayCodeArr = {tTPayCode, tTPayCode2, tTPayCode3, tTPayCode4, tTPayCode5, tTPayCode6, tTPayCode7};
        $VALUES = tTPayCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tTPayCodeArr);
    }

    public static TTPayCode valueOf(String str) {
        return (TTPayCode) Enum.valueOf(TTPayCode.class, str);
    }

    public TTPayCode(String str, int i, int i2) {
        this.rawValue = i2;
    }
}
