package com.bytedance.gamecp.cloudgame_impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SubscriptionModalStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscriptionModalStatus[] $VALUES;
    public static final SubscriptionModalStatus Displayable;
    public static final SubscriptionModalStatus UnDisplayable;

    public static EnumEntries<SubscriptionModalStatus> getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionModalStatus[] values() {
        return (SubscriptionModalStatus[]) $VALUES.clone();
    }

    static {
        SubscriptionModalStatus subscriptionModalStatus = new SubscriptionModalStatus("Displayable", 0);
        Displayable = subscriptionModalStatus;
        SubscriptionModalStatus subscriptionModalStatus2 = new SubscriptionModalStatus("UnDisplayable", 1);
        UnDisplayable = subscriptionModalStatus2;
        SubscriptionModalStatus[] subscriptionModalStatusArr = {subscriptionModalStatus, subscriptionModalStatus2};
        $VALUES = subscriptionModalStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscriptionModalStatusArr);
    }

    public static SubscriptionModalStatus valueOf(String str) {
        return (SubscriptionModalStatus) Enum.valueOf(SubscriptionModalStatus.class, str);
    }

    public SubscriptionModalStatus(String str, int i) {
    }
}
