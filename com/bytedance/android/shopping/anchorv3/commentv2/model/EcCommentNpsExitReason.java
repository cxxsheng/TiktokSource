package com.bytedance.android.shopping.anchorv3.commentv2.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class EcCommentNpsExitReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EcCommentNpsExitReason[] $VALUES;
    public static final EcCommentNpsExitReason CLOSE;
    public static final EcCommentNpsExitReason INVALID_REASON;
    public static final EcCommentNpsExitReason SUBMIT;
    public final int reason;

    public static EnumEntries<EcCommentNpsExitReason> getEntries() {
        return $ENTRIES;
    }

    public final int getReason() {
        return this.reason;
    }

    public static EcCommentNpsExitReason[] values() {
        return (EcCommentNpsExitReason[]) $VALUES.clone();
    }

    static {
        EcCommentNpsExitReason ecCommentNpsExitReason = new EcCommentNpsExitReason("INVALID_REASON", 0, -1);
        INVALID_REASON = ecCommentNpsExitReason;
        EcCommentNpsExitReason ecCommentNpsExitReason2 = new EcCommentNpsExitReason("SUBMIT", 1, 0);
        SUBMIT = ecCommentNpsExitReason2;
        EcCommentNpsExitReason ecCommentNpsExitReason3 = new EcCommentNpsExitReason("CLOSE", 2, 1);
        CLOSE = ecCommentNpsExitReason3;
        EcCommentNpsExitReason[] ecCommentNpsExitReasonArr = {ecCommentNpsExitReason, ecCommentNpsExitReason2, ecCommentNpsExitReason3};
        $VALUES = ecCommentNpsExitReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ecCommentNpsExitReasonArr);
    }

    public static EcCommentNpsExitReason valueOf(String str) {
        return (EcCommentNpsExitReason) Enum.valueOf(EcCommentNpsExitReason.class, str);
    }

    public EcCommentNpsExitReason(String str, int i, int i2) {
        this.reason = i2;
    }
}
