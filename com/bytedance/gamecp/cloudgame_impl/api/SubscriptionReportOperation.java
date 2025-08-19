package com.bytedance.gamecp.cloudgame_impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SubscriptionReportOperation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscriptionReportOperation[] $VALUES;
    public static final SubscriptionReportOperation APPROVE;
    public static final SubscriptionReportOperation CANCEL;
    public static final SubscriptionReportOperation EXPOSE;
    public static final SubscriptionReportOperation REJECT;

    public static EnumEntries<SubscriptionReportOperation> getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionReportOperation[] values() {
        return (SubscriptionReportOperation[]) $VALUES.clone();
    }

    static {
        SubscriptionReportOperation subscriptionReportOperation = new SubscriptionReportOperation("EXPOSE", 0);
        EXPOSE = subscriptionReportOperation;
        SubscriptionReportOperation subscriptionReportOperation2 = new SubscriptionReportOperation("REJECT", 1);
        REJECT = subscriptionReportOperation2;
        SubscriptionReportOperation subscriptionReportOperation3 = new SubscriptionReportOperation("CANCEL", 2);
        CANCEL = subscriptionReportOperation3;
        SubscriptionReportOperation subscriptionReportOperation4 = new SubscriptionReportOperation("APPROVE", 3);
        APPROVE = subscriptionReportOperation4;
        SubscriptionReportOperation[] subscriptionReportOperationArr = {subscriptionReportOperation, subscriptionReportOperation2, subscriptionReportOperation3, subscriptionReportOperation4};
        $VALUES = subscriptionReportOperationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscriptionReportOperationArr);
    }

    public static SubscriptionReportOperation valueOf(String str) {
        return (SubscriptionReportOperation) Enum.valueOf(SubscriptionReportOperation.class, str);
    }

    public SubscriptionReportOperation(String str, int i) {
    }
}
