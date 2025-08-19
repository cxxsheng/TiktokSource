package com.ss.android.ugc.aweme.discover.ui;

import X.AbstractC817160Vup;
import X.C0BMU;
import X.C1217300hfp;
import X.C891380YrF;
import X.C899580ZAr;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.jedi.arch.ViewModelFactoryOwner;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.ui.MusicianMusicListFragment;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchMusicViewModel;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;

/* loaded from: classes42.dex */
public final class MusicianMusicListFragment extends AmeBaseFragment implements JediView, ViewModelFactoryOwner<C0BMU> {
    public C891380YrF d;
    public MusicPlayHelper e;
    public final lifecycleAwareLazy g;
    public final Lazy h;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C0BMU f = new C0BMU();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/MusicianMusicListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicianMusicListFragment";
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.f;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        MusicPlayHelper musicPlayHelper = this.e;
        if (musicPlayHelper != null) {
            musicPlayHelper.sl1();
        }
    }

    public final SearchMusicViewModel vV() {
        return (SearchMusicViewModel) this.g.getValue();
    }

    public final void uV() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.vt7);
        if (!isViewValid()) {
            view_$_findCachedViewById = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view_$_findCachedViewById;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        uV();
        C891380YrF c891380YrF = this.d;
        if (c891380YrF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c891380YrF = null;
        }
        c891380YrF.setShowFooter(false);
        C891380YrF c891380YrF2 = this.d;
        if (c891380YrF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c891380YrF2 = null;
        }
        c891380YrF2.setData(null);
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).showEmpty();
    }

    public MusicianMusicListFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(SearchMusicViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 155);
        this.g = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS163S0400000_46(this, aLambdaS873S0100000_42, orCreateKotlinClass, AFLambdaS460S0000000_46.get$arr$(2), 2));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 126));
    }

    public final void refreshData() {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            Worker.postMain(new Runnable() { // from class: X.1Aa0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MusicianMusicListFragment musicianMusicListFragment = this.a;
                    if (musicianMusicListFragment.isViewValid()) {
                        musicianMusicListFragment.uV();
                        C891380YrF c891380YrF = musicianMusicListFragment.d;
                        if (c891380YrF == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            c891380YrF = null;
                        }
                        c891380YrF.setShowFooter(false);
                        C891380YrF c891380YrF2 = musicianMusicListFragment.d;
                        if (c891380YrF2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            c891380YrF2 = null;
                        }
                        c891380YrF2.setData(null);
                        ((DmtStatusView) musicianMusicListFragment._$_findCachedViewById(R.id.y0f)).showError();
                        DmtToast.makeNegativeToast(musicianMusicListFragment.getContext(), R.string.network_unavailable).show();
                    }
                }
            }, 100);
            return;
        }
        vV().al1(new C1217300hfp(((ISearchKeywordContract$IKeywordPresenter) this.h.getValue()).getKeyword().LIZ, 1, 108));
        SearchMusicViewModel searchMusicViewModelVV = vV();
        Intrinsics.checkNotNullParameter(searchMusicViewModelVV, "<this>");
        searchMusicViewModelVV.a.refresh();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = (ISearchKeywordContract$IKeywordPresenter) this.h.getValue();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("param_music_author")) == null) {
            string = "";
        }
        iSearchKeywordContract$IKeywordPresenter.LIZ(new C899580ZAr(string, null, null, 6));
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getInt("param_holder_postion", 0);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withState(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, function1);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtTextView titleView = ((AbstractC817160Vup) _$_findCachedViewById(R.id.vv7)).getTitleView();
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        String string = context.getString(R.string.__res_0x7f116022, ((ISearchKeywordContract$IKeywordPresenter) this.h.getValue()).getKeyword().LIZ);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        titleView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((NormalTitleBar) _$_findCachedViewById(R.id.vv7)).getStartBtn(), new ACListenerS40S0100000_2(this, 1889));
        ((AbstractC817160Vup) _$_findCachedViewById(R.id.vv7)).showDividerLine(true);
        C891380YrF adapter = null;
        SearchResultParam searchResultParam = new SearchResultParam();
        ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter = (ISearchKeywordContract$IKeywordPresenter) this.h.getValue();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rou);
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C891380YrF c891380YrF = new C891380YrF(null, searchResultParam, iSearchKeywordContract$IKeywordPresenter, null, recyclerView, lifecycle, null);
        this.d = c891380YrF;
        c891380YrF.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary);
        C891380YrF c891380YrF2 = this.d;
        if (c891380YrF2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c891380YrF2 = null;
        }
        c891380YrF2.o = new InterfaceC1512505pI() { // from class: X.1Aa3
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                SearchMusicViewModel searchMusicViewModelVV = this.a.vV();
                Intrinsics.checkNotNullParameter(searchMusicViewModelVV, "<this>");
                searchMusicViewModelVV.a.loadMore();
            }
        };
        ((SwipeRefreshLayout) _$_findCachedViewById(R.id.vt7)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1Aa4
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.a.refreshData();
            }
        });
        ((SwipeRefreshLayout) _$_findCachedViewById(R.id.vt7)).setEnabled(false);
        ((RecyclerView) _$_findCachedViewById(R.id.rou)).setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.rou);
        C891380YrF c891380YrF3 = this.d;
        if (c891380YrF3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c891380YrF3 = null;
        }
        recyclerView2.setAdapter(c891380YrF3);
        MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getContext());
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(mtEmptyViewLIZ.getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0833d8);
        builder.title(R.string.__res_0x7f11b499);
        builder.desc(R.string.__res_0x7f11b49a);
        mtEmptyViewLIZ.setStatus(builder.build());
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1888));
        builderCreateDefaultBuilder.setEmptyView(mtEmptyViewLIZ);
        ((DmtStatusView) _$_findCachedViewById(R.id.y0f)).setBuilder(builderCreateDefaultBuilder);
        SearchMusicViewModel searchMusicViewModelVV = vV();
        C891380YrF c891380YrF4 = this.d;
        if (c891380YrF4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            adapter = c891380YrF4;
        }
        final ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 184);
        final ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 59);
        final ALambdaS982S0100000_46 aLambdaS982S0100000_462 = new ALambdaS982S0100000_46(this, 60);
        ListListener<SearchMusic, IdentitySubscriber> listListener = new ListListener<SearchMusic, IdentitySubscriber>(aLambdaS930S0100000_46, aLambdaS982S0100000_46, aLambdaS982S0100000_462) { // from class: X.1Aa1
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends SearchMusic>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends SearchMusic>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS930S0100000_46;
                this.LIZIZ = aLambdaS982S0100000_46;
                this.LIZJ = aLambdaS982S0100000_462;
            }
        };
        final ALambdaS930S0100000_46 aLambdaS930S0100000_462 = new ALambdaS930S0100000_46(this, 186);
        final ALambdaS982S0100000_46 aLambdaS982S0100000_463 = new ALambdaS982S0100000_46(this, 61);
        final ALambdaS982S0100000_46 aLambdaS982S0100000_464 = new ALambdaS982S0100000_46(this, 62);
        ListListener<SearchMusic, IdentitySubscriber> listListener2 = new ListListener<SearchMusic, IdentitySubscriber>(aLambdaS930S0100000_462, aLambdaS982S0100000_463, aLambdaS982S0100000_464) { // from class: X.1Aa2
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends SearchMusic>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends SearchMusic>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS930S0100000_462;
                this.LIZIZ = aLambdaS982S0100000_463;
                this.LIZJ = aLambdaS982S0100000_464;
            }
        };
        Intrinsics.checkNotNullParameter(searchMusicViewModelVV, "<this>");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        searchMusicViewModelVV.a.subscribe(this, adapter, false, JediView.DefaultImpls.getUniqueOnlyGlobal(this), listListener, listListener2, null, null, null, null);
        refreshData();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.e = (MusicPlayHelper) ViewModelProviders.of(activity).get(MusicPlayHelper.class);
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ffb, viewGroup, false);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return JediView.DefaultImpls.asyncSubscribe(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withState(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) JediView.DefaultImpls.withSubstate(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return JediView.DefaultImpls.selectSubscribe(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
