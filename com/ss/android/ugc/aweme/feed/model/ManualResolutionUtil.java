package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ManualResolutionUtil {
    public static final ManualResolutionUtil INSTANCE = new ManualResolutionUtil();

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            JSONObject metaJson = aweme.getMetaJson();
            if (metaJson == null) {
                return false;
            }
            if (metaJson.optInt("enable_manual_ladder", 0) != 1) {
                return false;
            }
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.man14", "supman1res10", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }
}
