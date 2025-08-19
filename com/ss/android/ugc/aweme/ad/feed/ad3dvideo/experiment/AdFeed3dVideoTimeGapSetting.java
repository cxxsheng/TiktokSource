package com.ss.android.ugc.aweme.ad.feed.ad3dvideo.experiment;

import X.C451201iV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("ad_feed_3d_video_time_gap")
/* loaded from: classes.dex */
public final class AdFeed3dVideoTimeGapSetting {
    public static final AdFeed3dVideoTimeGapSetting INSTANCE = new AdFeed3dVideoTimeGapSetting();

    @Group(isDefault = true)
    public static final C451201iV DEFAULT = new C451201iV();

    public final C451201iV getTimeGapConfig() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C451201iV c451201iV = DEFAULT;
            Object valueSafely = settingsManager.getValueSafely("ad_feed_3d_video_time_gap", C451201iV.class, c451201iV);
            if (valueSafely instanceof C451201iV) {
                C451201iV c451201iV2 = (C451201iV) valueSafely;
                if (c451201iV2 != null) {
                    return c451201iV2;
                }
            }
            return c451201iV;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.ad3.ex.adf9", "gtigapcon", "java/lang/NullPointerException", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
