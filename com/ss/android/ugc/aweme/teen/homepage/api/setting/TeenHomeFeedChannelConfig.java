package com.ss.android.ugc.aweme.teen.homepage.api.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_home_feed_channel_config")
/* loaded from: classes.dex */
public final class TeenHomeFeedChannelConfig {

    @Group(isDefault = true)
    public static final TeenRecommendChannelExploreMorePopoverSettingsModel LIZ;

    static {
        new TeenHomeFeedChannelConfig();
        LIZ = new TeenRecommendChannelExploreMorePopoverSettingsModel();
    }

    @JvmStatic
    public static final TeenRecommendChannelExploreMorePopoverSettingsModel get() {
        Object objCreateFailure;
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            objCreateFailure = LIZ;
            TeenRecommendChannelExploreMorePopoverSettingsModel teenRecommendChannelExploreMorePopoverSettingsModel = (TeenRecommendChannelExploreMorePopoverSettingsModel) settingsManager.getValueSafely("teen_home_feed_channel_config", TeenRecommendChannelExploreMorePopoverSettingsModel.class, objCreateFailure);
            if (teenRecommendChannelExploreMorePopoverSettingsModel != null) {
                objCreateFailure = teenRecommendChannelExploreMorePopoverSettingsModel;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ho.api.set.tee44", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        TeenRecommendChannelExploreMorePopoverSettingsModel teenRecommendChannelExploreMorePopoverSettingsModel2 = LIZ;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = teenRecommendChannelExploreMorePopoverSettingsModel2;
        }
        return (TeenRecommendChannelExploreMorePopoverSettingsModel) objCreateFailure;
    }
}
