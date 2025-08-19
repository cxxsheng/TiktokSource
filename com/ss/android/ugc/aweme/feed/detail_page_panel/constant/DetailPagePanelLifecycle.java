package com.ss.android.ugc.aweme.feed.detail_page_panel.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class DetailPagePanelLifecycle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetailPagePanelLifecycle[] $VALUES;
    public static final DetailPagePanelLifecycle HIDDEN;
    public static final DetailPagePanelLifecycle HIDING;
    public static final DetailPagePanelLifecycle PAUSE;
    public static final DetailPagePanelLifecycle RESUME;
    public static final DetailPagePanelLifecycle SHOW;
    public static final DetailPagePanelLifecycle SHOWING;

    public static EnumEntries<DetailPagePanelLifecycle> getEntries() {
        return $ENTRIES;
    }

    public static DetailPagePanelLifecycle[] values() {
        return (DetailPagePanelLifecycle[]) $VALUES.clone();
    }

    static {
        DetailPagePanelLifecycle detailPagePanelLifecycle = new DetailPagePanelLifecycle("SHOWING", 0);
        SHOWING = detailPagePanelLifecycle;
        DetailPagePanelLifecycle detailPagePanelLifecycle2 = new DetailPagePanelLifecycle("SHOW", 1);
        SHOW = detailPagePanelLifecycle2;
        DetailPagePanelLifecycle detailPagePanelLifecycle3 = new DetailPagePanelLifecycle("RESUME", 2);
        RESUME = detailPagePanelLifecycle3;
        DetailPagePanelLifecycle detailPagePanelLifecycle4 = new DetailPagePanelLifecycle("PAUSE", 3);
        PAUSE = detailPagePanelLifecycle4;
        DetailPagePanelLifecycle detailPagePanelLifecycle5 = new DetailPagePanelLifecycle("HIDING", 4);
        HIDING = detailPagePanelLifecycle5;
        DetailPagePanelLifecycle detailPagePanelLifecycle6 = new DetailPagePanelLifecycle("HIDDEN", 5);
        HIDDEN = detailPagePanelLifecycle6;
        DetailPagePanelLifecycle[] detailPagePanelLifecycleArr = {detailPagePanelLifecycle, detailPagePanelLifecycle2, detailPagePanelLifecycle3, detailPagePanelLifecycle4, detailPagePanelLifecycle5, detailPagePanelLifecycle6};
        $VALUES = detailPagePanelLifecycleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detailPagePanelLifecycleArr);
    }

    public static DetailPagePanelLifecycle valueOf(String str) {
        return (DetailPagePanelLifecycle) Enum.valueOf(DetailPagePanelLifecycle.class, str);
    }

    public DetailPagePanelLifecycle(String str, int i) {
    }
}
