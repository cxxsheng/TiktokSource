package com.ss.android.ugc.aweme.commercialize.service;

import X.AbstractC899503Ws;
import X.C490801ot;
import X.C960540azh;
import X.InterfaceC899403Wr;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedAdComponentPowerDowngradeTask extends AbstractC899503Ws {
    public static volatile FeedAdComponentPowerDowngradeTask LIZIZ;

    public static FeedAdComponentPowerDowngradeTask LJ() {
        if (LIZIZ == null) {
            synchronized (FeedAdComponentPowerDowngradeTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedAdComponentPowerDowngradeTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.power.IFeedAdPowerDowngradeTask
    public final String scene() {
        return "Component";
    }

    @Override // X.AbstractC899503Ws
    public final void LIZLLL(int i, C960540azh model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C490801ot c490801ot = FeedAdComponentPowerDowngradeOpt.LIZ;
        FeedAdComponentPowerDowngradeOpt.LJ = i;
        FeedAdComponentPowerDowngradeOpt.LJFF = model;
        Iterator it = ((ArrayList) FeedAdComponentPowerDowngradeOpt.LIZLLL).iterator();
        while (it.hasNext()) {
            ((InterfaceC899403Wr) it.next()).LIZ(i);
        }
    }
}
