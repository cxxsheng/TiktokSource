package com.ss.android.ugc.aweme.commercialize.power;

import X.AbstractC899503Ws;
import X.C960540azh;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAdLowPowerLogTask extends AbstractC899503Ws {
    public static volatile FeedAdLowPowerLogTask LIZIZ;

    public static FeedAdLowPowerLogTask LJ() {
        if (LIZIZ == null) {
            synchronized (FeedAdLowPowerLogTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdLowPowerLogTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask
    public final String scene() {
        return "FeedAdLowPowerLog";
    }

    @Override // X.AbstractC899503Ws
    public final void LIZLLL(int i, C960540azh model) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exec downgrade to level: ");
        sb.append(i);
        Log.d("FeedAdLowPowerLog", StringBuilderCache.release(sb));
    }
}
