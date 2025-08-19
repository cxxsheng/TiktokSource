package com.ss.android.ugc.aweme.feed.statistics;

import X.C1024870cfS;
import X.C205105157k;
import X.C2200651Axo;
import X.C2254131D4m;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.notice.FTDListener;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarTabStatisticsListener implements FTDListener {
    public static volatile FamiliarTabStatisticsListener LIZ;

    public static FamiliarTabStatisticsListener LIZ() {
        if (LIZ == null) {
            synchronized (FamiliarTabStatisticsListener.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarTabStatisticsListener();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    @Deprecated(message = "后续迁移至朋友页生命周期")
    public final void o1() {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void p1(C1024870cfS c1024870cfS) {
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void q1() {
        C2254131D4m.LIZ.getClass();
        C2254131D4m.LJFF = null;
        C2254131D4m.LJII = null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void n1(C1024870cfS info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    @Override // com.ss.android.ugc.aweme.familiar.notice.FTDListener
    public final void m1(int i, String source) {
        C2200651Axo c2200651AxoLJIIIIZZ;
        boolean z;
        String str;
        Integer numLJII;
        Intrinsics.checkNotNullParameter(source, "source");
        C205105157k c205105157kLIZIZ = NoticeManager.LIZIZ(i);
        Integer numValueOf = null;
        if (c205105157kLIZIZ != null) {
            c2200651AxoLJIIIIZZ = c205105157kLIZIZ.LJIIIIZZ();
        } else {
            c2200651AxoLJIIIIZZ = null;
        }
        if (c2200651AxoLJIIIIZZ != null || (c205105157kLIZIZ != null && c205105157kLIZIZ.LIZJ() != null)) {
            z = true;
        } else {
            z = false;
        }
        int iLJI = NoticeManager.LJI(new int[]{i});
        if (z) {
            str = "profile_pic";
        } else if (iLJI > 0) {
            str = "number_dot";
        } else {
            str = "";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (c205105157kLIZIZ != null) {
            numLJII = c205105157kLIZIZ.LJII();
        } else {
            numLJII = null;
        }
        eventMapBuilder.appendParam("pull_type", numLJII);
        if (c205105157kLIZIZ != null) {
            numValueOf = Integer.valueOf(c205105157kLIZIZ.LJ());
        }
        eventMapBuilder.appendParam("count_type", numValueOf);
        eventMapBuilder.appendParam("notice_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("on_familiar_notice", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatisticsListener", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatisticsListener", "onSocialCountResponse", "(Ljava/lang/String;I)V", "0");
    }
}
