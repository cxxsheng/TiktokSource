package com.ss.android.ugc.aweme.payment.repurchase.bottom;

import X.AbstractC1076190e0E;
import X.AnonymousClass0998;
import X.C1174204bp;
import X.C1692800u2l;
import X.C1695870u7i;
import X.C816770VuC;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.payment.experiment.PaymentRePurchaseExperiment;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IAPRePurchaseBottomActionPresenter extends AbstractC1076190e0E {
    public RePurchaseVM r;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        C816770VuC.LIZJ(this, 8);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 841));
    }

    public final AnonymousClass0998 LJJJJLI() {
        Map<String, AnonymousClass0998> map;
        RePurchaseVM rePurchaseVM = this.r;
        String aid = null;
        if (rePurchaseVM == null || (map = rePurchaseVM.a) == null) {
            return null;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        }
        return (AnonymousClass0998) ((LinkedHashMap) map).get(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        NextLiveData<Pair<String, AnonymousClass0998>> nextLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        RePurchaseVM rePurchaseVM = (RePurchaseVM) ViewModelProviders.of(getQContext().activity()).get(RePurchaseVM.class);
        this.r = rePurchaseVM;
        if (rePurchaseVM != null && (nextLiveData = rePurchaseVM.b) != null) {
            nextLiveData.observe(fragment, new C1174204bp(new ALambdaS903S0100000_19(this, 536)));
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        boolean z;
        String eventType;
        String aid;
        String strLIZLLL;
        FeedParam feedParamP;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        boolean z2 = true;
        if (paymentStatusUtils.isChargeAwemeAndNotLimitedFree(LJJIJLIJ()) && !paymentStatusUtils.hasAwemePaid(LJJIJLIJ())) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        if (interfaceC1659530tB6 == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        if (!Intrinsics.areEqual(eventType, "playlet")) {
            return false;
        }
        boolean zLIZ = PaymentRePurchaseExperiment.LIZ();
        if (!z || !zLIZ || C1692800u2l.LJFF(LJJIJLIJ())) {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShow for aid=");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Long lValueOf = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" series=[");
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            strLIZLLL = C1695870u7i.LIZLLL(awemeLJJIJLIJ2);
        } else {
            strLIZLLL = null;
        }
        sb.append(strLIZLLL);
        sb.append("][");
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            lValueOf = Long.valueOf(awemeLJJIJLIJ3.getSeriesCurrentEpisode());
        }
        sb.append(lValueOf);
        sb.append("],result =");
        sb.append(z2);
        ALog.i("IAPRePurchaseBottomActionPresenter", StringBuilderCache.release(sb));
        return z2;
    }

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 841));
    }
}
