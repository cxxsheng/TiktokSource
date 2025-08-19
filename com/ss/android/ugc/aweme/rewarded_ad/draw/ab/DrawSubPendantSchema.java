package com.ss.android.ugc.aweme.rewarded_ad.draw.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("draw_sub_pendant_schema")
/* loaded from: classes.dex */
public final class DrawSubPendantSchema {
    public static final DrawSubPendantSchema INSTANCE = new DrawSubPendantSchema();

    @Group(isDefault = true)
    public static final String DEFAULT = "aweme://lynxview?url=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Fad-site-adstyle-public%2Faweme_lite_draw_sub_pendant.js&dynamic=1&channel=ad_unity_lynx&bundle=aweme_lite_draw_sub_pendant%2Ftemplate.js";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getSchema() {
        boolean z;
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("draw_sub_pendant_schema", "aweme://lynxview?url=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Fad-site-adstyle-public%2Faweme_lite_draw_sub_pendant.js&dynamic=1&channel=ad_unity_lynx&bundle=aweme_lite_draw_sub_pendant%2Ftemplate.js");
            if (stringValue.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                stringValue = DEFAULT;
            }
            Intrinsics.checkNotNull(stringValue);
            return stringValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rew.dra3.ab.dra58", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
