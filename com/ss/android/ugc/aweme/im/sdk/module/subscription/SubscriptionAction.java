package com.ss.android.ugc.aweme.im.sdk.module.subscription;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class SubscriptionAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscriptionAction[] $VALUES;
    public static final SubscriptionAction DELETE;
    public static final SubscriptionAction UN_FOLLOW;

    public static EnumEntries<SubscriptionAction> getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionAction[] values() {
        return (SubscriptionAction[]) $VALUES.clone();
    }

    static {
        SubscriptionAction subscriptionAction = new SubscriptionAction("DELETE", 0);
        DELETE = subscriptionAction;
        SubscriptionAction subscriptionAction2 = new SubscriptionAction("UN_FOLLOW", 1);
        UN_FOLLOW = subscriptionAction2;
        SubscriptionAction[] subscriptionActionArr = {subscriptionAction, subscriptionAction2};
        $VALUES = subscriptionActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscriptionActionArr);
    }

    public static SubscriptionAction valueOf(String str) {
        return (SubscriptionAction) Enum.valueOf(SubscriptionAction.class, str);
    }

    public SubscriptionAction(String str, int i) {
    }
}
