package com.ss.android.ugc.aweme.homepage.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PopViewRejectReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopViewRejectReason[] $VALUES;
    public static final PopViewRejectReason POPVIEW_LOC_CHECK_FAILED;
    public static final PopViewRejectReason POPVIEW_PIZZA_CONFIG_NULL;
    public static final PopViewRejectReason POPVIEW_PIZZA_VERIFY_FAILED;
    public static final PopViewRejectReason TRIGGER_IDENTIFY_NULL;
    public final int reason;

    public static EnumEntries<PopViewRejectReason> getEntries() {
        return $ENTRIES;
    }

    public final int getReason() {
        return this.reason;
    }

    public static PopViewRejectReason[] values() {
        return (PopViewRejectReason[]) $VALUES.clone();
    }

    static {
        PopViewRejectReason popViewRejectReason = new PopViewRejectReason("TRIGGER_IDENTIFY_NULL", 0, 1);
        TRIGGER_IDENTIFY_NULL = popViewRejectReason;
        PopViewRejectReason popViewRejectReason2 = new PopViewRejectReason("POPVIEW_LOC_CHECK_FAILED", 1, 2);
        POPVIEW_LOC_CHECK_FAILED = popViewRejectReason2;
        PopViewRejectReason popViewRejectReason3 = new PopViewRejectReason("POPVIEW_PIZZA_VERIFY_FAILED", 2, 3);
        POPVIEW_PIZZA_VERIFY_FAILED = popViewRejectReason3;
        PopViewRejectReason popViewRejectReason4 = new PopViewRejectReason("POPVIEW_PIZZA_CONFIG_NULL", 3, 4);
        POPVIEW_PIZZA_CONFIG_NULL = popViewRejectReason4;
        PopViewRejectReason[] popViewRejectReasonArr = {popViewRejectReason, popViewRejectReason2, popViewRejectReason3, popViewRejectReason4};
        $VALUES = popViewRejectReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popViewRejectReasonArr);
    }

    public static PopViewRejectReason valueOf(String str) {
        return (PopViewRejectReason) Enum.valueOf(PopViewRejectReason.class, str);
    }

    public PopViewRejectReason(String str, int i, int i2) {
        this.reason = i2;
    }
}
