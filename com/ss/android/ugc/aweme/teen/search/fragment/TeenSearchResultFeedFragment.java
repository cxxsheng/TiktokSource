package com.ss.android.ugc.aweme.teen.search.fragment;

import X.AbstractC1023460cdB;
import X.AbstractC1328450kZ6;
import X.C0XH9;
import X.C1298460jmj;
import X.C1304650jwi;
import X.C1305870jyg;
import X.C1310790k6c;
import X.C1311260k7N;
import X.C1311270k7O;
import X.C1315180kDh;
import X.C1321790kOM;
import X.C1EAQ;
import X.C2249908kw;
import X.InterfaceC1017920cUF;
import X.InterfaceC1477705jg;
import X.InterfaceC1512505pI;
import Y.ACListenerS41S0100000_3;
import Y.AObjectS146S0100000_6;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultFeedFragment;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchAwemeModel;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenSearchResultFeedFragment extends TeenSearchResultAbsFragment implements InterfaceC1017920cUF, InterfaceC1512505pI, InterfaceC1477705jg {
    public static final /* synthetic */ int u = 0;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13005m = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 337));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 899));
    public final AObjectS165S0100000_28 o = new AObjectS165S0100000_28(this, 221);
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 898));
    public C1321790kOM q;
    public DmtStatusView r;
    public RecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public C1310790k6c f13006t;

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d36de;
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/search/fragment/TeenSearchResultFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSearchResultFeedFragment";
    }

    @Override // X.InterfaceC1311010k6y
    public final String getSubScene() {
        return "VideoList";
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i) {
    }

    @Override // X.InterfaceC1477705jg
    public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i) {
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        loadMore();
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final TeenSearchViewModel AV() {
        return EV();
    }

    public final C1304650jwi CV() {
        return (C1304650jwi) this.n.getValue();
    }

    public final TeenSearchViewModel EV() {
        return (TeenSearchViewModel) this.f13005m.getValue();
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
        C1321790kOM c1321790kOM = this.q;
        if (c1321790kOM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321790kOM = null;
        }
        return ((AbstractC1023460cdB) c1321790kOM.getModel()).isHasMore();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        CV().i.removeObserver(this.o);
        C1321790kOM c1321790kOM = this.q;
        if (c1321790kOM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321790kOM = null;
        }
        c1321790kOM.unBindView();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kOM, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void initPresenter() {
        ?? r1 = new BaseListPresenter<TeenSearchAwemeModel>() { // from class: X.0kOM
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
        r1.LJJ(new C0XH9<Aweme>() { // from class: X.0k6h
            @Override // X.C0XH9
            public final void onLoadLatestResult(List<Aweme> list, boolean z) {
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
                C1310790k6c c1310790k6c = this.a.f13006t;
                if (c1310790k6c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c = null;
                }
                c1310790k6c.showLoadMoreLoading();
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
                    final TeenSearchResultFeedFragment teenSearchResultFeedFragment = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0k6n
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = teenSearchResultFeedFragment.EV().f13015m;
                            if (str == null) {
                                str = "";
                            }
                            C1311260k7N.LIZ(2, str, "list empty");
                            teenSearchResultFeedFragment.EV().f13015m = null;
                        }
                    });
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310790k6c c1310790k6c = this.a.f13006t;
                DmtStatusView dmtStatusView = null;
                if (c1310790k6c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c = null;
                }
                c1310790k6c.setData(CollectionsKt__CollectionsKt.emptyList());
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
                C1310790k6c c1310790k6c = this.a.f13006t;
                if (c1310790k6c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c = null;
                }
                c1310790k6c.showLoadMoreError();
            }

            @Override // X.C0XH9
            public final void showLoadError(Exception exc) {
                this.a.CV().d.setValue(-2);
                View view = this.a.getView();
                if (view != null) {
                    final TeenSearchResultFeedFragment teenSearchResultFeedFragment = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0k6o
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = teenSearchResultFeedFragment.EV().f13015m;
                            if (str == null) {
                                str = "";
                            }
                            C1311260k7N.LIZ(1, str, "network error");
                            teenSearchResultFeedFragment.EV().f13015m = null;
                        }
                    });
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310790k6c c1310790k6c = this.a.f13006t;
                DmtStatusView dmtStatusView = null;
                if (c1310790k6c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c = null;
                }
                c1310790k6c.setData(CollectionsKt__CollectionsKt.emptyList());
                DmtStatusView dmtStatusView2 = this.a.r;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                } else {
                    dmtStatusView = dmtStatusView2;
                }
                dmtStatusView.showError();
            }

            @Override // X.C0XH9
            public final void onLoadMoreResult(List<Aweme> list, boolean z) {
                if (z) {
                    this.a.CV().a.setValue(list);
                    this.a.CV().e.setValue(0);
                } else {
                    this.a.CV().e.setValue(-1);
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                C1310790k6c c1310790k6c = this.a.f13006t;
                C1310790k6c c1310790k6c2 = null;
                if (c1310790k6c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c = null;
                }
                c1310790k6c.LLLLZI(list);
                if (z) {
                    C1310790k6c c1310790k6c3 = this.a.f13006t;
                    if (c1310790k6c3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        c1310790k6c2 = c1310790k6c3;
                    }
                    c1310790k6c2.resetLoadMoreState();
                    return;
                }
                C1310790k6c c1310790k6c4 = this.a.f13006t;
                if (c1310790k6c4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c1310790k6c2 = c1310790k6c4;
                }
                c1310790k6c2.LLLLLLLLLL();
            }

            @Override // X.C0XH9
            public final void onRefreshResult(List<Aweme> datas, boolean z) {
                Intrinsics.checkNotNullParameter(datas, "datas");
                this.a.CV().d.setValue(0);
                this.a.CV().a.setValue(datas);
                if (z) {
                    this.a.CV().e.setValue(0);
                } else {
                    this.a.CV().e.setValue(-1);
                }
                View view = this.a.getView();
                if (view != null) {
                    final TeenSearchResultFeedFragment teenSearchResultFeedFragment = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0k6u
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str = teenSearchResultFeedFragment.EV().f13015m;
                            if (str == null) {
                                str = "";
                            }
                            C1311260k7N.LIZJ(str);
                            teenSearchResultFeedFragment.EV().f13015m = null;
                        }
                    });
                }
                if (!this.a.isViewValid()) {
                    return;
                }
                DmtStatusView dmtStatusView = this.a.r;
                C1310790k6c c1310790k6c = null;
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
                C1310790k6c c1310790k6c2 = this.a.f13006t;
                if (c1310790k6c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c2 = null;
                }
                c1310790k6c2.setShowFooter(true);
                C1310790k6c c1310790k6c3 = this.a.f13006t;
                if (c1310790k6c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1310790k6c3 = null;
                }
                c1310790k6c3.setData(datas);
                if (this.a.isActive()) {
                    RecyclerView recyclerView = this.a.s;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                        recyclerView = null;
                    }
                    recyclerView.scrollToPosition(0);
                }
                if (z) {
                    C1310790k6c c1310790k6c4 = this.a.f13006t;
                    if (c1310790k6c4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    } else {
                        c1310790k6c = c1310790k6c4;
                    }
                    c1310790k6c.resetLoadMoreState();
                    return;
                }
                C1310790k6c c1310790k6c5 = this.a.f13006t;
                if (c1310790k6c5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c1310790k6c = c1310790k6c5;
                }
                c1310790k6c.LLLLLLLLLL();
            }
        });
        C1321790kOM c1321790kOM = this.q;
        if (c1321790kOM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321790kOM = null;
        }
        c1321790kOM.bindModel(new TeenSearchAwemeModel());
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void initViewModel() {
        EV().g.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 220));
        CV().i.observeForever(this.o);
        CV().l.observe(getViewLifecycleOwner(), new AObjectS146S0100000_6(this, 130));
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1321790kOM c1321790kOM = this.q;
        if (c1321790kOM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321790kOM = null;
        }
        TeenSearchRequestParam teenSearchRequestParam = this.g;
        HashMap<String, String> mobMap = zV();
        c1321790kOM.getClass();
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        if (teenSearchRequestParam != null) {
            c1321790kOM.sendRequest(4, teenSearchRequestParam, mobMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void refreshData() {
        this.l = true;
        C1321790kOM c1321790kOM = this.q;
        if (c1321790kOM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c1321790kOM = null;
        }
        TeenSearchRequestParam teenSearchRequestParam = this.g;
        HashMap<String, String> mobMap = zV();
        c1321790kOM.getClass();
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        if (teenSearchRequestParam != null) {
            c1321790kOM.sendRequest(1, teenSearchRequestParam, mobMap);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        C1310790k6c c1310790k6c = this.f13006t;
        if (c1310790k6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1310790k6c = null;
        }
        c1310790k6c.LLLLLLLLLL();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeDiggEvent(DiggChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1310790k6c c1310790k6c = this.f13006t;
        if (c1310790k6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1310790k6c = null;
        }
        Collection collection = c1310790k6c.mItems;
        if (collection != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
            int i = 0;
            for (Object obj : collection) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                if (aweme != null && Intrinsics.areEqual(aweme.getAid(), event.getAweme().getAid())) {
                    if (!Intrinsics.areEqual(event.getAweme(), aweme)) {
                        ModelExtKt.LJIILIIL(aweme, event.getType());
                    }
                    C1310790k6c c1310790k6c2 = this.f13006t;
                    if (c1310790k6c2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        c1310790k6c2 = null;
                    }
                    c1310790k6c2.notifyItemChanged(i);
                }
                arrayList.add(Unit.INSTANCE);
                i = i2;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1310790k6c c1310790k6c = this.f13006t;
        if (c1310790k6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1310790k6c = null;
        }
        List<T> list = c1310790k6c.mItems;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (T t2 : list) {
                if (t2 != null && Intrinsics.areEqual(t2.getAuthorUid(), event.getUid())) {
                    User author = t2.getAuthor();
                    boolean block = event.getBlock();
                    boolean subscribe = event.getSubscribe();
                    if (author != null) {
                        author.setMinorBlockStatus(block ? 1 : 0);
                        author.setMinorSubscribeStatus(subscribe ? 1 : 0);
                    }
                }
                arrayList.add(Unit.INSTANCE);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0k6c, X.0kiK] */
    @Override // com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultAbsFragment
    public final void BV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = getContext();
        if (context == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z5d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.r = dmtStatusView;
        RecyclerView recyclerView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS41S0100000_3(this, 429));
        builderCreateDefaultBuilder.setEmptyViewStatus(((DmtDefaultStatus.Builder) this.p.getValue()).build());
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        final TeenSearchViewModel teenSearchViewModelEV = EV();
        ?? r1 = new AbstractC1328450kZ6(this, this, teenSearchViewModelEV) { // from class: X.0k6c
            public final InterfaceC1477705jg B;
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

            @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                Aweme aweme;
                HashMap<String, String> mapHj;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewAttachedToWindow(holder);
                int adapterPosition = holder.getAdapterPosition();
                HashMap<String, String> mapTC = null;
                if (this.mItems != null && adapterPosition >= 0 && adapterPosition < getBasicItemCount() && (aweme = (Aweme) this.mItems.get(adapterPosition)) != null) {
                    int adapterPosition2 = holder.getAdapterPosition();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("search_id", aweme.getRequestId());
                    eventMapBuilderNewBuilder.appendParam("search_result_id", aweme.getAid());
                    eventMapBuilderNewBuilder.appendParam("rank", adapterPosition2);
                    eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
                    eventMapBuilderNewBuilder.appendParam("token_type", UGCMonitor.TYPE_VIDEO);
                    eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
                    C08SP c08sp = this.C;
                    if (c08sp != null) {
                        mapHj = c08sp.Hj();
                    } else {
                        mapHj = null;
                    }
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mapHj);
                    C08SP c08sp2 = this.C;
                    if (c08sp2 != null) {
                        mapTC = c08sp2.TC();
                    }
                    eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) mapTC);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchCellFeedAdapter", "com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchCellFeedAdapter", "mobResultShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
                    C1298460jmj c1298460jmj = C1298460jmj.LIZ;
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam("search_id", aweme.getRequestId());
                    eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
                    eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "search_result");
                    eventMapBuilderNewBuilder2.appendParam("can_auto_play", "0");
                    eventMapBuilderNewBuilder2.appendParam("show_type", "video_card");
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    c1298460jmj.onEvent("teen_video_card_show", mapBuilder);
                }
            }

            @Override // X.AbstractC1331840keZ
            public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36e8, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1310800k6d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B);
            }

            /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object] */
            @Override // X.AbstractC1331840keZ
            public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                ?? r4;
                C1310800k6d c1310800k6d;
                String nickname;
                int i2;
                long diggCount;
                int i3;
                C2226908hE c2226908hELIZIZ = null;
                if (this.mItems != null && i >= 0 && i < getBasicItemCount() && (r4 = (Aweme) this.mItems.get(i)) != 0 && (viewHolder instanceof C1310800k6d) && (c1310800k6d = (C1310800k6d) viewHolder) != null) {
                    c1310800k6d.a = r4;
                    c1310800k6d.bind(r4, i);
                    c1310800k6d.K0();
                    c1310800k6d.k.setText(r4.getDesc());
                    TextView textView = c1310800k6d.j;
                    User author = r4.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    textView.setText(nickname);
                    if (TiktokSkinHelper.isNightMode()) {
                        i2 = R.drawable.__res_0x7f085d4f;
                    } else {
                        i2 = R.drawable.__res_0x7f085d50;
                    }
                    User author2 = r4.getAuthor();
                    if (author2 != null) {
                        c2226908hELIZIZ = ModelExtKt.LIZIZ(1, author2);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELIZIZ);
                    lightenImageRequestBuilderLoad.into(c1310800k6d.i);
                    lightenImageRequestBuilderLoad.placeholder(i2);
                    lightenImageRequestBuilderLoad.LJIJI = i2;
                    lightenImageRequestBuilderLoad.LJJIZ = true;
                    lightenImageRequestBuilderLoad.display();
                    AwemeStatistics statistics = r4.getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    c1310800k6d.l.setText(C874400YBv.LIZ(diggCount));
                    ImageView imageView = c1310800k6d.f3149m;
                    if (r4.teenHotSpot != null) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    imageView.setVisibility(i3);
                }
            }

            {
                Intrinsics.checkNotNullParameter(teenSearchViewModelEV, "teenSearchViewModel");
                this.B = this;
                this.C = this;
            }
        };
        r1.o = this;
        this.f13006t = r1;
        RecyclerView recyclerView2 = this.s;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new WrapGridLayoutManager(context, 2, 0));
        recyclerView2.addItemDecoration(new C2249908kw((int) UIUtils.dip2Px(recyclerView2.getContext(), 1.0f), (int) UIUtils.dip2Px(recyclerView2.getContext(), 3.0f), true));
        recyclerView2.setItemAnimator(null);
        C1310790k6c c1310790k6c = this.f13006t;
        if (c1310790k6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1310790k6c = null;
        }
        recyclerView2.setAdapter(c1310790k6c);
        RecyclerView recyclerView3 = this.s;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            recyclerView = recyclerView3;
        }
        C1315180kDh.LIZIZ(recyclerView, this, 2, true);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "buildBaseRecyclerView(...)");
        this.s = recyclerView;
    }

    @Override // X.InterfaceC1477705jg
    public final void onClick(View view, Aweme aweme, String str) {
        FragmentActivity activity = getActivity();
        if (activity != null && aweme != null && str != null) {
            if (!NetworkUtils.isNetworkAvailable(activity)) {
                DmtToast.makeNeutralToast(activity, getString(R.string.__res_0x7f11891f)).show();
                return;
            }
            C1305870jyg.LIZ = CV();
            String requestId = aweme.getRequestId();
            HashMap map = new HashMap();
            map.put("search_id", requestId);
            String aid = aweme.getAid();
            String str2 = "";
            if (aid == null) {
                aid = "";
            }
            map.put("search_result_id", aid);
            if (this.k.containsKey("search_keyword")) {
                String str3 = this.k.get("search_keyword");
                if (str3 == null) {
                    str3 = "";
                }
                map.put("search_keyword", str3);
            }
            if (this.k.containsKey("search_method")) {
                String str4 = this.k.get("search_method");
                if (str4 != null) {
                    str2 = str4;
                }
                map.put("search_method", str2);
            }
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("video_sub_tag", "vertical_search"));
            Bundle bundle = new Bundle();
            bundle.putString("aid", aweme.getAid());
            bundle.putBoolean("use_out_model", true);
            bundle.putSerializable("extra_mob", new MobParams("search_result", map, mapHashMapOf));
            bundle.putSerializable("enter_from", "search_result");
            C1311270k7O c1311270k7OLJFF = C1311260k7N.LJFF();
            c1311270k7OLJFF.LIZIZ = "Feed";
            c1311270k7OLJFF.LIZJ = "Search";
            c1311270k7OLJFF.LJIIJJI = 0;
            bundle.putString("enter_quality_session_id", c1311270k7OLJFF.LIZ);
            if (view == null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//teen_mode_only/detail");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
            } else {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(getActivity(), "//teen_mode_only/detail");
                smartRouteBuildRoute2.withParam(bundle);
                smartRouteBuildRoute2.withBundleAnimation(c1eaqLIZ.toBundle());
                smartRouteBuildRoute2.open();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("search_id", aweme.getRequestId());
            eventMapBuilderNewBuilder.appendParam("search_result_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("rank", str);
            eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
            eventMapBuilderNewBuilder.appendParam("token_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("button_type", "click_info");
            eventMapBuilderNewBuilder.appendParam("is_teen_mode", ProfileManager.VERSION);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.k);
            eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultFeedFragment", "com.ss.android.ugc.aweme.teen.search.fragment.TeenSearchResultFeedFragment", "mobResultClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("search_id", aweme.getRequestId());
            eventMapBuilderNewBuilder2.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder2.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder2.appendParam("enter_from", "search_result");
            eventMapBuilderNewBuilder2.appendParam("can_auto_play", "0");
            eventMapBuilderNewBuilder2.appendParam("show_type", "video_card");
            eventMapBuilderNewBuilder2.appendParam("click_type", UGCMonitor.TYPE_VIDEO);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("teen_video_card_click", mapBuilder);
        }
    }
}
