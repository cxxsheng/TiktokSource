package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.behavior;

import X.AbstractC21647719h2;
import X.C098S;
import X.C1225190hsY;
import X.C1BQH;
import X.C2284408qV;
import X.C554160Lhb;
import X.C565630M0g;
import X.InterfaceC1020910cZ4;
import X.InterfaceC2209471BSs;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class DPPPanelQuitPresenter extends C1225190hsY {
    public InterfaceC1020910cZ4 s;

    /* renamed from: t, reason: collision with root package name */
    public AbstractC21647719h2 f9864t;
    public long u;
    public long v;
    public final Lazy w = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 216));
    public final Lazy x = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 217));
    public final Lazy y = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 215));

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        getQuery().LJJ(new ALambdaS857S0100000_26(this, 275));
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        boolean z;
        Boolean boolValueOf;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        QArchLiveData<Integer> qArchLiveData3;
        Integer value;
        C554160Lhb c554160Lhb;
        QLiveData<String> qLiveData;
        QLiveData<Boolean> qLiveData2;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL = LJJJJLL();
        if (fragmentLJJJJLL == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.r;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
            qLiveData2.observe(fragmentLJJJJLL, (Observer) this.y.getValue());
        }
        DetailPagePanelParams detailPagePanelParams = this.q;
        if (detailPagePanelParams != null && (c554160Lhb = (C554160Lhb) detailPagePanelParams.C.getValue()) != null && (qLiveData = c554160Lhb.b) != null) {
            qLiveData.observe(fragmentLJJJJLL, new AObserverS238S0100000_4(this, 23));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData3 = detailPagePanelViewModelLJJJJZ.d) != null && (value = qArchLiveData3.getValue()) != null && value.intValue() == 3) {
            z = true;
        } else {
            z = false;
        }
        DetailPagePanelParams detailPagePanelParams2 = this.q;
        if (detailPagePanelParams2 != null) {
            boolValueOf = Boolean.valueOf(detailPagePanelParams2.f9845m);
        } else {
            boolValueOf = null;
        }
        if (!C098S.LIZIZ(boolValueOf) && !z) {
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ2.d) != null) {
                qArchLiveData2.observe(fragmentLJJJJLL, new C2284408qV(new ALambdaS910S0100000_26(this, 159)));
            }
        } else {
            this.u = System.currentTimeMillis();
        }
        this.v = System.currentTimeMillis();
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ3 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ3 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ3.b) != null) {
            qArchLiveData.observe(fragmentLJJJJLL, new C2284408qV(new ALambdaS910S0100000_26(this, BalanceExecutionNormalLow.ID)));
        }
        FragmentActivity activity = fragmentLJJJJLL.getActivity();
        if (activity == null) {
            return;
        }
        C1BQH c1bqhLIZ = TabChangeServiceImpl.LIZJ().LIZ(activity);
        this.s = c1bqhLIZ;
        if (c1bqhLIZ != null) {
            c1bqhLIZ.x7((InterfaceC2209471BSs) this.w.getValue());
        }
        AbstractC21647719h2.w.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
        this.f9864t = abstractC21647719h2LIZ;
        if (abstractC21647719h2LIZ != null) {
            abstractC21647719h2LIZ.Dl1(activity, (Observer) this.x.getValue());
        }
    }
}
