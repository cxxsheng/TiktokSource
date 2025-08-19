package com.ss.android.ugc.aweme.draw.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("draw_v3_retain_model_schema")
/* loaded from: classes.dex */
public final class DrawV3RetainModelSchema {
    public static final DrawV3RetainModelSchema INSTANCE = new DrawV3RetainModelSchema();

    @Group(isDefault = true)
    public static final String DEFAULT = "aweme://lynxview_popup?surl=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Funity%2Finspire-v3%2Fcard%2Faweme-draw%2Fretention%2Findex%2Frl_aweme-draw_retention_index_eb39d9e2.js&use_gecko_first=1&channel=exciting_template_douyin_lite&bundle=rl_aweme-draw_retention_index_eb39d9e2.js&enable_dynamic_v8=1&mask_color=000000a3";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getSchema() {
        boolean z;
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("draw_v3_retain_model_schema", "aweme://lynxview_popup?surl=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Funity%2Finspire-v3%2Fcard%2Faweme-draw%2Fretention%2Findex%2Frl_aweme-draw_retention_index_eb39d9e2.js&use_gecko_first=1&channel=exciting_template_douyin_lite&bundle=rl_aweme-draw_retention_index_eb39d9e2.js&enable_dynamic_v8=1&mask_color=000000a3");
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dra3.ab.dra53", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
