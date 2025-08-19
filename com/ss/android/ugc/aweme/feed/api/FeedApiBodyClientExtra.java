package com.ss.android.ugc.aweme.feed.api;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C3195015q;
import X.C787702vg;
import X.C905003Yv;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import com.ss.android.ugc.aweme.feed.experiment.FeedRequestExceptionOpt;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedApiBodyClientExtra implements FeedApiBodyExt {
    public static FeedApiBodyClientExtra LJJIIJ() {
        return new FeedApiBodyClientExtra();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (C3195015q.LIZ()) {
            Integer num = recommendApiParam.LJI;
            boolean z = false;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = recommendApiParam.LIZ;
            if (num2 != null && num2.intValue() == 0 && FeedApi.LJIIIIZZ == 0) {
                z = true;
            }
            FeedRequestExceptionOpt.LIZLLL(new ALambdaS178S1100000_1(json, C905003Yv.LIZ(iIntValue, feedParams.LJIILIIL, z), 25));
        }
    }
}
