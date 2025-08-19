package com.ss.android.ugc.aweme.search.smart.rerank;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class CheckStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckStatus[] $VALUES;
    public static final CheckStatus FORBIDDEN_BY_INTERVAL;
    public static final CheckStatus FORBIDDEN_BY_NOT_LOGIN;
    public static final CheckStatus FORBIDDEN_BY_OTHER_BUSINESS;
    public static final CheckStatus INTERMEDIATE_ALLOW;
    public static final CheckStatus WAITE_ALLOW;

    public static EnumEntries<CheckStatus> getEntries() {
        return $ENTRIES;
    }

    public static CheckStatus[] values() {
        return (CheckStatus[]) $VALUES.clone();
    }

    static {
        CheckStatus checkStatus = new CheckStatus("INTERMEDIATE_ALLOW", 0);
        INTERMEDIATE_ALLOW = checkStatus;
        CheckStatus checkStatus2 = new CheckStatus("FORBIDDEN_BY_INTERVAL", 1);
        FORBIDDEN_BY_INTERVAL = checkStatus2;
        CheckStatus checkStatus3 = new CheckStatus("FORBIDDEN_BY_OTHER_BUSINESS", 2);
        FORBIDDEN_BY_OTHER_BUSINESS = checkStatus3;
        CheckStatus checkStatus4 = new CheckStatus("WAITE_ALLOW", 3);
        WAITE_ALLOW = checkStatus4;
        CheckStatus checkStatus5 = new CheckStatus("FORBIDDEN_BY_NOT_LOGIN", 4);
        FORBIDDEN_BY_NOT_LOGIN = checkStatus5;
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
