package com.ss.android.ugc.aweme.search.visualsearch;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class VisualImageGuideTracker {
    public long LIZ;
    public long LIZIZ;

    public final void pageStart() {
        this.LIZ = System.currentTimeMillis();
    }

    public final void trigger() {
        this.LIZIZ = System.currentTimeMillis();
    }

    public final void guideShow(boolean z, String pageName) throws JSONException {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_name", pageName);
            if (z) {
                jSONObject.put("full_show_time", jCurrentTimeMillis - this.LIZ);
                jSONObject.put("page_start_to_trigger", this.LIZIZ - this.LIZ);
            }
            jSONObject.put("real_show_time", jCurrentTimeMillis - this.LIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.vis13", "gus", "org/json/JSONException", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("visual_image_guide_show_tracker", jSONObject, "com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker", "com.ss.android.ugc.aweme.search.visualsearch.VisualImageGuideTracker", "guideShow", "(ZLjava/lang/String;)V", "0");
    }
}
