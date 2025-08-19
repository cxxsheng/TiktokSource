package com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.presenter;

import X.C1070760drT;
import X.C1178304cU;
import X.C1225190hsY;
import Y.AConsumerS113S0100000_26;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;
import com.ss.android.ugc.aweme.feed.detail_page_panel.utils.DetailPagePanelTracker;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* loaded from: classes20.dex */
public final class DPPPauseStayPresenter extends C1225190hsY {
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f9852t;

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
        Disposable disposable = this.f9852t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJJJZ() {
        this.s = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DPPPauseStayPresenter, panelStartTime: ");
        sb.append(this.s);
        C1070760drT.LIZIZ(StringBuilderCache.release(sb), true);
    }

    public final void LJJJLL() {
        if (this.s > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.s;
            this.s = 0L;
            DetailPagePanelTracker.LJII(this.q, jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DPPPauseStayPresenter, trackPanelStayTime when hidden, duration: ");
            sb.append(jCurrentTimeMillis);
            C1070760drT.LIZIZ(StringBuilderCache.release(sb), true);
        }
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        QArchLiveData<DetailPagePausePanelLayout.DetailPagePausePanelState> qArchLiveData;
        super.LJJJJJL(qModel);
        DetailPagePanelViewModel detailPagePanelViewModelLJJJJZ = LJJJJZ();
        if (detailPagePanelViewModelLJJJJZ != null && (qArchLiveData = detailPagePanelViewModelLJJJJZ.u) != null) {
            qArchLiveData.observe(getQContext().lifecycleOwner(), new C1178304cU(new ALambdaS910S0100000_26(this, 137)));
        }
        this.f9852t = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 138), 16));
    }
}
