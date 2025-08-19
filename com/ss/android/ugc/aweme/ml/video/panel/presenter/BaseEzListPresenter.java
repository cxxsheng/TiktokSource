package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.AbstractC850240XGx;
import X.C0O18;
import X.C2384121IEl;
import X.C510240Jsx;
import X.C850300XHd;
import X.C850470XHu;
import X.C850490XHw;
import X.C850500XHx;
import Y.AObserverS213S0300000_20;
import Y.AObserverS250S0100000_20;
import Y.AObserverS390S0200000_20;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.AlbumQModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseEzListPresenter extends QFragmentPresenter {
    public final Lazy a;
    public RecyclerView b;
    public EzListAdapter<C850470XHu, ?> c;
    public final TransmitHandler d;
    public int e;

    public abstract AbstractC850240XGx<?, ?> LLJJL();

    public abstract void LLJLIL(RecyclerView recyclerView, MetaInfo2 metaInfo2);

    public abstract void LLJLILLLLZIIL();

    public abstract void LLJLLL();

    public abstract void LLJZIJLIL(RecyclerView recyclerView);

    public abstract void LLL(RecyclerView recyclerView, int i);

    public abstract boolean LLLFF();

    public final C850300XHd LLJL() {
        return (C850300XHd) this.a.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseEzListPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 518));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseEzListPresenter_<init>_uiHandler");
        this.d = transmitHandler;
        this.e = -1;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        if (!hasBind() && (qModel instanceof AlbumQModel)) {
            LLJL().d.observe(getQContext().lifecycleOwner(), new C510240Jsx(new ALambdaS493S0200000_20(this, qModel, 68)));
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.scwang.smartrefresh.layout.SmartRefreshLayout");
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view;
            smartRefreshLayout.setEnableRefresh(false);
            smartRefreshLayout.LIZIZ(false);
        }
    }

    public void LLJZ(MetaInfo2 metaInfo, AlbumQModel model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.p5j).viewNullable();
        if (recyclerView == null) {
            return;
        }
        this.b = recyclerView;
        final AbstractC850240XGx<?, ?> abstractC850240XGxLLJJL = LLJJL();
        abstractC850240XGxLLJJL.getClass();
        abstractC850240XGxLLJJL.d = model.b;
        abstractC850240XGxLLJJL.f = model.c;
        abstractC850240XGxLLJJL.g = metaInfo.getEpisodePageType();
        C2384121IEl albumInfo = metaInfo.getAlbumInfo();
        if (albumInfo == null || (str = albumInfo.LJJIJIL) == null) {
            str = "";
        }
        abstractC850240XGxLLJJL.e = str;
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.scwang.smartrefresh.layout.SmartRefreshLayout");
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view;
        smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.0XHM
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout it) {
                Intrinsics.checkNotNullParameter(it, "it");
                EzListViewModel.loadLatest$default(abstractC850240XGxLLJJL, false, 0, 3, null);
            }
        };
        smartRefreshLayout.LIZ(new C0O18(getQContext().context()));
        abstractC850240XGxLLJJL.observeRefreshing(new BaseEzListPresenter$onMetaInfoReady$2(this, null));
        abstractC850240XGxLLJJL.observeLoadError(new BaseEzListPresenter$onMetaInfoReady$3(this, smartRefreshLayout, null));
        abstractC850240XGxLLJJL.observeLoadSuccess(new BaseEzListPresenter$onMetaInfoReady$4(smartRefreshLayout, this, null));
        C850500XHx c850500XHxLJIIIZ = C850490XHw.LJIIIZ(this);
        c850500XHxLJIIIZ.f.observe(getQContext().lifecycleOwner(), new AObserverS213S0300000_20(model, abstractC850240XGxLLJJL, this, 1));
        c850500XHxLJIIIZ.h.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 33));
        c850500XHxLJIIIZ.l.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(this, 34));
        LLJL().a.observe(getQContext().lifecycleOwner(), new AObserverS250S0100000_20(abstractC850240XGxLLJJL, 35));
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(null);
            LLJLIL(recyclerView2, metaInfo);
        }
        LLJL().f.observe(getQContext().lifecycleOwner(), new AObserverS390S0200000_20(abstractC850240XGxLLJJL, this, 7));
    }
}
