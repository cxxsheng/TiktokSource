package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C616740O0v;
import X.C849300XDh;
import X.C849320XDj;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import Y.AObjectS158S0100000_20;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ScrollCenterLayoutManager;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class SplitListBasePresenter extends QPresenter {
    public final Fragment a;
    public RecyclerView b;
    public SmartRefreshLayout c;
    public EzListAdapter<Integer, LandscapeFeedItem> d;
    public View e;
    public DoubleColorBallAnimationView f;
    public ViewGroup g;
    public boolean h;
    public final Lazy i;
    public C616740O0v j;

    public abstract C849300XDh V();

    public abstract C849320XDj W();

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.h = false;
    }

    public final C849320XDj U() {
        return (C849320XDj) this.i.getValue();
    }

    public final void X() {
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
    }

    public final void Z() {
        String aid;
        C849320XDj c849320XDjU = U();
        String strBl1 = c849320XDjU.bl1(c849320XDjU.d.getValue());
        int size = c849320XDjU.size();
        for (int i = 0; i < size; i++) {
            Aweme aweme = c849320XDjU.get(i).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(strBl1, aid)) {
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    RecyclerView recyclerView = this.b;
                    if (recyclerView != null) {
                        recyclerView.scrollToPosition(iIntValue);
                    }
                    if (iIntValue == 0) {
                        EzListViewModel.loadLatest$default(U(), false, 0, 3, null);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public void T() {
        U().d.observe(this.a, new AObjectS158S0100000_20(this, 56));
        U().l.observe(this.a, new AObjectS158S0100000_20(this, 57));
        U().observeLoadSuccess(new SplitListBasePresenter$addObserver$1(this, null));
        U().observeLoadError(new SplitListBasePresenter$addObserver$2(this, null));
        this.e = getQuery().find(R.id.mtc).view();
        this.f = (DoubleColorBallAnimationView) getQuery().find(R.id.loading_view).view();
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.f;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        U().f2431m.observe(this.a, new AObjectS146S0100000_6(this, 128));
        this.g = (ViewGroup) getQuery().find(R.id.error_view).view();
        View view2 = getQuery().find(R.id.hvv).view();
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 522));
        }
        getQuery().find(R.id.hvj).view();
        Y();
    }

    public void Y() {
        this.b = (RecyclerView) getQuery().find(R.id.yt8).view();
        this.d = V();
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new ScrollCenterLayoutManager(getQContext().context()));
            recyclerView.setAdapter(this.d);
        }
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) getQuery().find(R.id.s73).view();
        this.c = smartRefreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setEnableRefresh(true);
        }
        SmartRefreshLayout smartRefreshLayout2 = this.c;
        if (smartRefreshLayout2 != null) {
            smartRefreshLayout2.LIZ(new C616740O0v(getQContext().context()));
        }
        SmartRefreshLayout smartRefreshLayout3 = this.c;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.H0 = new OnRefreshListener() { // from class: X.0XDl
                @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                public final void onRefresh(RefreshLayout it) {
                    SmartRefreshLayout smartRefreshLayout4;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!EzListViewModel.loadLatest$default(this.a.U(), false, 0, 3, null) && (smartRefreshLayout4 = this.a.c) != null) {
                        smartRefreshLayout4.finishRefresh();
                    }
                }
            };
            smartRefreshLayout3.LIZIZ(true);
        }
        C616740O0v c616740O0v = new C616740O0v(getQContext().context());
        SmartRefreshLayout smartRefreshLayout4 = this.c;
        if (smartRefreshLayout4 != null) {
            smartRefreshLayout4.LJJIII(c616740O0v, -2);
        }
        this.j = c616740O0v;
        SmartRefreshLayout smartRefreshLayout5 = this.c;
        if (smartRefreshLayout5 != null) {
            smartRefreshLayout5.LJJIFFI(new OnLoadMoreListener() { // from class: X.0XDm
                @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                public final void onLoadMore(RefreshLayout it) {
                    SmartRefreshLayout smartRefreshLayout6;
                    Intrinsics.checkNotNullParameter(it, "it");
                    if (!EzListViewModel.loadMore$default(this.a.U(), false, 0, 3, null) && (smartRefreshLayout6 = this.a.c) != null) {
                        smartRefreshLayout6.finishLoadMore();
                    }
                }
            });
        }
    }

    public SplitListBasePresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 489));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        String aid;
        if (!this.h) {
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
            MutableLiveData<String> mutableLiveData = U().d;
            Aweme aweme = ((LandscapeFeedItem) qModel).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            mutableLiveData.setValue(aid);
            T();
            this.h = true;
        }
        EzListAdapter<Integer, LandscapeFeedItem> ezListAdapter = this.d;
        if (ezListAdapter != null) {
            EzListAdapter.LLLLLJIL(ezListAdapter);
        }
    }
}
