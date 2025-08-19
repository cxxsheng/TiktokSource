package com.ss.android.ugc.aweme.rewarded_ad.draw.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("draw_ad_task_panel_schema")
/* loaded from: classes.dex */
public final class DrawAdTaskPanelSchema {
    public static final DrawAdTaskPanelSchema INSTANCE = new DrawAdTaskPanelSchema();

    @Group(isDefault = true)
    public static final String DEFAULT = "aweme://lynxview_popup?url=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Fad-site-adstyle-public%2Faweme_lite_draw_task_panel.js&dynamic=1&popup_enter_type=bottom&aspect_ratio=1.5&close_by_gesture=1&channel=ad_unity_lynx&bundle=aweme_lite_draw_task_panel%2Ftemplate.js";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getSchema() {
        boolean z;
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("draw_ad_task_panel_schema", "aweme://lynxview_popup?url=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Fad-site-adstyle-public%2Faweme_lite_draw_task_panel.js&dynamic=1&popup_enter_type=bottom&aspect_ratio=1.5&close_by_gesture=1&channel=ad_unity_lynx&bundle=aweme_lite_draw_task_panel%2Ftemplate.js");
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rew.dra3.ab.dra70", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
