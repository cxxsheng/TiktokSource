package com.ss.android.ugc.aweme.ad.video.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("aweme_long_video_ads")
/* loaded from: classes.dex */
public final class AwemeLongVideoAds {
    public static final AwemeLongVideoAds INSTANCE = new AwemeLongVideoAds();

    @Group
    public static final AdVideoInfo DEFAULT = new AdVideoInfo(1.5f, 120.0f);

    public final AdVideoInfo getDEFAULT() {
        return DEFAULT;
    }

    public final AdVideoInfo get() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            AdVideoInfo adVideoInfo = DEFAULT;
            AdVideoInfo adVideoInfo2 = (AdVideoInfo) settingsManager.getValueSafely("aweme_long_video_ads", AdVideoInfo.class, adVideoInfo);
            if (adVideoInfo2 != null) {
                return adVideoInfo2;
            }
            return adVideoInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.vi.ut.awe69", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
