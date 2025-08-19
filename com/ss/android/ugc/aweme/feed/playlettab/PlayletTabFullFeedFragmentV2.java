package com.ss.android.ugc.aweme.feed.playlettab;

import X.AbstractC1023460cdB;
import X.C083V;
import X.C1004250c8C;
import X.C1007540cDV;
import X.C1008760cFT;
import X.C1008830cFa;
import X.C1009220cGD;
import X.C1009230cGE;
import X.C1009550cGk;
import X.C1012910cMA;
import X.C1014290cOO;
import X.C1384070m0o;
import X.C140Z;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C19353610gt;
import X.C2236081CXb;
import X.C798802xT;
import X.C822060W6n;
import X.C895903Vi;
import X.C963560b4Z;
import X.C985403mT;
import X.InterfaceC1009050cFw;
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
import Y.ACListenerS60S0100000_23;
import Y.ACListenerS62S0100000_25;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.exp.PlayletTabDeleteFixExp;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedErrorOrEmptyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.SkyViewProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.utils.ThemeHelperProxy;
import com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2;
import com.ss.android.ugc.aweme.feed.playlettab.pintop.PlayletTabPinTopTracker;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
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
public class PlayletTabFullFeedFragmentV2 extends C140Z<C1004250c8C> implements LazyFragmentPagerAdapter.Laziable, InterfaceC1017820cU5, InterfaceC21013084y<Aweme>, InterfaceC994480bsR, InterfaceC1079350e5K, InterfaceC994470bsQ, InterfaceC933910aIk {
    public static final List<String> M = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_learn", "homepage_xlive", "xtab_homepage_allpage_single", "homepage_trending", "homepage_tablive", "homepage_ecom_merge"});
    public View F;
    public String G;

