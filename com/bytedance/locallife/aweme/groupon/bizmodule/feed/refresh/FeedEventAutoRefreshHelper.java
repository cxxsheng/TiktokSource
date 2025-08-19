package com.bytedance.locallife.aweme.groupon.bizmodule.feed.refresh;

import X.C972830bJW;
import X.C973600bKl;
import X.C976300bP7;
import X.C979490bUG;
import X.C979530bUK;
import X.C989900bl3;
import X.InterfaceC982140bYX;
import X.InterfaceC982160bYZ;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.GrouponTabFeedsSettings;
import com.ss.android.ugc.aweme.bizmodule.c2feed.viewmodel.NearbyC2PartlyRefreshViewModel;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FeedEventAutoRefreshHelper implements InterfaceC982140bYX, InterfaceC982160bYZ {
    public static final C972830bJW<FeedEventAutoRefreshHelper> LJFF = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(51));
    public final NearbyPageType LIZ;
    public Fragment LIZIZ;
    public boolean LIZJ;
    public C973600bKl LIZLLL;
    public long LJ;

    @Override // X.InterfaceC982160bYZ
    public final void LIZIZ() {
        LIZLLL(RefreshType.COUPON_GET_SUCCESS);
    }

    public final void LIZJ() {
        int iIntValue;
        boolean z = true;
        this.LIZJ = true;
        C973600bKl c973600bKl = this.LIZLLL;
        if (c973600bKl != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
            GrouponTabFeedsSettings.LIZ.getClass();
            Integer numLIZLLL = GrouponTabFeedsSettings.LIZ().LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 5000;
            }
            if (jCurrentTimeMillis >= iIntValue && !C989900bl3.LJIILJJIL(this.LIZ)) {
                C979490bUG.LIZ(c973600bKl, this.LIZ);
                this.LJ = System.currentTimeMillis();
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (this.LIZLLL != null) {
            C979530bUK c979530bUK = new C979530bUK(0);
            c979530bUK.LIZIZ("type", "on_groupon_show", NearbyMonitorParameterType.METRIC);
            c979530bUK.LIZIZ("result", String.valueOf(z), NearbyMonitorParameterType.METRIC);
            c979530bUK.report();
        }
        this.LIZLLL = null;
    }

    public FeedEventAutoRefreshHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    @Override // X.InterfaceC982140bYX
    public final void LIZ(OrderMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZLLL(RefreshType.ORDER_MSG);
    }

    public final void LIZLLL(RefreshType refreshType) {
        NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ;
        if (this.LIZJ) {
            NearbyC2PartlyRefreshViewModel nearbyC2PartlyRefreshViewModelLIZ2 = C976300bP7.LIZ(this.LIZIZ);
            if (nearbyC2PartlyRefreshViewModelLIZ2 != null && nearbyC2PartlyRefreshViewModelLIZ2.d && (nearbyC2PartlyRefreshViewModelLIZ = C976300bP7.LIZ(this.LIZIZ)) != null) {
                nearbyC2PartlyRefreshViewModelLIZ.Yk1(this.LIZIZ);
                return;
            }
            return;
        }
        this.LIZLLL = new C973600bKl(RefreshScene.NOW, refreshType, null, null, null, null, false, null, 0, 508);
    }
}
