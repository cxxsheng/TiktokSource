package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick;

import X.C1225190hsY;
import X.C1229360hzH;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1231290i2O;
import X.C1BCP;
import X.C513900Jyr;
import X.C857370XdU;
import X.InterfaceC1231300i2P;
import X.InterfaceC534800KrT;
import Y.AConsumerS113S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.c2feed.DPPC2FeedForPauseKt;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS499S0200000_26;

/* loaded from: classes20.dex */
public final class DPPC2FeedPresenter extends C1225190hsY {
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9850t = true;
    public InterfaceC534800KrT u;

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Fragment fragmentLJJJJLL;
        FragmentManager childFragmentManager;
        DetailPagePanelParams detailPagePanelParams;
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        super.LJJJJJL(qModel);
        Fragment fragmentLJJJJLL2 = LJJJJLL();
        if (fragmentLJJJJLL2 == null || !fragmentLJJJJLL2.isAdded() || (fragmentLJJJJLL = LJJJJLL()) == null || (childFragmentManager = fragmentLJJJJLL.getChildFragmentManager()) == null || (detailPagePanelParams = this.q) == null) {
            return;
        }
        C2ComposerImpl c2ComposerImpl = (C2ComposerImpl) C1231290i2O.LIZ(C2Scene.FEED_RECOMMEND_PAGE, DPPC2FeedForPauseKt.LIZ(detailPagePanelParams));
        c2ComposerImpl.LJFF(childFragmentManager, R.id.gf6);
        C1229360hzH.LIZIZ(LJJJJLL());
        if (C857370XdU.LIZLLL()) {
            this.f9850t = false;
            DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
            if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData2 = detailPagePanelViewModelLJJJJZ.w) != null) {
                qArchLiveData2.observe(getQContext().lifecycleOwner(), new C513900Jyr(new ALambdaS499S0200000_26(this, c2ComposerImpl, 24)), true);
            }
        } else {
            this.f9850t = true;
            LJJJLL(c2ComposerImpl, this, new C1229730hzs(new C1BCP((String) null, (String) null, (String) null, 15)));
        }
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ2 = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ2 != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ2.u) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C513900Jyr(new ALambdaS499S0200000_26(this, c2ComposerImpl, 25)));
        }
        this.s = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, c2ComposerImpl, 26), 15));
    }

    public static final void LJJJLL(InterfaceC1231300i2P interfaceC1231300i2P, DPPC2FeedPresenter dPPC2FeedPresenter, InterfaceC534800KrT interfaceC534800KrT) {
        if (interfaceC534800KrT instanceof C1229730hzs) {
            interfaceC1231300i2P.M70(interfaceC534800KrT, IDispatcher.EventType.STICKY_CONSUMED_REPEAT);
        } else if ((interfaceC534800KrT instanceof C1229680hzn) && (dPPC2FeedPresenter.u instanceof C1229730hzs)) {
            interfaceC1231300i2P.M70(interfaceC534800KrT, IDispatcher.EventType.NONE);
        }
        dPPC2FeedPresenter.u = interfaceC534800KrT;
    }
}
