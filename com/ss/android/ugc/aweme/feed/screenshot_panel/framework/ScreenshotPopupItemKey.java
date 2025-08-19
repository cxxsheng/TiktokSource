package com.ss.android.ugc.aweme.feed.screenshot_panel.framework;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ScreenshotPopupItemKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenshotPopupItemKey[] $VALUES;
    public static final ScreenshotPopupItemKey CUSTOMER_SERVICE;
    public static final ScreenshotPopupItemKey REPORT;
    public static final ScreenshotPopupItemKey REPOST;
    public static final ScreenshotPopupItemKey SEARCH;
    public static final ScreenshotPopupItemKey SHARE;
    public static final ScreenshotPopupItemKey SHARE_INSIDE;
    public final String key;

    public static EnumEntries<ScreenshotPopupItemKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ScreenshotPopupItemKey[] values() {
        return (ScreenshotPopupItemKey[]) $VALUES.clone();
    }

    static {
        ScreenshotPopupItemKey screenshotPopupItemKey = new ScreenshotPopupItemKey("SHARE", 0, "share");
        SHARE = screenshotPopupItemKey;
        ScreenshotPopupItemKey screenshotPopupItemKey2 = new ScreenshotPopupItemKey("SHARE_INSIDE", 1, "share_inside");
        SHARE_INSIDE = screenshotPopupItemKey2;
        ScreenshotPopupItemKey screenshotPopupItemKey3 = new ScreenshotPopupItemKey("SEARCH", 2, "search");
        SEARCH = screenshotPopupItemKey3;
        ScreenshotPopupItemKey screenshotPopupItemKey4 = new ScreenshotPopupItemKey("CUSTOMER_SERVICE", 3, "c_service");
        CUSTOMER_SERVICE = screenshotPopupItemKey4;
        ScreenshotPopupItemKey screenshotPopupItemKey5 = new ScreenshotPopupItemKey("REPORT", 4, "report");
        REPORT = screenshotPopupItemKey5;
        ScreenshotPopupItemKey screenshotPopupItemKey6 = new ScreenshotPopupItemKey("REPOST", 5, UGCMonitor.TYPE_REPOST);
        REPOST = screenshotPopupItemKey6;
        ScreenshotPopupItemKey[] screenshotPopupItemKeyArr = {screenshotPopupItemKey, screenshotPopupItemKey2, screenshotPopupItemKey3, screenshotPopupItemKey4, screenshotPopupItemKey5, screenshotPopupItemKey6};
        $VALUES = screenshotPopupItemKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenshotPopupItemKeyArr);
    }

    public static ScreenshotPopupItemKey valueOf(String str) {
        return (ScreenshotPopupItemKey) Enum.valueOf(ScreenshotPopupItemKey.class, str);
    }

    public ScreenshotPopupItemKey(String str, int i, String str2) {
        this.key = str2;
    }
}
