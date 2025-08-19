package com.ss.android.ugc.aweme.feed.api;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.HtsFeedParamReportExp;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedHotsoonBodyExt implements FeedApiBodyExt {
    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        try {
            if (((Number) HtsFeedParamReportExp.LIZ.getValue()).intValue() == 1) {
                json.addProperty("feed_req_index_hts", Integer.valueOf(FeedApi.LJIIIIZZ + 1));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.FeedHotsoonBodyExt", "apar2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
