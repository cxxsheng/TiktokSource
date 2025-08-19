package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractC899503Ws;
import X.C960540azh;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLiveWidgetPowerDowngradeOpt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAdLiveWidgetPowerDowngradeTask extends AbstractC899503Ws {
    public static volatile FeedAdLiveWidgetPowerDowngradeTask LIZIZ;

    public static FeedAdLiveWidgetPowerDowngradeTask LJ() {
        if (LIZIZ == null) {
            synchronized (FeedAdLiveWidgetPowerDowngradeTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdLiveWidgetPowerDowngradeTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask
    public final String scene() {
        return "LiveWidget";
    }

    @Override // X.AbstractC899503Ws
    public final void LIZLLL(int i, C960540azh model) {
        Intrinsics.checkNotNullParameter(model, "model");
        FeedAdLiveWidgetPowerDowngradeOpt.LIZIZ = i;
    }
}
