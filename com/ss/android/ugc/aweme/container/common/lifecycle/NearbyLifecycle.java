package com.ss.android.ugc.aweme.container.common.lifecycle;

import X.C1003870c7a;
import X.C1003980c7l;
import X.C972830bJW;
import X.C979050bTY;
import X.C979170bTk;
import X.C979280bTv;
import X.C989890bl2;
import X.C989900bl3;
import X.InterfaceC978700bSz;
import X.InterfaceC989490bkO;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2SearchHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyLifecycle {
    public static final C972830bJW<NearbyLifecycle> LIZJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(197));
    public final NearbyPageType LIZ;
    public final List<InterfaceC989490bkO> LIZIZ;

    public final void LIZ() {
        Iterator<InterfaceC989490bkO> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().wU();
        }
    }

    public NearbyLifecycle(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZIZ(LeaveType leaveType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leave undertake = ");
        sb.append(leaveType);
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
        C989900bl3.LJIILL(this.LIZ);
        Keva keva = C1003980c7l.LIZ;
        C1003980c7l.LJIILJJIL(this.LIZ);
        C1003980c7l.LIZLLL(this.LIZ);
        C972830bJW<NearbyC2SearchHelper> c972830bJW = NearbyC2SearchHelper.LIZLLL;
        NearbyPageType pageType = this.LIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        NearbyC2SearchHelper nearbyC2SearchHelperLIZ = NearbyC2SearchHelper.LIZLLL.LIZ(pageType, true);
        if (nearbyC2SearchHelperLIZ != null) {
            if (leaveType == LeaveType.CHANGE_CITY) {
                nearbyC2SearchHelperLIZ.LIZJ = true;
            }
            nearbyC2SearchHelperLIZ.LIZIZ = true;
        }
        C989890bl2.LIZ = false;
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        NearbyGeneralBubbleManager.LIZJ(this.LIZ);
        NearbyPageType pageType2 = this.LIZ;
        Intrinsics.checkNotNullParameter(pageType2, "pageType");
        C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType2);
        if (c1003870c7aLJI != null) {
            c1003870c7aLJI.LJIIIIZZ = null;
        }
        C979050bTY c979050bTYLIZ = C979170bTk.LIZ(this.LIZ.getEnterFrom());
        if (c979050bTYLIZ != null) {
            c979050bTYLIZ.cl1(new InterfaceC978700bSz<C979280bTv>() { // from class: X.0bTm
                @Override // X.InterfaceC978700bSz
                public final TriggerType triggerType() {
                    return TriggerType.onLeavePage;
                }
            }, null);
        }
    }
}
