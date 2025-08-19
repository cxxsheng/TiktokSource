package com.bytedance.locallife.aweme.groupon.container.impl.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class FeedTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FeedTab[] $VALUES;
    public static final FeedTab FOOD;
    public static final FeedTab RECOMMEND;
    public final int tabId;
    public final String tabName;

    public static EnumEntries<FeedTab> getEntries() {
        return $ENTRIES;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public static FeedTab[] values() {
        return (FeedTab[]) $VALUES.clone();
    }

    static {
        FeedTab feedTab = new FeedTab("RECOMMEND", 0, 0, "推荐");
        RECOMMEND = feedTab;
        FeedTab feedTab2 = new FeedTab("FOOD", 1, 10001, "美食");
        FOOD = feedTab2;
        FeedTab[] feedTabArr = {feedTab, feedTab2};
        $VALUES = feedTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(feedTabArr);
    }

    public static FeedTab valueOf(String str) {
        return (FeedTab) Enum.valueOf(FeedTab.class, str);
    }

    public FeedTab(String str, int i, int i2, String str2) {
        this.tabId = i2;
        this.tabName = str2;
    }
}
