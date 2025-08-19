package com.ss.android.ugc.aweme.draw.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("draw_v3_grand_award_schema")
/* loaded from: classes.dex */
public final class DrawV3GrandAwardSchema {
    public static final DrawV3GrandAwardSchema INSTANCE = new DrawV3GrandAwardSchema();

    @Group(isDefault = true)
    public static final String DEFAULT = "aweme://lynxview_popup?surl=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Funity%2Finspire-v2%2Fcard%2Faweme-draw%2Fthalia%2Findex%2Faweme-draw_thalia_index_dbcaeb5d.js&use_gecko_first=1&channel=exciting_template_douyin_lite&bundle=aweme-draw_thalia_index_dbcaeb5d.js&enable_canvas=1&enable_canvas_optimize=1&enable_dynamic_v8=1&group=thalia_draw&disable_share=1&share_group=0&config_version=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Funity%2Fplay-comp%2Fies-material%2Fc612a4f%2F";

    public final String getDEFAULT() {
        return DEFAULT;
    }

    public final String getSchema() {
        boolean z;
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("draw_v3_grand_award_schema", "aweme://lynxview_popup?surl=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Funity%2Finspire-v2%2Fcard%2Faweme-draw%2Fthalia%2Findex%2Faweme-draw_thalia_index_dbcaeb5d.js&use_gecko_first=1&channel=exciting_template_douyin_lite&bundle=aweme-draw_thalia_index_dbcaeb5d.js&enable_canvas=1&enable_canvas_optimize=1&enable_dynamic_v8=1&group=thalia_draw&disable_share=1&share_group=0&config_version=https%3A%2F%2Flf-reward-video.bytedcdn.com%2Fobj%2Funity%2Fplay-comp%2Fies-material%2Fc612a4f%2F");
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dra3.ab.dra60", "gsc", "java/lang/Throwable", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
