package com.ss.android.ugc.aweme.teen.search.fragment;

import X.AbstractC1023460cdB;
import X.AbstractC1331840keZ;
import X.C0XH9;
import X.C1300240jpb;
import X.C1309370k4K;
import X.C1310780k6b;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1315180kDh;
import X.C1321780kOL;
import X.C1EAQ;
import X.C2249908kw;
import X.InterfaceC1017920cUF;
import X.InterfaceC1310810k6e;
import X.InterfaceC1512505pI;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAlbumFragment;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumModel;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair;
import com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchAlbumFeedViewHolder;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenSearchResultAlbumFragment extends TeenSearchResultAbsFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, InterfaceC1310810k6e {
    public static final /* synthetic */ int v = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13003m = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 897));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 896));
    public final AObjectS165S0100000_28 o = new AObjectS165S0100000_28(this, 219);
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 895));
    public C1321780kOL q;
    public DmtStatusView r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f13004t;
    public C1310780k6b u;

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d36db;
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/search/fragment/TeenSearchResultAlbumFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSearchResultAlbumFragment";
    }

    @Override // X.InterfaceC1311010k6y
    public final String getSubScene() {
        return "AlbumList";
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final TeenSearchViewModel AV() {
        return EV();
    }

    public final C1300240jpb CV() {
        return (C1300240jpb) this.n.getValue();
    }

    public final TeenSearchViewModel EV() {
        return (TeenSearchViewModel) this.f13003m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.s;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            return null;
        }
        return recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        C1321780kOL c1321780kOL = this.q;
        if (c1321780kOL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321780kOL = null;
        }
        return ((AbstractC1023460cdB) c1321780kOL.getModel()).isHasMore();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        CV().i.removeObserver(this.o);
        C1321780kOL c1321780kOL = this.q;
        if (c1321780kOL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321780kOL = null;
        }
        c1321780kOL.unBindView();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kOL, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void initPresenter() {
        ?? r1 = new BaseListPresenter<TeenSearchAlbumModel>() { // from class: X.0kOL
            @Override // X.C2244551CmQ
            public final void unBindModel() {
                Disposable disposable;
                AbstractC1313310kAg abstractC1313310kAg = (AbstractC1313310kAg) this.mModel;
                if (abstractC1313310kAg != null && (disposable = abstractC1313310kAg.a) != null) {
                    disposable.dispose();
                    if (abstractC1313310kAg.isLoading()) {
                        abstractC1313310kAg.mIsLoading = false;
                    }
                }
                super.unBindModel();
            }
        };
        this.q = r1;
        r1.LJJ(new C0XH9<TeenSearchAlbumPair>() { // from class: X.0k6g
            @Override // X.C0XH9
            public final void onLoadLatestResult(List<TeenSearchAlbumPair> list, boolean z) {
            }

            @Override // X.C0XH9
            public final void showLoadLatestError(Exception exc) {
            }

            @Override // X.C0XH9
            public final void showLoadLatestLoading() {
            }

            @Override // X.C0XH9
            public final void showLoadMoreLoading() {
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310780k6b c1310780k6b = this.a.u;
                if (c1310780k6b == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310780k6b = null;
                }
                c1310780k6b.showLoadMoreLoading();
            }

            @Override // X.C0XH9
            public final void showLoading() {
                if (!this.a.isViewValid()) {
                    return;
                }
                DmtStatusView dmtStatusView = this.a.r;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                    dmtStatusView = null;
                }
                dmtStatusView.showLoading();
            }

            @Override // X.C0XH9
            public final void showLoadEmpty() {
                this.a.CV().d.setValue(-1);
                View view = this.a.getView();
                if (view != null) {
                    final TeenSearchResultAlbumFragment teenSearchResultAlbumFragment = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0k6k
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = teenSearchResultAlbumFragment.EV().f13015m;
                            if (str == null) {
                                str = "";
                            }
                            C1311260k7N.LIZ(2, str, "list empty");
                            teenSearchResultAlbumFragment.EV().f13015m = null;
                        }
                    });
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310780k6b c1310780k6b = this.a.u;
                DmtStatusView dmtStatusView = null;
                if (c1310780k6b == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310780k6b = null;
                }
                c1310780k6b.setData(CollectionsKt__CollectionsKt.emptyList());
                DmtStatusView dmtStatusView2 = this.a.r;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                } else {
                    dmtStatusView = dmtStatusView2;
                }
                dmtStatusView.showEmpty();
            }

            @Override // X.C0XH9
            public final void showLoadMoreError(Exception exc) {
                this.a.CV().e.setValue(-2);
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310780k6b c1310780k6b = this.a.u;
                if (c1310780k6b == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310780k6b = null;
                }
                c1310780k6b.showLoadMoreError();
            }

            @Override // X.C0XH9
            public final void showLoadError(Exception exc) {
                this.a.CV().d.setValue(-2);
                View view = this.a.getView();
                if (view != null) {
                    final TeenSearchResultAlbumFragment teenSearchResultAlbumFragment = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0k6l
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = teenSearchResultAlbumFragment.EV().f13015m;
                            if (str == null) {
                                str = "";
                            }
                            C1311260k7N.LIZ(1, str, "network error");
                            teenSearchResultAlbumFragment.EV().f13015m = null;
                        }
                    });
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310780k6b c1310780k6b = this.a.u;
                DmtStatusView dmtStatusView = null;
                if (c1310780k6b == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310780k6b = null;
                }
                c1310780k6b.setData(CollectionsKt__CollectionsKt.emptyList());
                DmtStatusView dmtStatusView2 = this.a.r;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                } else {
                    dmtStatusView = dmtStatusView2;
                }
                dmtStatusView.showError();
            }

            @Override // X.C0XH9
            public final void onLoadMoreResult(List<TeenSearchAlbumPair> list, boolean z) {
                if (z) {
                    this.a.CV().u.setValue(list);
                    this.a.CV().e.setValue(0);
                } else {
                    this.a.CV().e.setValue(-1);
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310780k6b c1310780k6b = this.a.u;
                C1310780k6b c1310780k6b2 = null;
                if (c1310780k6b == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310780k6b = null;
                }
                c1310780k6b.LLLLZI(list);
                if (z) {
                    C1310780k6b c1310780k6b3 = this.a.u;
                    if (c1310780k6b3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        c1310780k6b2 = c1310780k6b3;
                    }
                    c1310780k6b2.resetLoadMoreState();
                    return;
                }
                C1310780k6b c1310780k6b4 = this.a.u;
                if (c1310780k6b4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c1310780k6b2 = c1310780k6b4;
                }
                c1310780k6b2.LLLLLLLLLL();
            }

            @Override // X.C0XH9
            public final void onRefreshResult(List<TeenSearchAlbumPair> datas, boolean z) {
                Intrinsics.checkNotNullParameter(datas, "datas");
                this.a.CV().d.setValue(0);
                this.a.CV().u.setValue(datas);
                View view = this.a.getView();
                if (view != null) {
                    final TeenSearchResultAlbumFragment teenSearchResultAlbumFragment = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0k6t
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = teenSearchResultAlbumFragment.EV().f13015m;
                            if (str == null) {
                                str = "";
                            }
                            C1311260k7N.LIZJ(str);
                            teenSearchResultAlbumFragment.EV().f13015m = null;
                        }
                    });
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                DmtStatusView dmtStatusView = this.a.r;
                C1310780k6b c1310780k6b = null;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                    dmtStatusView = null;
                }
                dmtStatusView.reset();
                DmtStatusView dmtStatusView2 = this.a.r;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                    dmtStatusView2 = null;
                }
                dmtStatusView2.setVisibility(8);
                if (((TeenSearchAlbumPair) CollectionsKt___CollectionsKt.first((List) datas)).isRecommend()) {
                    LinearLayout linearLayout = this.a.f13004t;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEmptyHeadView");
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(0);
                    C1310780k6b c1310780k6b2 = this.a.u;
                    if (c1310780k6b2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        c1310780k6b2 = null;
                    }
                    c1310780k6b2.setShowFooter(false);
                } else {
                    LinearLayout linearLayout2 = this.a.f13004t;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mEmptyHeadView");
                        linearLayout2 = null;
                    }
                    linearLayout2.setVisibility(8);
                    C1310780k6b c1310780k6b3 = this.a.u;
                    if (c1310780k6b3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        c1310780k6b3 = null;
                    }
                    c1310780k6b3.setShowFooter(true);
                }
                C1310780k6b c1310780k6b4 = this.a.u;
                if (c1310780k6b4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310780k6b4 = null;
                }
                c1310780k6b4.setData(datas);
                if (this.a.isActive()) {
                    RecyclerView recyclerView = this.a.s;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        recyclerView = null;
                    }
                    recyclerView.scrollToPosition(0);
                }
                if (z) {
                    C1310780k6b c1310780k6b5 = this.a.u;
                    if (c1310780k6b5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        c1310780k6b = c1310780k6b5;
                    }
                    c1310780k6b.resetLoadMoreState();
                    return;
                }
                C1310780k6b c1310780k6b6 = this.a.u;
                if (c1310780k6b6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c1310780k6b = c1310780k6b6;
                }
                c1310780k6b.LLLLLLLLLL();
            }
        });
        C1321780kOL c1321780kOL = this.q;
        if (c1321780kOL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321780kOL = null;
        }
        c1321780kOL.bindModel(new TeenSearchAlbumModel(CV()));
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void initViewModel() {
        EV().g.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 217));
        CV().i.observeForever(this.o);
        CV().l.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 218));
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1321780kOL c1321780kOL = this.q;
        if (c1321780kOL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321780kOL = null;
        }
        TeenSearchRequestParam teenSearchRequestParam = this.g;
        HashMap<String, String> mobMap = zV();
        c1321780kOL.getClass();
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        if (teenSearchRequestParam != null) {
            c1321780kOL.sendRequest(4, teenSearchRequestParam, mobMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void refreshData() {
        this.l = true;
        C1321780kOL c1321780kOL = this.q;
        if (c1321780kOL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321780kOL = null;
        }
        TeenSearchRequestParam teenSearchRequestParam = this.g;
        HashMap<String, String> mobMap = zV();
        c1321780kOL.getClass();
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        if (teenSearchRequestParam != null) {
            c1321780kOL.sendRequest(1, teenSearchRequestParam, mobMap);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        C1310780k6b c1310780k6b = this.u;
        if (c1310780k6b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1310780k6b = null;
        }
        c1310780k6b.LLLLLLLLLL();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0k6b, X.0kiK] */
    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void BV(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        if (context == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z9z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f13004t = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.s = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.r = dmtStatusView;
        RecyclerView recyclerView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS41S0100000_3(this, 428));
        builderCreateDefaultBuilder.setEmptyViewStatus(((DmtDefaultStatus.Builder) this.p.getValue()).build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        final TeenSearchViewModel teenSearchViewModelEV = EV();
        ?? r1 = new AbstractC1331840keZ<TeenSearchAlbumPair>(this, teenSearchViewModelEV, this) { // from class: X.0k6b
            public final InterfaceC1310810k6e B;
            public final C08SP C;

            @Override // X.AbstractC1334170kiK
            public final int LLLLIL(View view2) {
                if (view2 == null) {
                    return 0;
                }
                return (int) UIUtils.dip2Px(view2.getContext(), 95.0f);
            }

            @Override // X.AbstractC1334170kiK
            public final void LLLLLLLLL(DmtStatusView dmtStatusView2) {
                dmtStatusView2.setPadding(0, 0, 0, (int) UIUtils.dip2Px(dmtStatusView2.getContext(), 40.5f));
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                if (holder instanceof TeenSearchAlbumFeedViewHolder) {
                    EventBusWrapper.unregister(holder);
                }
            }

            @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                TeenSearchAlbumPair teenSearchAlbumPair;
                String str;
                String str2;
                String albumId;
                String albumId2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                int adapterPosition = holder.getAdapterPosition();
                String title = null;
                if (this.mItems != null && adapterPosition >= 0 && adapterPosition < getBasicItemCount() && (teenSearchAlbumPair = (TeenSearchAlbumPair) this.mItems.get(adapterPosition)) != null) {
                    if (teenSearchAlbumPair.isRecommend()) {
                        str = "search_result_recommend_show";
                        str2 = "search_result_recommend";
                    } else {
                        str = "search_result_show";
                        str2 = "search_result";
                    }
                    int adapterPosition2 = holder.getAdapterPosition();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String searchId = teenSearchAlbumPair.getSearchId();
                    String str3 = "";
                    if (searchId == null) {
                        searchId = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("search_id", searchId);
                    TeenAlbumInfo album = teenSearchAlbumPair.getAlbum();
                    if (album != null && (albumId2 = album.getAlbumId()) != null) {
                        str3 = albumId2;
                    }
                    eventMapBuilderNewBuilder.appendParam("search_result_id", str3);
                    eventMapBuilderNewBuilder.appendParam("rank", adapterPosition2);
                    eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
                    eventMapBuilderNewBuilder.appendParam("token_type", "video_mix");
                    eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.C.TC());
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.C.Hj());
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchAlbumFeedAdapter", "com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchAlbumFeedAdapter", "mobResultShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchAlbumPair;ILjava/lang/String;)V", "0");
                    int adapterPosition3 = holder.getAdapterPosition();
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    TeenAlbumInfo album2 = teenSearchAlbumPair.getAlbum();
                    if (album2 != null) {
                        albumId = album2.getAlbumId();
                    } else {
                        albumId = null;
                    }
                    eventMapBuilderNewBuilder2.appendParam("album_id", albumId);
                    TeenAlbumInfo album3 = teenSearchAlbumPair.getAlbum();
                    if (album3 != null) {
                        title = album3.getTitle();
                    }
                    eventMapBuilderNewBuilder2.appendParam("album_title", title);
                    eventMapBuilderNewBuilder2.appendParam("source", C1309370k4K.LJIIIIZZ(teenSearchAlbumPair.getAlbum()));
                    eventMapBuilderNewBuilder2.appendParam("rank", adapterPosition3);
                    eventMapBuilderNewBuilder2.appendParam("enter_from", str2);
                    eventMapBuilderNewBuilder2.appendParam("search_id", teenSearchAlbumPair.getSearchId());
                    eventMapBuilderNewBuilder2.appendParam("search_attach_info", teenSearchAlbumPair.getSearchAttachedInfo());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_album_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchAlbumFeedAdapter", "com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchAlbumFeedAdapter", "mobTeenAlbumShow", "(Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchAlbumPair;ILjava/lang/String;)V", "0");
                }
            }

            @Override // X.AbstractC1331840keZ
            public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36e7, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new TeenSearchAlbumFeedViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B, this.C);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.teen.search.model.TeenSearchAlbumPair, java.lang.Object] */
            @Override // X.AbstractC1331840keZ
            public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                ?? r4;
                TeenSearchAlbumFeedViewHolder teenSearchAlbumFeedViewHolder;
                Lifecycle lifecycle;
                ContextWrapper contextWrapper;
                String title = null;
                if (this.mItems != null && i >= 0 && i < getBasicItemCount() && (r4 = (TeenSearchAlbumPair) this.mItems.get(i)) != 0 && (viewHolder instanceof TeenSearchAlbumFeedViewHolder) && (teenSearchAlbumFeedViewHolder = (TeenSearchAlbumFeedViewHolder) viewHolder) != null) {
                    EventBusWrapper.register(teenSearchAlbumFeedViewHolder);
                    Object context2 = teenSearchAlbumFeedViewHolder.itemView.getContext();
                    if (context2 != null) {
                        int i2 = 20;
                        while (true) {
                            i2--;
                            if (i2 <= 0 || (context2 instanceof LifecycleOwner)) {
                                break;
                            }
                            if ((context2 instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context2) != null) {
                                context2 = contextWrapper.getBaseContext();
                            } else {
                                context2 = null;
                            }
                        }
                        if (!(context2 instanceof LifecycleOwner)) {
                            context2 = null;
                        }
                        LifecycleOwner lifecycleOwner = (LifecycleOwner) context2;
                        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                            lifecycle.addObserver((C1298060jm5) teenSearchAlbumFeedViewHolder.h.getValue());
                        }
                    }
                    teenSearchAlbumFeedViewHolder.a = r4;
                    teenSearchAlbumFeedViewHolder.bind(r4, i);
                    teenSearchAlbumFeedViewHolder.K0();
                    DmtTextView dmtTextView = teenSearchAlbumFeedViewHolder.g;
                    TeenAlbumInfo album = r4.getAlbum();
                    if (album != null) {
                        title = album.getTitle();
                    }
                    dmtTextView.setText(title);
                }
            }

            {
                Intrinsics.checkNotNullParameter(teenSearchViewModelEV, "teenSearchViewModel");
                Intrinsics.checkNotNullParameter(this, "getSearchMobParams");
                this.B = this;
                this.C = this;
            }
        };
        r1.o = this;
        this.u = r1;
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new WrapGridLayoutManager(context, 2, 0));
        recyclerView2.addItemDecoration(new C2249908kw((int) UIUtils.dip2Px(recyclerView2.getContext(), 10.0f), (int) UIUtils.dip2Px(recyclerView2.getContext(), 16.0f), false));
        recyclerView2.setItemAnimator(null);
        C1310780k6b c1310780k6b = this.u;
        if (c1310780k6b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1310780k6b = null;
        }
        recyclerView2.setAdapter(c1310780k6b);
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        C1315180kDh.LIZIZ(recyclerView, this, 2, true);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "buildBaseRecyclerView(...)");
        this.s = recyclerView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0k6m
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (view.getHeight() > 0) {
                    RecyclerView recyclerView4 = this.s;
                    RecyclerView recyclerView5 = null;
                    if (recyclerView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        recyclerView4 = null;
                    }
                    if (recyclerView4.getHeight() != view.getHeight()) {
                        RecyclerView recyclerView6 = this.s;
                        if (recyclerView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                            recyclerView6 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = recyclerView6.getLayoutParams();
                        layoutParams.height = view.getHeight();
                        RecyclerView recyclerView7 = this.s;
                        if (recyclerView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        } else {
                            recyclerView5 = recyclerView7;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView5, layoutParams);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC1310810k6e
    public final void F7(Context context, TeenSearchAlbumPair albumPair, int i, String enterFrom, SmartImageView view) {
        String albumId;
        String str;
        String str2;
        String str3;
        String albumId2;
        String title;
        String albumId3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(albumPair, "albumPair");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(view, "view");
        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
        Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
        String searchId = albumPair.getSearchId();
        String str4 = "";
        if (searchId == null) {
            searchId = "";
        }
        String searchAttachedInfo = albumPair.getSearchAttachedInfo();
        if (searchAttachedInfo == null) {
            searchAttachedInfo = "";
        }
        TeenAlbumInfo album = albumPair.getAlbum();
        if (album == null || (albumId = album.getAlbumId()) == null) {
            albumId = "";
        }
        C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
        c1311270k7OLJFF.LIZIZ = "Feed";
        c1311270k7OLJFF.LIZJ = "Album";
        c1311270k7OLJFF.LJIIJJI = 0;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//teen_mode_only/album_detail");
        smartRouteBuildRoute.withParam("album_info", (Serializable) albumPair.getAlbum());
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("enter_quality_session_id", c1311270k7OLJFF.LIZ);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("search_id", searchId);
        pairArr[2] = TuplesKt.to("search_attach_info", searchAttachedInfo);
        pairArr[3] = TuplesKt.to("search_result_id", albumId);
        pairArr[4] = TuplesKt.to("token_type", "video_mix");
        if (!this.k.containsKey("search_keyword")) {
            str = "";
        } else {
            str = this.k.get("search_keyword");
        }
        pairArr[5] = TuplesKt.to("search_keyword", str);
        if (!this.k.containsKey("search_method")) {
            str2 = "";
        } else {
            str2 = this.k.get("search_method");
        }
        pairArr[6] = TuplesKt.to("search_method", str2);
        smartRouteBuildRoute.withParam("mob_map", MapsKt__MapsKt.hashMapOf(pairArr));
        smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
        smartRouteBuildRoute.open();
        if (albumPair.isRecommend()) {
            str3 = "search_result_recommend_click";
        } else {
            str3 = "search_result_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String searchId2 = albumPair.getSearchId();
        if (searchId2 == null) {
            searchId2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("search_id", searchId2);
        TeenAlbumInfo album2 = albumPair.getAlbum();
        if (album2 != null && (albumId3 = album2.getAlbumId()) != null) {
            str4 = albumId3;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", str4);
        eventMapBuilderNewBuilder.appendParam("rank", i);
        eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
        eventMapBuilderNewBuilder.appendParam("token_type", "video_mix");
        eventMapBuilderNewBuilder.appendParam("button_type", "click_info");
        eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.k);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAlbumFragment", "com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAlbumFragment", "mobResultClick", "(Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchAlbumPair;ILjava/lang/String;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        TeenAlbumInfo album3 = albumPair.getAlbum();
        String strLJIIIIZZ = null;
        if (album3 != null) {
            albumId2 = album3.getAlbumId();
        } else {
            albumId2 = null;
        }
        eventMapBuilderNewBuilder2.appendParam("album_id", albumId2);
        TeenAlbumInfo album4 = albumPair.getAlbum();
        if (album4 != null) {
            title = album4.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder2.appendParam("album_title", title);
        TeenAlbumInfo album5 = albumPair.getAlbum();
        if (album5 != null) {
            strLJIIIIZZ = C1309370k4K.LJIIIIZZ(album5);
        }
        eventMapBuilderNewBuilder2.appendParam("source", strLJIIIIZZ);
        eventMapBuilderNewBuilder2.appendParam("rank", i);
        eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder2.appendParam("search_id", albumPair.getSearchId());
        eventMapBuilderNewBuilder2.appendParam("search_attach_info", albumPair.getSearchAttachedInfo());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_album_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAlbumFragment", "com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAlbumFragment", "mobTeenAlbumClick", "(Lcom/ss/android/ugc/aweme/teen/search/model/TeenSearchAlbumPair;ILjava/lang/String;)V", "0");
    }
}
