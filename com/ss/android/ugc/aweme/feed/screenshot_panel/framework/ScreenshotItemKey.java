package com.ss.android.ugc.aweme.feed.screenshot_panel.framework;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes48.dex */
public final class ScreenshotItemKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenshotItemKey[] $VALUES;
    public static final ScreenshotItemKey CUSTOMER_SERVICE;
    public static final ScreenshotItemKey INSIDE_SHARE;
    public static final ScreenshotItemKey QQ;
    public static final ScreenshotItemKey QZONE;
    public static final ScreenshotItemKey SAVE_LOCAL;
    public static final ScreenshotItemKey SIMILAR_PRODUCT;
    public static final ScreenshotItemKey TOUTIAO;
    public static final ScreenshotItemKey WECHAT;
    public static final ScreenshotItemKey WECHAT_MOMENT;
    public static final ScreenshotItemKey WEIBO;
    public final String key;

    public static EnumEntries<ScreenshotItemKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static ScreenshotItemKey[] values() {
        return (ScreenshotItemKey[]) $VALUES.clone();
    }

    static {
        ScreenshotItemKey screenshotItemKey = new ScreenshotItemKey("INSIDE_SHARE", 0, "inside");
        INSIDE_SHARE = screenshotItemKey;
        ScreenshotItemKey screenshotItemKey2 = new ScreenshotItemKey("WECHAT", 1, "wechat");
        WECHAT = screenshotItemKey2;
        ScreenshotItemKey screenshotItemKey3 = new ScreenshotItemKey("WECHAT_MOMENT", 2, "wechat_moment");
        WECHAT_MOMENT = screenshotItemKey3;
        ScreenshotItemKey screenshotItemKey4 = new ScreenshotItemKey("QQ", 3, "qq");
        QQ = screenshotItemKey4;
        ScreenshotItemKey screenshotItemKey5 = new ScreenshotItemKey("QZONE", 4, "qzone");
        QZONE = screenshotItemKey5;
        ScreenshotItemKey screenshotItemKey6 = new ScreenshotItemKey("WEIBO", 5, "weibo");
        WEIBO = screenshotItemKey6;
        ScreenshotItemKey screenshotItemKey7 = new ScreenshotItemKey("TOUTIAO", 6, "toutiao");
        TOUTIAO = screenshotItemKey7;
        ScreenshotItemKey screenshotItemKey8 = new ScreenshotItemKey("SIMILAR_PRODUCT", 7, "similar_product");
        SIMILAR_PRODUCT = screenshotItemKey8;
        ScreenshotItemKey screenshotItemKey9 = new ScreenshotItemKey("CUSTOMER_SERVICE", 8, "c_service");
        CUSTOMER_SERVICE = screenshotItemKey9;
        ScreenshotItemKey screenshotItemKey10 = new ScreenshotItemKey("SAVE_LOCAL", 9, "save_local");
        SAVE_LOCAL = screenshotItemKey10;
        ScreenshotItemKey[] screenshotItemKeyArr = {screenshotItemKey, screenshotItemKey2, screenshotItemKey3, screenshotItemKey4, screenshotItemKey5, screenshotItemKey6, screenshotItemKey7, screenshotItemKey8, screenshotItemKey9, screenshotItemKey10};
        $VALUES = screenshotItemKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenshotItemKeyArr);
    }

    public static ScreenshotItemKey valueOf(String str) {
        return (ScreenshotItemKey) Enum.valueOf(ScreenshotItemKey.class, str);
    }

    public ScreenshotItemKey(String str, int i, String str2) {
        this.key = str2;
    }
}
