package com.ss.android.ugc.aweme.feed.api.bodyinject.jingxuan;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C20027813Ht;
import X.C20027913Hu;
import X.C787702vg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.DySelectAnchorAndLabelFrequencyControlExp;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedApiJXBrandBodyExt implements FeedApiBodyExt {
    public static FeedApiJXBrandBodyExt LJJIIJ() {
        return new FeedApiJXBrandBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        C20027913Hu c20027913Hu = DySelectAnchorAndLabelFrequencyControlExp.LIZ;
        if (DySelectAnchorAndLabelFrequencyControlExp.LIZIZ().LIZJ()) {
            try {
                C20027813Ht.LIZ();
                json.addProperty("jx_anchor_show_count", Integer.valueOf(C20027813Ht.LIZJ));
                C20027813Ht.LIZ();
                json.addProperty("daily_label_show_count", Integer.valueOf(C20027813Ht.LIZIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.bod1.jin1.FeedApiJXBrandBodyExt", "apar2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
