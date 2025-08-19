package com.ss.android.ugc.aweme.favorites.ui;

import X.C0BMU;
import X.C10HT;
import X.C1696630u8w;
import X.C16KU;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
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
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel;
import com.ss.android.ugc.aweme.playlet.service.PlayletAppWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty1;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MediaPlayletListFragment extends C10HT implements IProfileSubTabVisibleListener, JediView, ViewModelFactoryOwner<C0BMU> {
    public final lifecycleAwareLazy A;
    public C16KU B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final C0BMU z = new C0BMU();

    @Override // X.C10HT
    public final void HV() {
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        return null;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/MediaPlayletListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediaPlayletListFragment";
    }

    @Override // X.C10HT
    public final void initAdapter() {
    }

    @Override // X.C10HT
    public final void initPresenter() {
    }

    @Override // com.bytedance.jedi.arch.ViewModelFactoryOwner
    public final ViewModelProvider.Factory getViewModelFactory() {
        return this.z;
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

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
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

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
        super.onDestroy();
    }

    public final MediaPlayletListViewModel SV() {
        return (MediaPlayletListViewModel) this.A.getValue();
    }

    public final boolean Y7() {
        if (this.C && !this.D) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // X.C10HT
    public final void loadMore() {
        SV().h.loadMore();
    }

    @Override // X.C10HT
    public final void refreshData() {
        SV().h.refresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ;
        super.onPause();
        this.D = true;
        boolean zY7 = Y7();
        if (this.r && (iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ()) != null) {
            iPlayletAppWidgetGuideServiceLJ.LIZJ(zY7);
        }
    }

    public MediaPlayletListFragment() {
        ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 80);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MediaPlayletListViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 197);
        this.A = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS128S0400000_7(this, aLambdaS873S0100000_42, orCreateKotlinClass, aLambdaS982S0100000_46, 37));
        this.E = true;
    }

    public final void TV() {
        IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ;
        if (this.r && Y7() && (iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ()) != null) {
            PlayletAppWidgetGuideSource playletAppWidgetGuideSource = PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("personal_homepage_playlet_collection_tab_");
            sb.append(playletAppWidgetGuideSource.getValue());
            iPlayletAppWidgetGuideServiceLJ.LIZIZ(playletAppWidgetGuideSource, StringBuilderCache.release(sb), null);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ;
        super.onResume();
        SV().Zk1();
        this.D = false;
        boolean zY7 = Y7();
        if (this.r && (iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ()) != null) {
            iPlayletAppWidgetGuideServiceLJ.LIZJ(zY7);
        }
        if (!this.E && this.w && Y7()) {
            refreshData();
        }
        TV();
        this.E = false;
    }

    @Override // X.C10HT
    public final boolean tryRefreshList() {
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            this.s = true;
            this.f3891m.showError(true);
            return false;
        }
        this.s = false;
        if (TextUtils.isEmpty(this.o)) {
            this.o = AccountProxyService.userService().getCurUserId();
        }
        this.f3891m.showLoading();
        SV().updateState();
        SV().h.refresh();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        RV(z);
    }

    @Subscribe
    public final void updateCollectStatus(C1696630u8w playletAddCollectEvent) {
        Intrinsics.checkNotNullParameter(playletAddCollectEvent, "playletAddCollectEvent");
        if (playletAddCollectEvent.LIZ != null) {
            tryRefreshList();
        }
    }

    public final void RV(boolean z) {
        boolean z2;
        IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ;
        try {
            if (!z) {
                if (this.w) {
                    SV().updateState();
                    refreshData();
                    Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc9), "getString(...)");
                }
                z2 = true;
            } else {
                SV().f.clear();
                z2 = false;
            }
            this.C = z2;
            boolean zY7 = Y7();
            if (this.r && (iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ()) != null) {
                iPlayletAppWidgetGuideServiceLJ.LIZJ(zY7);
            }
            TV();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.ui.MediaPlayletListFragment", "doWhenHiddenChanged", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        String string;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("is_profile_collect_sub_tab")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str = this.p;
            if (str != null) {
                MediaPlayletListViewModel mediaPlayletListViewModelSV = SV();
                mediaPlayletListViewModelSV.getClass();
                mediaPlayletListViewModelSV.b = str;
            }
            String str2 = this.q;
            if (str2 != null) {
                MediaPlayletListViewModel mediaPlayletListViewModelSV2 = SV();
                mediaPlayletListViewModelSV2.getClass();
                mediaPlayletListViewModelSV2.c = str2;
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean("is_from_profile_video_mix_list")) {
            SV().a = 2;
            Bundle arguments3 = getArguments();
            if (arguments3 != null && (string2 = arguments3.getString("user_id")) != null) {
                MediaPlayletListViewModel mediaPlayletListViewModelSV3 = SV();
                mediaPlayletListViewModelSV3.getClass();
                mediaPlayletListViewModelSV3.b = string2;
            }
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("sec_user_id")) != null) {
                MediaPlayletListViewModel mediaPlayletListViewModelSV4 = SV();
                mediaPlayletListViewModelSV4.getClass();
                mediaPlayletListViewModelSV4.c = string;
            }
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                SV().d = arguments5.getBoolean("is_verify_series_user");
            }
        }
        EventBusWrapper.register(this);
        this.C = true;
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        if (changeType != IProfileSubTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE) {
            RV(!z);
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

    /* JADX WARN: Removed duplicated region for block: B:28:0x00d7  */
    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r16, android.os.Bundle r17) {
        /*
            r15 = this;
            java.lang.String r0 = "view"
            r2 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r0 = r17
            r5 = r15
            super.onViewCreated(r2, r0)
            X.16KU r0 = new X.16KU
            r0.<init>(r5)
            r5.B = r0
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto Ld7
            java.lang.String r0 = "is_from_profile_video_mix_list"
            boolean r1 = r1.getBoolean(r0)
            r0 = 1
            if (r1 != r0) goto Ld7
        L23:
            r4 = 0
            java.lang.String r3 = "mMixAdapter"
            if (r0 == 0) goto L33
            X.16KU r1 = r5.B
            if (r1 != 0) goto L30
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r4
        L30:
            r0 = 2
            r1.z = r0
        L33:
            boolean r0 = r5.r
            if (r0 == 0) goto L58
            r0 = 2131401757(0x7f0a9c1d, float:1.8424405E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            android.os.Bundle r1 = r5.getArguments()
            if (r1 == 0) goto L53
            java.lang.String r0 = "enter_from"
            java.lang.String r0 = r1.getString(r0)
            if (r0 != 0) goto L55
        L53:
            java.lang.String r0 = ""
        L55:
            com.ss.android.ugc.aweme.favorites.viewholder.CollectListMixHeader.Companion.LIZ(r2, r0)
        L58:
            androidx.recyclerview.widget.RecyclerView r1 = r5.l
            X.16KU r0 = r5.B
            if (r0 != 0) goto Ld5
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L61:
            r1.setAdapter(r4)
            com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel r0 = r5.SV()
            com.bytedance.jedi.arch.ext.list.ListMiddleware<com.ss.android.ugc.aweme.favorites.viewmodel.PlayletState, com.ss.ugc.aweme.SeriesStructV2, X.1HNp> r4 = r0.h
            androidx.recyclerview.widget.RecyclerView r0 = r5.l
            androidx.recyclerview.widget.RecyclerView$Adapter r6 = r0.getAdapter()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.favorites.adapter.MediaPlayletListAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter r6 = (com.ss.android.ugc.aweme.base.arch.JediBaseSingleTypeAdapter) r6
            r7 = 0
            kotlin.jvm.internal.ALambdaS930S0100000_46 r3 = new kotlin.jvm.internal.ALambdaS930S0100000_46
            r0 = 387(0x183, float:5.42E-43)
            r3.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS982S0100000_46 r2 = new kotlin.jvm.internal.ALambdaS982S0100000_46
            r0 = 81
            r2.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS982S0100000_46 r1 = new kotlin.jvm.internal.ALambdaS982S0100000_46
            r0 = 82
            r1.<init>(r5, r0)
            X.16Kc r9 = new X.16Kc
            r9.<init>(r3, r2, r1)
            kotlin.jvm.internal.ALambdaS930S0100000_46 r2 = new kotlin.jvm.internal.ALambdaS930S0100000_46
            r0 = 389(0x185, float:5.45E-43)
            r2.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS982S0100000_46 r1 = new kotlin.jvm.internal.ALambdaS982S0100000_46
            r0 = 83
            r1.<init>(r5, r0)
            r0 = 18
            kotlin.jvm.internal.AFLambdaS457S0000000_42 r0 = kotlin.jvm.internal.AFLambdaS457S0000000_42.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS457S0000000_42 r0 = (kotlin.jvm.internal.AFLambdaS457S0000000_42) r0
            X.16N7 r10 = new X.16N7
            r10.<init>(r2, r1, r0)
            kotlin.jvm.internal.ALambdaS982S0100000_46 r11 = new kotlin.jvm.internal.ALambdaS982S0100000_46
            r0 = 84
            r11.<init>(r5, r0)
            kotlin.jvm.internal.ALambdaS982S0100000_46 r12 = new kotlin.jvm.internal.ALambdaS982S0100000_46
            r0 = 85
            r12.<init>(r5, r0)
            r13 = 0
            boolean r8 = r5.getUniqueOnlyGlobal()
            r14 = r13
            r4.subscribe(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r5.w
            if (r0 == 0) goto Ld4
            r0 = 2131848649(0x7f116dc9, float:1.933081E38)
            java.lang.String r1 = r5.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        Ld4:
            return
        Ld5:
            r4 = r0
            goto L61
        Ld7:
            r0 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.ui.MediaPlayletListFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return JediView.DefaultImpls.subscribe(this, jediViewModel, subscriptionConfig, function2);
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
