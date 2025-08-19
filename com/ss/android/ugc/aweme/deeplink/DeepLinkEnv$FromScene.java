package com.ss.android.ugc.aweme.deeplink;

/* loaded from: classes21.dex */
public enum DeepLinkEnv$FromScene {
    DEFAULT_KNOWN("未知"),
    DEEPLINK("DeeplinkActivity"),
    PUSH("系统通知栏"),
    THIRD_APP("第三方应用"),
    AD("广告投放"),
    Z_LINK("zlink"),
    APP_LINK("applink"),
    MINI_APP("小程序"),
    NEW_USE_LANDING("新用户承接"),
    LANDING("冷启landing跳转"),
    SHARE("分享回流"),
    QR("二维码扫描"),
    INNER_IM("inner_push站内信"),
    LIVE("直播"),
    COMMERCIAL("商业化"),
    COMMERCIAL_CNY("商业化春节活动"),
    CROSS_PLATFORM("crossplatform"),
    JSB("jsbridge_should_override"),
    INNER_PUSH("站内推送自建通道"),
    VISUAL_SEARCH("视觉搜索结果页打开端外传入的详情页"),
    IM("im内部跳转"),
    GCP_XPLAY_GAME("云游戏"),
    CUSTOMER_SERVICE("商家客服"),
    LUCKY_FISSION_REFLOW("活动回流承接链路优化"),
    INNER_DEEPLINK_OPTIMIZE("内部deeplink调起改造"),
    DEEPLINK_CUT_OPTIMIZE("冷启唤端deeplink裁剪改造");

    public String description;

    DeepLinkEnv$FromScene(String str) {
        this.description = str;
    }
}
