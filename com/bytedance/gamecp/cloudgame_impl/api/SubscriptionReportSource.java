package com.bytedance.gamecp.cloudgame_impl.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class SubscriptionReportSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubscriptionReportSource[] $VALUES;
    public static final SubscriptionReportSource DISCOVER_CARD;
    public static final SubscriptionReportSource FLOAT_PANEL;
    public static final SubscriptionReportSource GAMECP_PUSH;
    public final String reportName;
    public final int value;

    public static EnumEntries<SubscriptionReportSource> getEntries() {
        return $ENTRIES;
    }

    public final String getReportName() {
        return this.reportName;
    }

    public final int getValue() {
        return this.value;
    }

    public static SubscriptionReportSource[] values() {
        return (SubscriptionReportSource[]) $VALUES.clone();
    }

    static {
        SubscriptionReportSource subscriptionReportSource = new SubscriptionReportSource("GAMECP_PUSH", 0, 0, "specific_game_scene");
        GAMECP_PUSH = subscriptionReportSource;
        SubscriptionReportSource subscriptionReportSource2 = new SubscriptionReportSource("DISCOVER_CARD", 1, 1, "feed_cancel");
        DISCOVER_CARD = subscriptionReportSource2;
        SubscriptionReportSource subscriptionReportSource3 = new SubscriptionReportSource("FLOAT_PANEL", 2, 2, "setting_panel");
        FLOAT_PANEL = subscriptionReportSource3;
        SubscriptionReportSource[] subscriptionReportSourceArr = {subscriptionReportSource, subscriptionReportSource2, subscriptionReportSource3};
        $VALUES = subscriptionReportSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subscriptionReportSourceArr);
    }

    public static SubscriptionReportSource valueOf(String str) {
        return (SubscriptionReportSource) Enum.valueOf(SubscriptionReportSource.class, str);
    }

    public SubscriptionReportSource(String str, int i, int i2, String str2) {
        this.value = i2;
        this.reportName = str2;
    }
}
