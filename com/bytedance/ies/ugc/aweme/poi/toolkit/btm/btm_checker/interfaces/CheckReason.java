package com.bytedance.ies.ugc.aweme.poi.toolkit.btm.btm_checker.interfaces;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class CheckReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckReason[] $VALUES;
    public static final CheckReason BTM_INVALID;
    public static final CheckReason COVER_BTM_NULL;
    public static final CheckReason COVER_BTM_PRE_CD_NULL;
    public static final CheckReason SUCCESS;

    public static EnumEntries<CheckReason> getEntries() {
        return $ENTRIES;
    }

    public static CheckReason[] values() {
        return (CheckReason[]) $VALUES.clone();
    }

    static {
        CheckReason checkReason = new CheckReason("SUCCESS", 0);
        SUCCESS = checkReason;
        CheckReason checkReason2 = new CheckReason("COVER_BTM_NULL", 1);
        COVER_BTM_NULL = checkReason2;
        CheckReason checkReason3 = new CheckReason("COVER_BTM_PRE_CD_NULL", 2);
        COVER_BTM_PRE_CD_NULL = checkReason3;
        CheckReason checkReason4 = new CheckReason("BTM_INVALID", 3);
        BTM_INVALID = checkReason4;
        CheckReason[] checkReasonArr = {checkReason, checkReason2, checkReason3, checkReason4};
        $VALUES = checkReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkReasonArr);
    }

    public static CheckReason valueOf(String str) {
        return (CheckReason) Enum.valueOf(CheckReason.class, str);
    }

    public CheckReason(String str, int i) {
    }
}
