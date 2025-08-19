package com.ss.android.ugc.aweme.enterprise.messagecard.view.customerservice.connection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class EnterpriseConnectionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterpriseConnectionStatus[] $VALUES;
    public static final EnterpriseConnectionStatus CONNECTED;
    public static final EnterpriseConnectionStatus CUSTOMER_CANCEL;
    public static final EnterpriseConnectionStatus IN_QUEUE;
    public static final EnterpriseConnectionStatus SYSTEM_CANCEL;
    public final String status;

    public static EnumEntries<EnterpriseConnectionStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static EnterpriseConnectionStatus[] values() {
        return (EnterpriseConnectionStatus[]) $VALUES.clone();
    }

    static {
        EnterpriseConnectionStatus enterpriseConnectionStatus = new EnterpriseConnectionStatus("IN_QUEUE", 0, "in_queue");
        IN_QUEUE = enterpriseConnectionStatus;
        EnterpriseConnectionStatus enterpriseConnectionStatus2 = new EnterpriseConnectionStatus("CONNECTED", 1, "connected");
        CONNECTED = enterpriseConnectionStatus2;
        EnterpriseConnectionStatus enterpriseConnectionStatus3 = new EnterpriseConnectionStatus("CUSTOMER_CANCEL", 2, "customer_cancel");
        CUSTOMER_CANCEL = enterpriseConnectionStatus3;
        EnterpriseConnectionStatus enterpriseConnectionStatus4 = new EnterpriseConnectionStatus("SYSTEM_CANCEL", 3, "system_cancel");
        SYSTEM_CANCEL = enterpriseConnectionStatus4;
        EnterpriseConnectionStatus[] enterpriseConnectionStatusArr = {enterpriseConnectionStatus, enterpriseConnectionStatus2, enterpriseConnectionStatus3, enterpriseConnectionStatus4};
        $VALUES = enterpriseConnectionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterpriseConnectionStatusArr);
    }

    public static EnterpriseConnectionStatus valueOf(String str) {
        return (EnterpriseConnectionStatus) Enum.valueOf(EnterpriseConnectionStatus.class, str);
    }

    public EnterpriseConnectionStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