    /* renamed from: J, reason: collision with root package name */
    public String f10004J;
    public boolean K;
    public ViewGroup v;
    public VerticalViewPager w;
    public ViewGroup x;
    public ViewGroup y;
    public InterfaceC1657860t8P z;
    public final IHomePageRouteService A = HomePageRouteServiceImpl.LJIIIIZZ();
    public final PlayletTabPinTopTracker B = new PlayletTabPinTopTracker();
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(544));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 378));
    public final Lazy E = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 377));
    public final C1004250c8C H = new C1004250c8C();
    public final Lazy I = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 376));
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 672));

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/playlettab/PlayletTabFullFeedFragmentV2";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PlayletTabFullFeedFragmentV2";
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
    public final BaseListPresenter GV() {
        return this.H;
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return WV();
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return WV();
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        YV(0);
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
        C1004250c8C c1004250c8C = (C1004250c8C) this.r;
        if (c1004250c8C != null) {
            c1004250c8C.d = true;
        }
        YV(1);
        return true;
    }

    public final FullFeedExtensionsFactory VV() {
        return (FullFeedExtensionsFactory) this.E.getValue();
    }

    public final C1009220cGD WV() {
        return (C1009220cGD) this.D.getValue();
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return VV().LJIJ().f1();
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return VV().LJJIFFI().getChannelName();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        C1009220cGD c1009220cGDWV = WV();
        Intrinsics.checkNotNull(c1009220cGDWV);
        return c1009220cGDWV.getCurFeedViewHolder();
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.bp(this.B);
        }
    }

    private final String UV() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialog_shown");
        sb.append(VV().LJIJI().getEventType());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        MutableLiveData<Integer> mutableLiveData;
        super.onStart();
        C1009230cGE c1009230cGE = WV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(1);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        MutableLiveData<Integer> mutableLiveData;
        super.onStop();
        C1009230cGE c1009230cGE = WV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(2);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, WV());
        return sparseArrayRegisterComponents;
    }

    private final boolean XV() {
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

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1007540cDV.LIZ().LIZJ(VV().LJIJI().getEventType(), false);
        WV().onDestroyView();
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
        ViewGroup viewGroup = this.x;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ.vg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        C19353610gt.LIZIZ(VV().LJIJI().getEventType());
        C1009230cGE c1009230cGE = WV().G2;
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
        ViewGroup viewGroup = this.x;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        }
        skyViewProviderLJIJ.gF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
        C1009230cGE c1009230cGE = WV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(3);
        }
    }

    public final void RV() {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        Context context;
        if (getContext() != null && getUserVisibleHint() && !TextUtils.isEmpty(this.f10004J) && !this.K) {
            this.K = true;
            if (!((Keva) this.C.getValue()).getBoolean(UV(), false) && (context = getContext()) != null) {
                ((Keva) this.C.getValue()).storeBoolean(UV(), true);
                VV().LJIJ().Ln(context);
            }
            Context context2 = getContext();
            if (context2 != null && (viewGroup = this.x) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
                VV().LJIJ().CO(context2, this.f10004J, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
    }

    public final void aW() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("offset", "0");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(1, 1, "", linkedHashMap, -1, arguments);
        VV().LJIIL().LJJIII(c1008830cFa);
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(1, c1008830cFa);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        WV().mFeedComponentsRoot.LJ(z);
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        List<Aweme> list = insertParam.toInsertList;
        if (list != null) {
            int i = insertParam.position;
            if (!list.isEmpty()) {
                this.H.LJJJJZ(list, i);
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
    public void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            TV(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(getClass().getSimpleName());
            TV(c1690660tzJ);
        }
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        if (super.nf(z)) {
            T t2 = this.r;
            Intrinsics.checkNotNull(t2);
            C1004250c8C c1004250c8C = (C1004250c8C) t2;
            ((C1008760cFT) c1004250c8C.mModel).c = z;
            c1004250c8C.a = z;
            aW();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayletTabInsertEvent(C798802xT c798802xT) {
        int currentIndex;
        if (c798802xT == null) {
            return;
        }
        C1009220cGD c1009220cGDWV = WV();
        if (c1009220cGDWV != null) {
            currentIndex = c1009220cGDWV.getCurrentIndex();
        } else {
            currentIndex = 0;
        }
        C1009220cGD c1009220cGDWV2 = WV();
        if (c1009220cGDWV2 != 0) {
            c1009220cGDWV2.insertItemList(c798802xT.LIZ, currentIndex + 1);
        }
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        if (((Boolean) PlayletTabDeleteFixExp.LIZ.getValue()).booleanValue()) {
            deleteItem(str);
            return null;
        }
        if (M.contains(this.d) && StringUtilsKt.isNonNullOrEmpty(str)) {
            deleteItem(str);
        }
        return null;
    }

    public final void SV(C1690660tzJ params) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        WV().handlePauseP(params);
        C1009230cGE c1009230cGE = WV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(8);
        }
    }

    public final void TV(C1690660tzJ params) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(params, "params");
        WV().handleResumeP(params);
        C1009230cGE c1009230cGE = WV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(7);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        String strOptString;
        C1009230cGE c1009230cGE;
        if (c895903Vi != null && (strOptString = c895903Vi.LIZIZ.optString("eventName")) != null && TextUtils.equals((String) this.I.getValue(), strOptString) && (c1009230cGE = WV().G2) != null) {
            c1009230cGE.f.setValue(new C963560b4Z(3, 3));
            c1009230cGE.i.setValue(1);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(final boolean z) {
        super.setUserVisibleHint(z);
        WV().setUserVisibleHint(z);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cFx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!z && this.getActivity() != null) {
                    PlayletTabFullFeedFragmentV2 playletTabFullFeedFragmentV2 = this;
                    if (playletTabFullFeedFragmentV2.K) {
                        ((C782170UfU) playletTabFullFeedFragmentV2.L.getValue()).a.setValue(Boolean.TRUE);
                    }
                }
            }
        });
        if (!z && isViewValid()) {
            C19353610gt.LIZIZ(VV().LJIJI().getEventType());
        }
    }

    private final void YV(int i) {
        String string;
        AbstractC1023460cdB abstractC1023460cdB;
        List items;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        T t2 = this.r;
        if (t2 == 0 || (abstractC1023460cdB = (AbstractC1023460cdB) t2.getModel()) == null || (items = abstractC1023460cdB.getItems()) == null || (string = Integer.valueOf(items.size()).toString()) == null) {
            string = "0";
        }
        linkedHashMap.put("offset", string);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(4, 2, "", linkedHashMap, i, arguments);
        VV().LJIIL().LJJIII(c1008830cFa);
        T t3 = this.r;
        if (t3 != 0) {
            t3.sendRequest(4, c1008830cFa);
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        super.handlePageStop(z);
        if (XV()) {
            BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        }
        EventBusWrapper.post(new C1679660thZ(2, WV().getCurrentAweme(), WV()));
        EventBusWrapper.post(new C1384070m0o(2, WV().getCurrentAweme()));
        WV().handlePageStop(z);
        WV().LLLJ();
        C1009230cGE c1009230cGE = WV().G2;
        if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
            mutableLiveData.setValue(6);
        }
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        super.onCreate(bundle);
        String eventType = VV().LJIJI().getEventType();
        if (!C19353610gt.LIZJ(eventType).isValid() && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ(eventType), eventType)) != null) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
        }
        if (XV()) {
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
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.ys0(this.B);
        }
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
        this.F = feedErrorOrEmptyViewProviderLJIIJ.LJIIJJI(applicationContext);
        ACListenerS60S0100000_23 aCListenerS60S0100000_23 = new ACListenerS60S0100000_23(this, 3);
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
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        View view = this.F;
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
            View view2 = this.F;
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
    public final void handlePageResume(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            if (XV()) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            }
            EventBusWrapper.post(new C1679660thZ(1, WV().getCurrentAweme(), WV()));
            EventBusWrapper.post(new C1384070m0o(1, WV().getCurrentAweme()));
            if (z) {
                WV().tryResumePlay();
            } else {
                DmtStatusView dmtStatusViewIV = IV(false);
                if (dmtStatusViewIV == null || dmtStatusViewIV.isReset()) {
                    T t2 = this.r;
                    Intrinsics.checkNotNull(t2);
                    T t3 = t2.mModel;
                    if (t3 != 0 && ((AbstractC1023460cdB) t3).isDataEmpty()) {
                        nf(false);
                    }
                }
                WV().handlePageResume();
            }
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
            }
            xV();
            WV().LLLIZZ();
            C1009230cGE c1009230cGE = WV().G2;
            if (c1009230cGE != null && (mutableLiveData = c1009230cGE.l) != null) {
                mutableLiveData.setValue(5);
            }
        }
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(WV().getEventType(), str) && (viewHolderByAwemeId = WV().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    @Override // X.InterfaceC994470bsQ
    public final void s(final String str, final String str2) {
        this.f10004J = str;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cFv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                ViewGroup viewGroup = this.a.WV().u2;
                if (viewGroup != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                }
                this.a.VV().LJIJ().yo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, str, str2);
                this.a.RV();
                C1009230cGE c1009230cGE = this.a.WV().G2;
                if (c1009230cGE != null && c1009230cGE.a) {
                    ((C782170UfU) this.a.L.getValue()).a.setValue(Boolean.FALSE);
                }
            }
        });
        C1009550cGk.LIZJ();
        C1009550cGk.LIZLLL(getActivity());
    }

    public static void ZV(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_id", str);
        eventMapBuilderNewBuilder.appendParam("series_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("series_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2", "com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2", "logItemShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:0|2|(1:4)|5|(1:7)|8|(1:16)|17|(22:19|(0)|24|(1:26)(1:74)|27|(1:33)|34|(8:36|(1:40)|41|(1:43)|44|(1:48)|49|(1:51))|52|(1:73)(1:56)|57|(1:61)|62|(1:66)|67|(1:71)|72|83|76|(1:78)|81|82)(1:75)|23|24|(0)(0)|27|(3:29|31|33)|34|(0)|52|(2:54|73)(0)|57|(2:59|61)|62|(2:64|66)|67|(2:69|71)|72|83|76|(0)|81|82) */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x027f, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0280, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.f.pla21.pla117", "obsfirdra", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C19353610gt.LIZIZ(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0272 A[Catch: Exception -> 0x027f, TRY_LEAVE, TryCatch #0 {Exception -> 0x027f, blocks: (B:76:0x0268, B:78:0x0272), top: B:83:0x0268 }] */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String eventType;
        View viewLJII;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLJJIII = PlayletTabService.LJJIJIIJI().LJJIII(getActivity());
        if (viewLJJIII != null) {
            return viewLJJIII;
        }
        String channelName = getChannelName();
        if (channelName != null && channelName.length() > 0 && !Intrinsics.areEqual(channelName, "unknown_channel")) {
            View viewLJIIJJI = C2236081CXb.LIZIZ.LJIIJJI(getContext(), channelName);
            if (viewLJIIJJI != null) {
                return viewLJIIJJI;
            }
        } else {
            C1009220cGD c1009220cGDWV = WV();
            if (c1009220cGDWV != null && (eventType = c1009220cGDWV.getEventType()) != null && eventType.length() > 0 && (viewLJII = C2236081CXb.LIZIZ.LJII(getContext(), eventType)) != null) {
                return viewLJII;
            }
        }
        return ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), R.layout.__res_0x7f0d0877);
    }
}
