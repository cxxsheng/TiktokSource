package com.bytedance.android.xr.common.notification;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class XrNotificationRequestAbandonReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XrNotificationRequestAbandonReason[] $VALUES;
    public static final XrNotificationRequestAbandonReason BLOCK_POLICY;

    public static EnumEntries<XrNotificationRequestAbandonReason> getEntries() {
        return $ENTRIES;
    }

    public static XrNotificationRequestAbandonReason[] values() {
        return (XrNotificationRequestAbandonReason[]) $VALUES.clone();
    }

    static {
        XrNotificationRequestAbandonReason xrNotificationRequestAbandonReason = new XrNotificationRequestAbandonReason();
        BLOCK_POLICY = xrNotificationRequestAbandonReason;
        XrNotificationRequestAbandonReason[] xrNotificationRequestAbandonReasonArr = {xrNotificationRequestAbandonReason};
        $VALUES = xrNotificationRequestAbandonReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xrNotificationRequestAbandonReasonArr);
    }

    public static XrNotificationRequestAbandonReason valueOf(String str) {
        return (XrNotificationRequestAbandonReason) Enum.valueOf(XrNotificationRequestAbandonReason.class, str);
    }
}
