package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C083V;
import X.C0UMT;
import X.C1004270c8E;
import X.C1007540cDV;
import X.C1008750cFS;
import X.C1008830cFa;
import X.C1008840cFb;
import X.C1008970cFo;
import X.C1009330cGO;
import X.C1012910cMA;
import X.C1014290cOO;
import X.C1275350jBS;
import X.C1318760kJT;
import X.C1384070m0o;
import X.C140Z;
import X.C1501805nZ;
import X.C1669240tQl;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C19353610gt;
import X.C2236081CXb;
import X.C822060W6n;
import X.C8403039y;
import X.C895903Vi;
import X.C985403mT;
import X.InterfaceC1017820cU5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1403770mWa;
import X.InterfaceC20123613hn;
import X.InterfaceC202373140i;
import X.InterfaceC21013084y;
import X.InterfaceC933910aIk;
import X.InterfaceC994470bsQ;
import X.InterfaceC994480bsR;
import Y.ACListenerS60S0100000_23;
import Y.ACListenerS62S0100000_25;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.utils.ThemeHelperProxy;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.hotspot.xtab.common.SkyLightFullFeedFragment;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.ISkyLightController;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.SkyLightStateController;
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
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public class SkyLightFullFeedFragment extends C140Z<C1004270c8E> implements LazyFragmentPagerAdapter.Laziable, InterfaceC1017820cU5, InterfaceC21013084y<Aweme>, InterfaceC994480bsR, InterfaceC1079350e5K, InterfaceC994470bsQ, InterfaceC933910aIk {
    public static final List<String> G = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_learn", "homepage_xlive", "xtab_homepage_allpage_single", "homepage_trending", "homepage_tablive", "homepage_ecom_merge"});
    public View B;
    public String C;
    public boolean F;
    public ViewGroup v;
    public ViewGroup w;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(646));
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 414));
    public final Lazy z = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 413));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 746));
    public final C1008840cFb D = new C1008840cFb();
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 412));

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/xtab/common/SkyLightFullFeedFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SkyLightFullFeedFragment";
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

    @Override // X.InterfaceC994470bsQ
    public final /* synthetic */ void s(String str, String str2) {
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        return this.D;
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return TV();
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return TV();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        VV(0);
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
        VV(1);
        return true;
    }

    public C1008750cFS RV() {
        return new C1008750cFS(SV());
    }

    public final FullFeedExtensionsFactory SV() {
        return (FullFeedExtensionsFactory) this.z.getValue();
    }

    public final C1009330cGO TV() {
        return (C1009330cGO) this.y.getValue();
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return SV().LJIJ().f1();
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return SV().LJJIFFI().getChannelName();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return TV().getCurFeedViewHolder();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        super.onResume();
        SkyViewProvider skyViewProviderLJIJ = SV().LJIJ();
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ.gF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, TV());
        return sparseArrayRegisterComponents;
    }

    public final boolean UV() {
        String channelName = this.d;
        if (TextUtils.isEmpty(channelName)) {
            channelName = SV().LJIJI().getEventType();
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

    public final void WV() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(1, 1, "", new LinkedHashMap(), -1, arguments);
        SV().LJIIL().LJJIII(c1008830cFa);
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(1, c1008830cFa);
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1007540cDV.LIZ().LIZJ(SV().LJIJI().getEventType(), false);
        TV().onDestroyView();
        T t2 = this.r;
        if (t2 != 0) {
            t2.unBindView();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        super.onPause();
        SkyViewProvider skyViewProviderLJIJ = SV().LJIJ();
        ViewGroup viewGroup = this.w;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ.vg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        C19353610gt.LIZIZ(SV().LJIJI().getEventType());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        TV().mFeedComponentsRoot.LJ(z);
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        if (G.contains(this.d) && StringUtilsKt.isNonNullOrEmpty(str)) {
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
                this.D.LJJJJZ(list, i);
            }
        }
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        if (super.nf(z)) {
            T t2 = this.r;
            Intrinsics.checkNotNull(t2);
            C1004270c8E c1004270c8E = (C1004270c8E) t2;
            ((C1008750cFS) c1004270c8E.mModel).b = z;
            c1004270c8E.a = z;
            WV();
            return true;
        }
        return false;
    }

    @Subscribe
    public final void onTriggerRefreshEvent(C1008970cFo event) {
        List<Aweme> items;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC202373140i adapter = TV().getAdapter();
        if (adapter != null && (items = adapter.getItems()) != null && items.size() > 0) {
            WV();
        }
    }

    public final void VV(int i) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(4, 2, "", new LinkedHashMap(), i, arguments);
        SV().LJIIL().LJJIII(c1008830cFa);
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(4, c1008830cFa);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ params) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(params, "params");
            TV().handlePauseP(params);
        } else {
            C822060W6n.LIZ(getClass().getSimpleName());
            Intrinsics.checkNotNullParameter(params, "params");
            TV().handlePauseP(params);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ params) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(params, "params");
            TV().handleResumeP(params);
        } else {
            C822060W6n.LIZIZ(getClass().getSimpleName());
            Intrinsics.checkNotNullParameter(params, "params");
            TV().handleResumeP(params);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        ISkyLightController iSkyLightControllerLJ;
        if (c895903Vi != null && (strOptString = c895903Vi.LIZIZ.optString("eventName")) != null && TextUtils.equals((String) this.E.getValue(), strOptString) && (iSkyLightControllerLJ = SkyLightStateController.LJ()) != null) {
            iSkyLightControllerLJ.LIZJ(false);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(final boolean z) {
        super.setUserVisibleHint(z);
        TV().setUserVisibleHint(z);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0aJJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C782170UfU c782170UfU;
                MutableLiveData<Boolean> mutableLiveData;
                if (!z && this.getActivity() != null) {
                    SkyLightFullFeedFragment skyLightFullFeedFragment = this;
                    if (skyLightFullFeedFragment.F && (c782170UfU = (C782170UfU) skyLightFullFeedFragment.A.getValue()) != null && (mutableLiveData = c782170UfU.a) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            }
        });
        if (!z && isViewValid()) {
            C19353610gt.LIZIZ(SV().LJIJI().getEventType());
        }
    }

    @Override // X.C1B2O
    public void handlePageStop(boolean z) {
        super.handlePageStop(z);
        if (UV()) {
            BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        }
        EventBusWrapper.post(new C1679660thZ(2, TV().getCurrentAweme(), TV()));
        EventBusWrapper.post(new C1384070m0o(2, TV().getCurrentAweme()));
        TV().handlePageStop(z);
        TV().LLLJ();
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        super.onCreate(bundle);
        String eventType = SV().LJIJI().getEventType();
        if (!C19353610gt.LIZJ(eventType).isValid() && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ(eventType), eventType)) != null) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
        }
        if (UV()) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b887131", (String) null);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                obj = arguments.get("FullFeedExtensionsFactoryKey");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "homepage_ecom_merge")) {
                BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b37869", (String) null);
            }
        }
        EventBusWrapper.register(this);
        C1008840cFb c1008840cFb = this.D;
        FullFeedExtensionsFactory extension = SV();
        c1008840cFb.getClass();
        Intrinsics.checkNotNullParameter(extension, "extension");
        c1008840cFb.h = extension;
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        if (context == null) {
            return null;
        }
        DmtStatusView dmtStatusView = new DmtStatusView(context);
        FeedErrorOrEmptyViewProvider feedErrorOrEmptyViewProviderLJIIJ = SV().LJIIJ();
        this.B = feedErrorOrEmptyViewProviderLJIIJ.LJIIJJI(context);
        ACListenerS60S0100000_23 aCListenerS60S0100000_23 = new ACListenerS60S0100000_23(this, 5);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS60S0100000_23);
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
        View view = this.B;
        if (view != null) {
            builderCreateDefaultBuilder.setEmptyView(view);
        } else if (SeekBarBufferBlockTypeExperiment.LIZ()) {
            builderCreateDefaultBuilder.setEmptyView(C1501805nZ.LIZ(context, aCListenerS62S0100000_25LJFF));
        } else {
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        }
        builderCreateDefaultBuilder.setColorMode(1);
        if (SeekBarBufferBlockTypeExperiment.LIZ()) {
            builderCreateDefaultBuilder.setErrorView(C1501805nZ.LIZ(context, aCListenerS62S0100000_25LJFF));
        } else {
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        }
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        Boolean bool = Boolean.TRUE;
        dmtStatusView.setForceDarkTheme(bool);
        if (Intrinsics.areEqual(this.d, "homepage_ecom_merge")) {
            DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getActivity());
            if ("".length() == 0) {
                builder2.useDefaultLoadingView();
            } else {
                C1014290cOO c1014290cOO = new C1014290cOO(context);
                c1014290cOO.LIZLLL();
                builder2.LJIIIZ(c1014290cOO);
            }
            View view2 = this.B;
            if (view2 != null) {
                builder2.setEmptyView(view2);
            } else {
                builder2.setEmptyViewStatus(dmtDefaultStatusBuild);
            }
            builder2.setErrorViewStatus(dmtDefaultStatusBuild);
            builder2.setColorMode(1);
            dmtStatusView.setBuilder(builder2);
            dmtStatusView.setUseScreenHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
            dmtStatusView.setForceDarkTheme(bool);
        }
        return dmtStatusView;
    }

    @Override // X.C1B2O
    public void handlePageResume(boolean z) {
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            if (UV()) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            }
            EventBusWrapper.post(new C1679660thZ(1, TV().getCurrentAweme(), TV()));
            EventBusWrapper.post(new C1384070m0o(1, TV().getCurrentAweme()));
            if (z) {
                TV().tryResumePlay();
            } else {
                DmtStatusView dmtStatusViewIV = IV(false);
                if (dmtStatusViewIV == null || dmtStatusViewIV.isReset()) {
                    T t2 = this.r;
                    Intrinsics.checkNotNull(t2);
                    if (((C1004270c8E) t2).LJJJLIIL()) {
                        nf(false);
                    }
                }
                TV().handlePageResume();
            }
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
            }
            xV();
            TV().LLLIZZ();
        }
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(TV().getEventType(), str) && (viewHolderByAwemeId = TV().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Bundle arguments;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = SV().LJIJI().getEventType();
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij2);
        xV();
        C0UMT.LIZ.getClass();
        if (C8403039y.LIZIZ() && (arguments = getArguments()) != null && arguments.getInt("com.ss.android.ugc.aweme.intent.extra.FEED_TYPE", -1) >= 0 && (feedSwipeRefreshLayout = this.o) != null) {
            feedSwipeRefreshLayout.setDistanceToTriggerSync(DoubleBallSwipeRefreshLayout.U);
        }
        this.o.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0cFm
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                int pageType = this.a.SV().LJIJI().getPageType();
                Map<String, Boolean> map = FrameTabReporter.LIZ;
                this.a.getClass();
                FrameTabReporter.LJI(pageType, "start", null, "pull_refresh", null);
                if (!this.a.nf(false)) {
                    FrameTabReporter.LJI(pageType, "failed", null, null, "feed_data_net_error");
                }
                MainPageMobHelperImpl.LIZIZ().LIZ(this.a.TV().getCurrentAweme(), pageType);
            }
        });
        C1318760kJT.Yk1(C1669240tQl.LIZ(this, this), this);
        this.w = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2n);
        TV().onViewCreated(view, bundle);
        TV().LLLLLLZ(this);
        TV().setCheckLoadMoreListener(this);
        TV().setDeleteItemListener(this);
        TV().setInsertItemListener(this);
        T t2 = this.r;
        Intrinsics.checkNotNull(t2);
        t2.LJJ(TV());
        T t3 = this.r;
        Intrinsics.checkNotNull(t3);
        ((C1004270c8E) t3).b = TV();
        T t4 = this.r;
        Intrinsics.checkNotNull(t4);
        t4.LJJJJL(TV());
        T t5 = this.r;
        Intrinsics.checkNotNull(t5);
        t5.bindModel(RV());
        C19353610gt.LIZJ(SV().LJIJI().getEventType()).LJIIZILJ();
        WV();
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZLLL() && (viewGroup2 = this.v) != null) {
            viewGroup2.setBackground(null);
        } else {
            Context context = getContext();
            if (context != null && (viewGroup = this.v) != null) {
                viewGroup.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstBGInverse));
            }
        }
        if (getContext() != null && getUserVisibleHint() && !TextUtils.isEmpty(null) && !this.F) {
            this.F = true;
        }
        String eventType = SV().LJIJI().getEventType();
        try {
            final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ(eventType);
            if (interfaceC20123613hnLIZJ.isValid()) {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cFj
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.xt.com.SkyLightFullFeedFragment", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
            C19353610gt.LIZIZ(eventType);
        }
        SV().LIZLLL(this);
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
            C1009330cGO c1009330cGOTV = TV();
            if (c1009330cGOTV != null && (eventType = c1009330cGOTV.getEventType()) != null && eventType.length() > 0 && (viewLJII = C2236081CXb.LIZIZ.LJII(getContext(), eventType)) != null) {
                return viewLJII;
            }
        }
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d0877);
    }
}
