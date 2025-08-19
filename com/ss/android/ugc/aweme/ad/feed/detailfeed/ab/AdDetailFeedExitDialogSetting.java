package com.ss.android.ugc.aweme.ad.feed.detailfeed.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("reward_native_soft_ad_mission_popup_schema")
/* loaded from: classes.dex */
public final class AdDetailFeedExitDialogSetting {
    public static final AdDetailFeedExitDialogSetting INSTANCE = new AdDetailFeedExitDialogSetting();

    @Group(isDefault = true)
    public static final String DEFAULT = "aweme://lynxview_popup?channel=ad_unity_lynx&bundle=reward_popup%2Ftemplate.js&url=https%3A%2F%2Flf-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Finspire%2Faweme%2Fpopup%2Fbase%2Ftemplate.js&dynamic=1";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getSchema() {
        boolean z;
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("reward_native_soft_ad_mission_popup_schema", "aweme://lynxview_popup?channel=ad_unity_lynx&bundle=reward_popup%2Ftemplate.js&url=https%3A%2F%2Flf-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Finspire%2Faweme%2Fpopup%2Fbase%2Ftemplate.js&dynamic=1");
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.det2.ab.add15", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
