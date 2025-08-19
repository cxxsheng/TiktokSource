package com.ss.android.downloadad.api.constant;

import com.ss.android.download.api.constant.BaseConstants;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes30.dex */
public interface AdBaseConstants extends BaseConstants {
    public static final int DEFAULT_CONCURRENT_COUNT = Runtime.getRuntime().availableProcessors() + 1;
    public static final int DOWNLOAD_AFTER_JUMP = 1;
    public static final int DOWNLOAD_IMMEDIATELY = 0;
    public static final int DOWNLOAD_OPEN_MARKET_WITH_BUTTON_AND_ITEM_CLICK = 3;
    public static final int DOWNLOAD_OPEN_MARKET_WITH_BUTTON_CLICK = 2;
    public static final int DOWNLOAD_SCENE_DETAIL = 1;
    public static final int DOWNLOAD_SCENE_NORMAL = 0;
    public static final int ENABLE_DEEP_LINK_ONLY = 2;
    public static final int ENABLE_NORMAL_AND_DEEP_LINK = 1;
    public static final int ENABLE_NORMAL_LINK_ONLY = 0;
    public static final int TYPE_GAME = 2;
    public static final int TYPE_RECOMMEND_DOWNLOAD_MODEL = 1;

    public @interface SlardarMonitorUrls {
        public static final List<String> SLARDAR_DEFAULT_CONFIG_URLS = Arrays.asList("https://mon.snssdk.com/monitor/appmonitor/v2/settings", "https://monsetting.toutiao.com/monitor/appmonitor/v2/settings");
        public static final List<String> SLARDAR_DEFAULT_REPORT_URLS = Arrays.asList("https://mon.snssdk.com/monitor/collect/", "https://mon.toutiao.com/monitor/collect/", "https://mon.toutiaocloud.com/monitor/collect/", "https://mon.toutiaocloud.net/monitor/collect/");
    }
}
