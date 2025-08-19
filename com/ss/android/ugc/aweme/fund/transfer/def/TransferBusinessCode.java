package com.ss.android.ugc.aweme.fund.transfer.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class TransferBusinessCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TransferBusinessCode[] $VALUES;
    public static final TransferBusinessCode ACCOUNT_ABNORMAL;
    public static final TransferBusinessCode ACCOUNT_LIMIT;
    public static final TransferBusinessCode AUTH_LIMIT;
    public static final TransferBusinessCode BUSINESS_RISK;
    public static final TransferBusinessCode INNER_PARAMS_ERROR;
    public static final TransferBusinessCode NEED_VERIFY;
    public static final TransferBusinessCode OTHER_ERROR;
    public static final TransferBusinessCode OVER_LIMIT;
    public static final TransferBusinessCode PARAMS_ERROR;
    public static final TransferBusinessCode POSTSCRIPT_ERROR;
    public static final TransferBusinessCode REAL_NAME_VERIFY;
    public static final TransferBusinessCode REPEAT_RECEIVE;
    public static final TransferBusinessCode RISK_CONTROL_FAILURE;
    public static final TransferBusinessCode SUCCESS;
    public static final TransferBusinessCode SYSTEM_INNER_ERROR;
    public static final TransferBusinessCode TIME_OUT;
    public static final TransferBusinessCode TRANSFER_GROUP_ERROR;
    public static final TransferBusinessCode TRANSFER_GROUP_SHARK_ERROR;
    public static final TransferBusinessCode TRANSFER_OVERDUE;
    public static final TransferBusinessCode TRANSFER_RECEIVED;
    public static final TransferBusinessCode TRANSFER_REFUND;
    public static final TransferBusinessCode USER_IDENTITY_ERROR;
    public final String value;

    public static EnumEntries<TransferBusinessCode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TransferBusinessCode[] values() {
        return (TransferBusinessCode[]) $VALUES.clone();
    }

    static {
        TransferBusinessCode transferBusinessCode = new TransferBusinessCode("SUCCESS", 0, "MT000000");
        SUCCESS = transferBusinessCode;
        TransferBusinessCode transferBusinessCode2 = new TransferBusinessCode("PARAMS_ERROR", 1, "MT000001");
        PARAMS_ERROR = transferBusinessCode2;
        TransferBusinessCode transferBusinessCode3 = new TransferBusinessCode("INNER_PARAMS_ERROR", 2, "MT000002");
        INNER_PARAMS_ERROR = transferBusinessCode3;
        TransferBusinessCode transferBusinessCode4 = new TransferBusinessCode("SYSTEM_INNER_ERROR", 3, "MT000003");
        SYSTEM_INNER_ERROR = transferBusinessCode4;
        TransferBusinessCode transferBusinessCode5 = new TransferBusinessCode("NEED_VERIFY", 4, "MT000004");
        NEED_VERIFY = transferBusinessCode5;
        TransferBusinessCode transferBusinessCode6 = new TransferBusinessCode("TIME_OUT", 5, "MT000005");
        TIME_OUT = transferBusinessCode6;
        TransferBusinessCode transferBusinessCode7 = new TransferBusinessCode("TRANSFER_OVERDUE", 6, "MT000006");
        TRANSFER_OVERDUE = transferBusinessCode7;
        TransferBusinessCode transferBusinessCode8 = new TransferBusinessCode("TRANSFER_REFUND", 7, "MT000007");
        TRANSFER_REFUND = transferBusinessCode8;
        TransferBusinessCode transferBusinessCode9 = new TransferBusinessCode("RISK_CONTROL_FAILURE", 8, "MT000008");
        RISK_CONTROL_FAILURE = transferBusinessCode9;
        TransferBusinessCode transferBusinessCode10 = new TransferBusinessCode("OVER_LIMIT", 9, "MT000009");
        OVER_LIMIT = transferBusinessCode10;
        TransferBusinessCode transferBusinessCode11 = new TransferBusinessCode("REPEAT_RECEIVE", 10, "MT000010");
        REPEAT_RECEIVE = transferBusinessCode11;
        TransferBusinessCode transferBusinessCode12 = new TransferBusinessCode("REAL_NAME_VERIFY", 11, "MT000011");
        REAL_NAME_VERIFY = transferBusinessCode12;
        TransferBusinessCode transferBusinessCode13 = new TransferBusinessCode("ACCOUNT_LIMIT", 12, "MT000012");
        ACCOUNT_LIMIT = transferBusinessCode13;
        TransferBusinessCode transferBusinessCode14 = new TransferBusinessCode("ACCOUNT_ABNORMAL", 13, "MT000013");
        ACCOUNT_ABNORMAL = transferBusinessCode14;
        TransferBusinessCode transferBusinessCode15 = new TransferBusinessCode("TRANSFER_RECEIVED", 14, "MT000018");
        TRANSFER_RECEIVED = transferBusinessCode15;
        TransferBusinessCode transferBusinessCode16 = new TransferBusinessCode("TRANSFER_GROUP_ERROR", 15, "MT200001");
        TRANSFER_GROUP_ERROR = transferBusinessCode16;
        TransferBusinessCode transferBusinessCode17 = new TransferBusinessCode("TRANSFER_GROUP_SHARK_ERROR", 16, "MT200002");
        TRANSFER_GROUP_SHARK_ERROR = transferBusinessCode17;
        TransferBusinessCode transferBusinessCode18 = new TransferBusinessCode("AUTH_LIMIT", 17, "MT000050");
        AUTH_LIMIT = transferBusinessCode18;
        TransferBusinessCode transferBusinessCode19 = new TransferBusinessCode("BUSINESS_RISK", 18, "DY000001");
        BUSINESS_RISK = transferBusinessCode19;
        TransferBusinessCode transferBusinessCode20 = new TransferBusinessCode("USER_IDENTITY_ERROR", 19, "DY000002");
        USER_IDENTITY_ERROR = transferBusinessCode20;
        TransferBusinessCode transferBusinessCode21 = new TransferBusinessCode("POSTSCRIPT_ERROR", 20, "DY000003");
        POSTSCRIPT_ERROR = transferBusinessCode21;
        TransferBusinessCode transferBusinessCode22 = new TransferBusinessCode("OTHER_ERROR", 21, "DY000004");
        OTHER_ERROR = transferBusinessCode22;
        TransferBusinessCode[] transferBusinessCodeArr = {transferBusinessCode, transferBusinessCode2, transferBusinessCode3, transferBusinessCode4, transferBusinessCode5, transferBusinessCode6, transferBusinessCode7, transferBusinessCode8, transferBusinessCode9, transferBusinessCode10, transferBusinessCode11, transferBusinessCode12, transferBusinessCode13, transferBusinessCode14, transferBusinessCode15, transferBusinessCode16, transferBusinessCode17, transferBusinessCode18, transferBusinessCode19, transferBusinessCode20, transferBusinessCode21, transferBusinessCode22};
        $VALUES = transferBusinessCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(transferBusinessCodeArr);
    }

    public static TransferBusinessCode valueOf(String str) {
        return (TransferBusinessCode) Enum.valueOf(TransferBusinessCode.class, str);
    }

    public TransferBusinessCode(String str, int i, String str2) {
        this.value = str2;
    }
}
