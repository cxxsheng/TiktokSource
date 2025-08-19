package com.ss.android.ugc.aweme.familiar.aggregation.story.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("story_v3_config")
/* loaded from: classes.dex */
public final class FamiliarStoryConfigSetting {
    static {
        new FamiliarStoryConfigSetting();
    }

    @JvmStatic
    public static final FamiliarStoryConfig getFamiliarStoryConfig() {
        try {
            return (FamiliarStoryConfig) SettingsManager.getInstance().getValue("story_v3_config", FamiliarStoryConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.ag.sto2.ex.fam27", "gfamsto3con", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
