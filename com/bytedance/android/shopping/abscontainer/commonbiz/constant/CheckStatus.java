package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CheckStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckStatus[] $VALUES;
    public static final CheckStatus CHECKING;
    public static final CheckStatus FAIL;
    public static final CheckStatus INIT;
    public static final CheckStatus SUCCESS;
    public static final CheckStatus TTPAY;

    public static EnumEntries<CheckStatus> getEntries() {
        return $ENTRIES;
    }

    public static CheckStatus[] values() {
        return (CheckStatus[]) $VALUES.clone();
    }

    static {
        CheckStatus checkStatus = new CheckStatus("INIT", 0);
        INIT = checkStatus;
        CheckStatus checkStatus2 = new CheckStatus("TTPAY", 1);
        TTPAY = checkStatus2;
        CheckStatus checkStatus3 = new CheckStatus("CHECKING", 2);
        CHECKING = checkStatus3;
        CheckStatus checkStatus4 = new CheckStatus("SUCCESS", 3);
        SUCCESS = checkStatus4;
        CheckStatus checkStatus5 = new CheckStatus("FAIL", 4);
        FAIL = checkStatus5;
        CheckStatus[] checkStatusArr = {checkStatus, checkStatus2, checkStatus3, checkStatus4, checkStatus5};
        $VALUES = checkStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkStatusArr);
    }

    public static CheckStatus valueOf(String str) {
        return (CheckStatus) Enum.valueOf(CheckStatus.class, str);
    }

    public CheckStatus(String str, int i) {
    }
}
