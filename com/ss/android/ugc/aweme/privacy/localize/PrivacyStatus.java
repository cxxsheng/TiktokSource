package com.ss.android.ugc.aweme.privacy.localize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class PrivacyStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrivacyStatus[] $VALUES;
    public static final PrivacyStatus Block;
    public static final PrivacyStatus NotOtherShow;
    public static final PrivacyStatus NotShow;
    public static final PrivacyStatus ReverseBlock;
    public static final PrivacyStatus ReverseNotOtherShow;

    public static EnumEntries<PrivacyStatus> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyStatus[] values() {
        return (PrivacyStatus[]) $VALUES.clone();
    }

    static {
        PrivacyStatus privacyStatus = new PrivacyStatus("Block", 0);
        Block = privacyStatus;
        PrivacyStatus privacyStatus2 = new PrivacyStatus("ReverseBlock", 1);
        ReverseBlock = privacyStatus2;
        PrivacyStatus privacyStatus3 = new PrivacyStatus("NotShow", 2);
        NotShow = privacyStatus3;
        PrivacyStatus privacyStatus4 = new PrivacyStatus("NotOtherShow", 3);
        NotOtherShow = privacyStatus4;
        PrivacyStatus privacyStatus5 = new PrivacyStatus("ReverseNotOtherShow", 4);
        ReverseNotOtherShow = privacyStatus5;
        PrivacyStatus[] privacyStatusArr = {privacyStatus, privacyStatus2, privacyStatus3, privacyStatus4, privacyStatus5};
        $VALUES = privacyStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(privacyStatusArr);
    }

    public static PrivacyStatus valueOf(String str) {
        return (PrivacyStatus) Enum.valueOf(PrivacyStatus.class, str);
    }

    public PrivacyStatus(String str, int i) {
    }
}
