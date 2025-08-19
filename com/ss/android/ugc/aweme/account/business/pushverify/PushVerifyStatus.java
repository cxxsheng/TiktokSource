package com.ss.android.ugc.aweme.account.business.pushverify;

import X.C0VJK;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PushVerifyStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PushVerifyStatus[] $VALUES;
    public static final PushVerifyStatus ALLOWED;
    public static final C0VJK Companion;
    public static final PushVerifyStatus EXPIRED;
    public static final PushVerifyStatus FAILED;
    public static final PushVerifyStatus INITIAL;
    public static final PushVerifyStatus REJECTED;
    public final String status;

    public static EnumEntries<PushVerifyStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static PushVerifyStatus[] values() {
        return (PushVerifyStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0VJK] */
    static {
        PushVerifyStatus pushVerifyStatus = new PushVerifyStatus("INITIAL", 0, "initial");
        INITIAL = pushVerifyStatus;
        PushVerifyStatus pushVerifyStatus2 = new PushVerifyStatus("ALLOWED", 1, "allowed");
        ALLOWED = pushVerifyStatus2;
        PushVerifyStatus pushVerifyStatus3 = new PushVerifyStatus("REJECTED", 2, "rejected");
        REJECTED = pushVerifyStatus3;
        PushVerifyStatus pushVerifyStatus4 = new PushVerifyStatus("EXPIRED", 3, "expired");
        EXPIRED = pushVerifyStatus4;
        PushVerifyStatus pushVerifyStatus5 = new PushVerifyStatus("FAILED", 4, "failed");
        FAILED = pushVerifyStatus5;
        PushVerifyStatus[] pushVerifyStatusArr = {pushVerifyStatus, pushVerifyStatus2, pushVerifyStatus3, pushVerifyStatus4, pushVerifyStatus5};
        $VALUES = pushVerifyStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pushVerifyStatusArr);
        Companion = new Object() { // from class: X.0VJK
        };
    }

    public static PushVerifyStatus valueOf(String str) {
        return (PushVerifyStatus) Enum.valueOf(PushVerifyStatus.class, str);
    }

    public PushVerifyStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
