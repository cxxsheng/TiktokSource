package com.ss.android.ugc.aweme.innerpush.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class InnerPushDismissReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InnerPushDismissReason[] $VALUES;
    public static final InnerPushDismissReason TIMEOUT = new InnerPushDismissReason("TIMEOUT", 0);
    public static final InnerPushDismissReason USER_DISMISS = new InnerPushDismissReason("USER_DISMISS", 1);
    public static final InnerPushDismissReason KICKED = new InnerPushDismissReason("KICKED", 2);
    public static final InnerPushDismissReason CONSUMED = new InnerPushDismissReason("CONSUMED", 3);
    public static final InnerPushDismissReason SYSTEM = new InnerPushDismissReason("SYSTEM", 4);
    public static final InnerPushDismissReason UNKNOWN = new InnerPushDismissReason("UNKNOWN", 5);

    public static final /* synthetic */ InnerPushDismissReason[] $values() {
        return new InnerPushDismissReason[]{TIMEOUT, USER_DISMISS, KICKED, CONSUMED, SYSTEM, UNKNOWN};
    }

    public static EnumEntries<InnerPushDismissReason> getEntries() {
        return $ENTRIES;
    }

    public static InnerPushDismissReason[] values() {
        return (InnerPushDismissReason[]) $VALUES.clone();
    }

    static {
        InnerPushDismissReason[] innerPushDismissReasonArr$values = $values();
        $VALUES = innerPushDismissReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(innerPushDismissReasonArr$values);
    }

    public static InnerPushDismissReason valueOf(String str) {
        return (InnerPushDismissReason) Enum.valueOf(InnerPushDismissReason.class, str);
    }

    public InnerPushDismissReason(String str, int i) {
    }
}
