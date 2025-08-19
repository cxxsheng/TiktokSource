package com.ss.android.ugc.aweme.feed.screenshot_panel.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ScreenshotPanelTracker {
    public static final ScreenshotPanelTracker INSTANCE = new ScreenshotPanelTracker();

    public static int LIZ(Aweme aweme) {
        if (aweme == null) {
            return 0;
        }
        if (aweme.getAwemeType() == 68) {
            return 37;
        }
        return 1;
    }

    @JvmStatic
    public static final void LJFF(boolean z) {
        String str;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshot_common_setting", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onSettingSwitch", "(Z)V", ProfileManager.VERSION);
    }

    public static void LJ(Aweme aweme, Integer num, String filePath) {
        boolean zBooleanValue;
        String aid;
        String string;
        Boolean boolIsEcomVideo;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (aweme != null && (boolIsEcomVideo = aweme.isEcomVideo()) != null) {
            zBooleanValue = boolIsEcomVideo.booleanValue();
        } else {
            zBooleanValue = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        if (zBooleanValue) {
            linkedHashMap.put("is_ecom_video", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("is_ecom_video", "0");
        }
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        linkedHashMap.put("screenshot_source", UGCMonitor.TYPE_VIDEO);
        linkedHashMap.put("bubble_identifier_key", filePath);
        if (num != null && (string = num.toString()) != null) {
            str = string;
        }
        linkedHashMap.put("screen_short_video_frame_time", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshot_photo_search_bubble", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onScreenshotPhotoSearchBubble", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LIZIZ(Aweme aweme, Integer num, String enterFrom, String str, String str2) {
        String aid;
        String string;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", enterFrom);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("screen_short_video_frame_time", string);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("stay_time", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("product_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_screen_short_panel_duration", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onEcomSearchScreenShortPanelDuration", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(ScreenshotPanelTracker screenshotPanelTracker, Aweme aweme, String enterFrom, String enterMethod, int i) {
        String panelType;
        String aid;
        String authorUid;
        if ((i & 16) != 0) {
            panelType = "screen_shot";
        } else {
            panelType = null;
        }
        screenshotPanelTracker.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", enterFrom);
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        linkedHashMap.put("author_id", str);
        linkedHashMap.put("enter_method", enterMethod);
        linkedHashMap.put("panel_type", panelType);
        INSTANCE.getClass();
        linkedHashMap.put("schema_type", String.valueOf(LIZ(aweme)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_photo_share", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onPhotoShareClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "0");
    }

    public static void LIZLLL(Aweme aweme, String enterFrom, String enterMethod, boolean z, String str, String str2, Integer num) {
        String aid;
        String authorUid;
        String str3;
        String string;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", enterFrom);
        String str4 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        linkedHashMap.put("enter_method", enterMethod);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("has_search_icon", str3);
        INSTANCE.getClass();
        linkedHashMap.put("schema_type", String.valueOf(LIZ(aweme)));
        if (str != null) {
            linkedHashMap.put("words_content", str);
        }
        linkedHashMap.put("words_intent", str2);
        if (num != null && (string = num.toString()) != null) {
            str4 = string;
        }
        linkedHashMap.put("screen_short_video_frame_time", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshot_panel_show", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onScreenshotPanelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void onScreenshotSharePanelShow$default(ScreenshotPanelTracker screenshotPanelTracker, Aweme aweme, String enterFrom, String enterMethod, String panelType, int i, Object obj) {
        String aid;
        String authorUid;
        if ((i & 8) != 0) {
            panelType = "screen_shot";
        }
        screenshotPanelTracker.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", enterFrom);
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        linkedHashMap.put("author_id", str);
        linkedHashMap.put("enter_method", enterMethod);
        linkedHashMap.put("panel_type", panelType);
        INSTANCE.getClass();
        linkedHashMap.put("schema_type", String.valueOf(LIZ(aweme)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screenshot_sharepanel_show", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onScreenshotSharePanelShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
