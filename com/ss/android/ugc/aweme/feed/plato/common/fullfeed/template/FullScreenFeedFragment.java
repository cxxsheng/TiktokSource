package com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template;

import X.C083V;
import X.C0UMT;
import X.C1004270c8E;
import X.C1007540cDV;
import X.C1008750cFS;
import X.C1008830cFa;
import X.C1009220cGD;
import X.C1009230cGE;
import X.C1012910cMA;
import X.C1014290cOO;
import X.C1275350jBS;
import X.C1318760kJT;
import X.C1384070m0o;
import X.C140Z;
import X.C1669240tQl;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C19353610gt;
import X.C2236081CXb;
import X.C514130JzE;
import X.C782170UfU;
import X.C822060W6n;
import X.C8403039y;
import X.C895903Vi;
import X.C963560b4Z;
import X.C985403mT;
import X.InterfaceC1017820cU5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1403770mWa;
import X.InterfaceC1657860t8P;
import X.InterfaceC20123613hn;
import X.InterfaceC21013084y;
import X.InterfaceC933910aIk;
import X.InterfaceC994470bsQ;
import X.InterfaceC994480bsR;
import Y.ACListenerS62S0100000_25;
import Y.AObjectS161S0100000_23;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.utils.ThemeHelperProxy;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.main.experiment.MainPageMobHelperImpl;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public class FullScreenFeedFragment extends C140Z<C1004270c8E> implements LazyFragmentPagerAdapter.Laziable, InterfaceC1017820cU5, InterfaceC21013084y<Aweme>, InterfaceC994480bsR, InterfaceC1079350e5K, InterfaceC994470bsQ, InterfaceC933910aIk {
    public static final List<String> K;
    public View D;
    public String E;
    public String H;
    public boolean I;
    public ViewGroup v;
    public ViewGroup w;
    public ViewGroup x;
    public InterfaceC1657860t8P y;
    public final IHomePageRouteService z = HomePageRouteServiceImpl.LJIIIIZZ();
    public final Lazy A = LazyKt__LazyJVMKt.lazy((FullScreenFeedFragment$keveRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$keveRepo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("full_feed_xtab_repo");
        }
    });
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new Function0<C1009220cGD>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$mFullScreenFragmentPanel$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C1009220cGD invoke() {
            return new C1009220cGD(this.this$0.VV());
        }
    });
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new Function0<FullFeedExtensionsFactory>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$extensions$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ FullFeedExtensionsFactory invoke() {
            String string;
            FullScreenFeedFragment fullScreenFeedFragment = this.this$0;
            Bundle arguments = fullScreenFeedFragment.getArguments();
            String str = "";
            if (arguments != null && (string = arguments.getString("FullFeedExtensionsFactoryKey", "")) != null) {
                str = string;
            }
            fullScreenFeedFragment.E = str;
            FullFeedExtensionsFactory.Companion companion = FullFeedExtensionsFactory.w0;
            String str2 = this.this$0.E;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("type");
                str2 = null;
            }
            companion.getClass();
            return FullFeedExtensionsFactory.Companion.LIZ(str2);
        }
    });
    public final C1004270c8E F = new C1004270c8E();
    public final Lazy G = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$closeSkyLightEvent$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return this.this$0.VV().LJIJ().fz();
        }
    });

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9998J = LazyKt__LazyJVMKt.lazy(new Function0<C782170UfU>() { // from class: com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment$titleViewModel$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C782170UfU invoke() {
            Activity activity = ViewUtils.getActivity(this.this$0.getContext());
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return (C782170UfU) ViewModelProviders.of((FragmentActivity) activity).get(C782170UfU.class);
        }
    });

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/plato/common/fullfeed/template/FullScreenFeedFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FullScreenFeedFragment";
    }

    @Override // X.InterfaceC994470bsQ
    public final /* synthetic */ boolean isDarkMode() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean l3() {
        throw null;
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.C140Z
    /* renamed from: WV, reason: merged with bridge method [inline-methods] */
    public C1004270c8E GV() {
        return this.F;
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return XV();
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return XV();
    }

    @Override // X.InterfaceC928370a9o
    public void onLoadMore() {
        ZV(0);
    }

    @Override // X.C140Z
    public final boolean CV() {
        DmtStatusView dmtStatusView = this.q;
        if (dmtStatusView != null && dmtStatusView.getParent() == this.l) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z, X.InterfaceC928370a9o
    public final void Cc() {
        boolean zPush = SceneContextTracker.push(this, "sendPreLoadRequest", "fragment");
        NV();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C140Z
    public final boolean NV() {
        C1004270c8E c1004270c8E = (C1004270c8E) this.r;
        if (c1004270c8E != null) {
            c1004270c8E.d = true;
        }
        ZV(1);
        return true;
    }

    public final FullFeedExtensionsFactory VV() {
        return (FullFeedExtensionsFactory) this.C.getValue();
    }

    public final C1009220cGD XV() {
        return (C1009220cGD) this.B.getValue();
    }

    public String f1() {
        return VV().LJIJ().f1();
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return VV().LJJIFFI().getChannelName();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        C1009220cGD c1009220cGDXV = XV();
        Intrinsics.checkNotNull(c1009220cGDXV);
        return c1009220cGDXV.getCurFeedViewHolder();
    }

    static {
        new Object() { // from class: X.0cFu
        };
        K = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_learn", "homepage_xlive", "xtab_homepage_allpage_single", "homepage_trending", "homepage_tablive", "homepage_ecom_merge"});
    }

    public final String UV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialog_shown");
        sb.append(VV().LJIJI().getEventType());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        MutableLiveData<Integer> mutableLiveData;
        super.onStart();
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(1);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        MutableLiveData<Integer> mutableLiveData;
        super.onStop();
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, XV());
        return sparseArrayRegisterComponents;
    }

    public final boolean YV() {
        String channelName = this.d;
        if (TextUtils.isEmpty(channelName)) {
            channelName = VV().LJIJI().getEventType();
        }
        if (TextUtils.isEmpty(channelName)) {
            channelName = getChannelName();
        }
        if (TextUtils.isEmpty(channelName)) {
            return false;
        }
        if (!TextUtils.equals(channelName, "homepage_xlive") && !TextUtils.equals(channelName, "homepage_tablive")) {
            return false;
        }
        return true;
    }

    public final void aW() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(1, 1, "", new LinkedHashMap(), -1, arguments);
        VV().LJIIL().LJJIII(c1008830cFa);
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(1, c1008830cFa);
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1007540cDV.LIZ().LIZJ(VV().LJIJI().getEventType(), false);
        XV().onDestroyView();
        T t2 = this.r;
        if (t2 != 0) {
            t2.unBindView();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        MutableLiveData<Integer> mutableLiveData;
        super.onPause();
        SkyViewProvider skyViewProviderLJIJ = VV().LJIJ();
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ.vg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        C19353610gt.LIZIZ(VV().LJIJI().getEventType());
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(4);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        MutableLiveData<Integer> mutableLiveData;
        super.onResume();
        SkyViewProvider skyViewProviderLJIJ = VV().LJIJ();
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ.gF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(3);
        }
    }

    public final void RV() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Context context;
        if (getContext() != null && getUserVisibleHint() && !TextUtils.isEmpty(this.H) && !this.I) {
            this.I = true;
            if (!((Keva) this.A.getValue()).getBoolean(UV(), false) && (context = getContext()) != null) {
                ((Keva) this.A.getValue()).storeBoolean(UV(), true);
                VV().LJIJ().Ln(context);
            }
            Context context2 = getContext();
            if (context2 != null && (viewGroup = this.w) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                VV().LJIJ().CO(context2, this.H, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        XV().mFeedComponentsRoot.LJ(z);
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        if (K.contains(this.d) && StringUtilsKt.isNonNullOrEmpty(str)) {
            deleteItem(str);
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        List<Aweme> list = insertParam.toInsertList;
        if (list != null) {
            int i = insertParam.position;
            if (!list.isEmpty()) {
                this.F.LJJJJZ(list, i);
            }
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV(c1690660tzJ);
        } else {
            C822060W6n.LIZ(getClass().getSimpleName());
            SV(c1690660tzJ);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            TV(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(getClass().getSimpleName());
            TV(c1690660tzJ);
        }
    }

    @Override // X.C140Z, X.C1B2O
    public boolean nf(boolean z) {
        if (super.nf(z)) {
            T t2 = this.r;
            Intrinsics.checkNotNull(t2);
            C1004270c8E c1004270c8E = (C1004270c8E) t2;
            ((C1008750cFS) c1004270c8E.mModel).b = z;
            c1004270c8E.a = z;
            aW();
            return true;
        }
        return false;
    }

    public final void SV(C1690660tzJ params) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        XV().handlePauseP(params);
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(8);
        }
    }

    public final void TV(C1690660tzJ params) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        XV().handleResumeP(params);
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(7);
        }
    }

    public final void ZV(int i) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(4, 2, "", new LinkedHashMap(), i, arguments);
        VV().LJIIL().LJJIII(c1008830cFa);
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(4, c1008830cFa);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        C1009230cGE c1009230cGE;
        if (c895903Vi != null && (strOptString = c895903Vi.LIZIZ.optString("eventName")) != null && TextUtils.equals((String) this.G.getValue(), strOptString) && (c1009230cGE = XV().G2) != null) {
            c1009230cGE.f.setValue(new C963560b4Z(3, 3));
            c1009230cGE.i.setValue(1);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(final boolean z) {
        super.setUserVisibleHint(z);
        XV().setUserVisibleHint(z);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cFs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!z && this.getActivity() != null) {
                    FullScreenFeedFragment fullScreenFeedFragment = this;
                    if (fullScreenFeedFragment.I) {
                        ((C782170UfU) fullScreenFeedFragment.f9998J.getValue()).a.setValue(Boolean.TRUE);
                    }
                }
            }
        });
        if (!z && isViewValid()) {
            C19353610gt.LIZIZ(VV().LJIJI().getEventType());
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        super.handlePageStop(z);
        if (YV()) {
            BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        }
        EventBusWrapper.post(new C1679660thZ(2, XV().getCurrentAweme(), XV()));
        EventBusWrapper.post(new C1384070m0o(2, XV().getCurrentAweme()));
        XV().handlePageStop(z);
        XV().LLLJ();
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(6);
        }
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Object obj;
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        super.onCreate(bundle);
        String eventType = VV().LJIJI().getEventType();
        if (!C19353610gt.LIZJ(eventType).isValid() && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ(eventType), eventType)) != null) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
        }
        if (YV()) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b887131", (String) null);
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            obj = arguments.get("FullFeedExtensionsFactoryKey");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "homepage_ecom_merge")) {
            return;
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b37869", (String) null);
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        Context applicationContext;
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        DmtStatusView dmtStatusView = new DmtStatusView(context2);
        FeedErrorOrEmptyViewProvider feedErrorOrEmptyViewProviderLJIIJ = VV().LJIIJ();
        if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        this.D = feedErrorOrEmptyViewProviderLJIIJ.LJIIJJI(applicationContext);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: X.0cFi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1008910cFi.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1008910cFi viewOnClickListenerC1008910cFi, View view) {
                int pageType = viewOnClickListenerC1008910cFi.a.VV().LJIJI().getPageType();
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJI(pageType, "start", viewOnClickListenerC1008910cFi.a.H, "click_refresh", null);
                String simpleName = null;
                if (!viewOnClickListenerC1008910cFi.a.nf(false)) {
                    FrameTabReporter.LJI(pageType, "failed", null, null, "feed_data_net_error");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1008910cFi.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.com.fu.tem.FullScreenFeedFragment$createDmtStatusView$clickListener$1", "com_ss_android_ugc_aweme_feed_plato_common_fullfeed_template_FullScreenFeedFragment$createDmtStatusView$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(onClickListener);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.placeHolderDrawable(ThemeHelperProxy.LIZ(context));
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        Intrinsics.checkNotNull(aCListenerS62S0100000_25LJFF);
        builder.button(buttonStyle, R.string.__res_0x7f11b495, aCListenerS62S0100000_25LJFF);
        Intrinsics.checkNotNull(builder);
        feedErrorOrEmptyViewProviderLJIIJ.LIZJ(builder);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        View view = this.D;
        if (view != null) {
            builderCreateDefaultBuilder.setEmptyView(view);
        } else {
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        }
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setColorMode(1);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        Context context3 = getContext();
        Intrinsics.checkNotNull(context3);
        dmtStatusView.setUseScreenHeight(context3.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        Boolean bool = Boolean.TRUE;
        dmtStatusView.setForceDarkTheme(bool);
        if (Intrinsics.areEqual(this.d, "homepage_ecom_merge")) {
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getActivity());
            if ("".length() != 0 && context != null) {
                C1014290cOO c1014290cOO = new C1014290cOO(context);
                c1014290cOO.LIZLLL();
                builder2.LJIIIZ(c1014290cOO);
            } else {
                builder2.useDefaultLoadingView();
            }
            View view2 = this.D;
            if (view2 != null) {
                builder2.setEmptyView(view2);
            } else {
                builder2.setEmptyViewStatus(dmtDefaultStatusBuild);
            }
            builder2.setErrorViewStatus(dmtDefaultStatusBuild);
            builder2.setColorMode(1);
            dmtStatusView.setBuilder(builder2);
            Context context4 = getContext();
            Intrinsics.checkNotNull(context4);
            dmtStatusView.setUseScreenHeight(context4.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
            dmtStatusView.setForceDarkTheme(bool);
        }
        return dmtStatusView;
    }

    @Override // X.C1B2O
    public void handlePageResume(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            if (YV()) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            }
            EventBusWrapper.post(new C1679660thZ(1, XV().getCurrentAweme(), XV()));
            EventBusWrapper.post(new C1384070m0o(1, XV().getCurrentAweme()));
            if (z) {
                XV().tryResumePlay();
            } else {
                DmtStatusView dmtStatusViewIV = IV(false);
                if (dmtStatusViewIV == null || dmtStatusViewIV.isReset()) {
                    T t2 = this.r;
                    Intrinsics.checkNotNull(t2);
                    if (((C1004270c8E) t2).LJJJLIIL()) {
                        nf(false);
                    }
                }
                XV().handlePageResume();
            }
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
            }
            xV();
            XV().LLLIZZ();
            C1009230cGE c1009230cGE = XV().G2;
            if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
                mutableLiveData.setValue(5);
            }
        }
    }

    public void s(final String str, final String str2) {
        this.H = str;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cFr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                ViewGroup viewGroup = this.a.XV().u2;
                if (viewGroup != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                }
                this.a.VV().LJIJ().yo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, str, str2);
                this.a.RV();
                C1009230cGE c1009230cGE = this.a.XV().G2;
                if (c1009230cGE != null && c1009230cGE.a) {
                    ((C782170UfU) this.a.f9998J.getValue()).a.setValue(Boolean.FALSE);
                }
            }
        });
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(XV().getEventType(), str) && (viewHolderByAwemeId = XV().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<C963560b4Z> mutableLiveData3;
        ViewGroup viewGroup;
        Bundle arguments;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = VV().LJIJI().getEventType();
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        xV();
        C0UMT.LIZ.getClass();
        if (C8403039y.LIZIZ() && (arguments = getArguments()) != null && arguments.getInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", -1) >= 0 && (feedSwipeRefreshLayout = this.o) != null) {
            feedSwipeRefreshLayout.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.U);
        }
        this.o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0cFp
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                MutableLiveData<Integer> mutableLiveData4;
                C1009230cGE c1009230cGE = this.a.XV().G2;
                if (c1009230cGE != null && (mutableLiveData4 = c1009230cGE.i) != null) {
                    mutableLiveData4.setValue(3);
                }
                int pageType = this.a.VV().LJIJI().getPageType();
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                FrameTabReporter.LJI(pageType, "start", this.a.H, "pull_refresh", null);
                if (!this.a.nf(false)) {
                    FrameTabReporter.LJI(pageType, "failed", null, null, "feed_data_net_error");
                }
                MainPageMobHelperImpl.LIZIZ().LIZ(this.a.XV().getCurrentAweme(), pageType);
            }
        });
        C1318760kJT.Yk1(C1669240tQl.LIZ(this, this), this);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2n);
        this.x = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r0k);
        XV().T2 = null;
        C1009220cGD c1009220cGDXV = XV();
        getChannelName();
        c1009220cGDXV.getClass();
        XV().onViewCreated(view, bundle);
        XV().LLLLLLZ(this);
        XV().setCheckLoadMoreListener(this);
        XV().setDeleteItemListener(this);
        XV().setInsertItemListener(this);
        XV().g2 = this;
        T t2 = this.r;
        Intrinsics.checkNotNull(t2);
        t2.LJJ(XV());
        T t3 = this.r;
        Intrinsics.checkNotNull(t3);
        ((C1004270c8E) t3).b = XV();
        T t4 = this.r;
        Intrinsics.checkNotNull(t4);
        t4.LJJJJL(XV());
        T t5 = this.r;
        Intrinsics.checkNotNull(t5);
        t5.bindModel(new C1008750cFS(VV()));
        C19353610gt.LIZJ(VV().LJIJI().getEventType()).LJIIZILJ();
        aW();
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZLLL() && (viewGroup = this.v) != null) {
            Intrinsics.checkNotNull(viewGroup);
            viewGroup.setBackground(null);
        } else {
            ViewGroup viewGroup2 = this.v;
            Intrinsics.checkNotNull(viewGroup2);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            viewGroup2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstBGInverse));
        }
        this.y = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(this, this, "homepage_trending");
        C1009230cGE c1009230cGE = XV().G2;
        if (c1009230cGE != null && (mutableLiveData3 = c1009230cGE.f) != null) {
            mutableLiveData3.observe(this, new AObjectS161S0100000_23(this, 64));
        }
        C1009230cGE c1009230cGE2 = XV().G2;
        if (c1009230cGE2 != null && (mutableLiveData2 = c1009230cGE2.r) != null) {
            mutableLiveData2.observe(this, new AObjectS161S0100000_23(this, 65));
        }
        C1009230cGE c1009230cGE3 = XV().G2;
        if (c1009230cGE3 != null && (mutableLiveData = c1009230cGE3.s) != null) {
            mutableLiveData.observe(this, new C514130JzE(new ALambdaS907S0100000_23(this, 378)));
        }
        RV();
        String eventType = VV().LJIJI().getEventType();
        try {
            final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(eventType);
            if (interfaceC20123613hnLIZJ.isValid()) {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cFk
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        }
                        interfaceC20123613hnLIZJ.LIZLLL();
                        if (!this.getUserVisibleHint()) {
                            interfaceC20123613hnLIZJ.LIZJ(1, "is_preload");
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.com.fu.tem.ful9", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
            C19353610gt.LIZIZ(eventType);
        }
        VV().LIZLLL(this);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String eventType;
        View viewLJII;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        String channelName = getChannelName();
        if (channelName != null && channelName.length() > 0 && !Intrinsics.areEqual(channelName, "unknown_channel")) {
            View viewLJIIJJI = C2236081CXb.LIZIZ.LJIIJJI(getContext(), channelName);
            if (viewLJIIJJI != null) {
                return viewLJIIJJI;
            }
        } else {
            C1009220cGD c1009220cGDXV = XV();
            if (c1009220cGDXV != null && (eventType = c1009220cGDXV.getEventType()) != null && eventType.length() > 0 && (viewLJII = C2236081CXb.LIZIZ.LJII(getContext(), eventType)) != null) {
                return viewLJII;
            }
        }
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d0877);
    }
}
