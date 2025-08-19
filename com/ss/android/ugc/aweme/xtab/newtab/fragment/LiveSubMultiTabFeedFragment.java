package com.ss.android.ugc.aweme.xtab.newtab.fragment;

import X.AbstractC1023460cdB;
import X.C083V;
import X.C0APH;
import X.C1004260c8D;
import X.C1007540cDV;
import X.C1008740cFR;
import X.C1008830cFa;
import X.C1012910cMA;
import X.C1384070m0o;
import X.C140Z;
import X.C1679660thZ;
import X.C1690660tzJ;
import X.C19353610gt;
import X.C283910Axm;
import X.C565580M0b;
import X.C822060W6n;
import X.C904480ZTn;
import X.C932210aG0;
import X.C932530aGW;
import X.C933740aIT;
import X.C933920aIl;
import X.C985403mT;
import X.InterfaceC1017820cU5;
import X.InterfaceC1067450dm8;
import X.InterfaceC1079350e5K;
import X.InterfaceC1403770mWa;
import X.InterfaceC1972907hM;
import X.InterfaceC20123613hn;
import X.InterfaceC21013084y;
import X.InterfaceC929430aBW;
import X.InterfaceC931920aFX;
import X.InterfaceC933910aIk;
import X.InterfaceC994480bsR;
import X.InterfaceC999670c0o;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS62S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory$getSkyViewProvider$1;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.xtab.newtab.common.LiveSubMultiTabExtensionsFactory;
import com.ss.android.ugc.aweme.xtab.newtab.data.LiveSubMultiTabFeedFragmentPanel;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabChannelDataRequestSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPreviewPlayerStallFixSetting;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabSubFeedLoadMoreEmptyFix;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory$getDataFetcher$1;
import com.ss.android.ugc.aweme.xtab.singlefeed.AbsLiveTabExtensionsFactory$getMobDataContributor$1;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LiveSubMultiTabFeedFragment extends C140Z<C1004260c8D> implements LazyFragmentPagerAdapter.Laziable, InterfaceC1017820cU5, InterfaceC21013084y<Aweme>, InterfaceC994480bsR, InterfaceC1079350e5K, InterfaceC933910aIk, InterfaceC929430aBW, InterfaceC1972907hM {
    public static final List<String> F = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_xlive", "homepage_tablive"});
    public C565580M0b C;
    public InterfaceC931920aFX D;
    public final C1004260c8D E;
    public ViewGroup v;
    public C0APH w;
    public boolean x;
    public boolean y;
    public final Lazy z = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1027));
    public final Lazy A = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 812));
    public final Lazy B = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 813));

    @Override // X.InterfaceC21013084y
    public final /* synthetic */ InsertResult Ja(InsertParam insertParam) {
        return null;
    }

    @Override // X.InterfaceC1017820cU5
    public final void LJJIIZ() {
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/xtab/newtab/fragment/LiveSubMultiTabFeedFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSubMultiTabFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        return this.E;
    }

    @Override // X.InterfaceC929420aBV
    public final InterfaceC931920aFX nD() {
        return this.D;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return SV();
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return SV();
    }

    @Override // X.C140Z
    public final boolean CV() {
        DmtStatusView dmtStatusView = this.q;
        if (dmtStatusView != null && dmtStatusView.getParent() == this.l) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final boolean NV() {
        C1004260c8D c1004260c8D = (C1004260c8D) this.r;
        if (c1004260c8D != null) {
            c1004260c8D.d = true;
        }
        VV(1);
        return true;
    }

    public final LiveSubMultiTabExtensionsFactory RV() {
        return (LiveSubMultiTabExtensionsFactory) this.A.getValue();
    }

    public final LiveSubMultiTabFeedFragmentPanel SV() {
        return (LiveSubMultiTabFeedFragmentPanel) this.B.getValue();
    }

    public final String TV() {
        C933920aIl c933920aIl = C933920aIl.LIZ;
        C0APH c0aph = this.w;
        c933920aIl.getClass();
        return C933920aIl.LJ(c0aph);
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        RV().getClass();
        new FullFeedExtensionsFactory$getSkyViewProvider$1();
        return "";
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return SV().getCurFeedViewHolder();
    }

    @Override // X.C140Z, X.InterfaceC928370a9o
    public final void Cc() {
        if (LiveTabSubFeedLoadMoreEmptyFix.LIZ() && !BV()) {
            return;
        }
        boolean zPush = SceneContextTracker.push(this, "sendPreLoadRequest", "fragment");
        NV();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        if (LiveTabSubFeedLoadMoreEmptyFix.LIZ() && !BV()) {
            return;
        }
        VV(0);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactoryRV = RV();
        liveSubMultiTabExtensionsFactoryRV.getClass();
        C19353610gt.LIZIZ(new AbsLiveTabExtensionsFactory$getMobDataContributor$1(liveSubMultiTabExtensionsFactoryRV).getEventType());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, SV());
        return sparseArrayRegisterComponents;
    }

    public LiveSubMultiTabFeedFragment() {
        C1004260c8D c1004260c8D = new C1004260c8D();
        c1004260c8D.bindModel(new C1008740cFR(RV()));
        this.E = c1004260c8D;
    }

    @Override // X.C140Z
    public final boolean BV() {
        T t2;
        AbstractC1023460cdB abstractC1023460cdB;
        if (LiveTabSubFeedLoadMoreEmptyFix.LIZ()) {
            if (!super.BV() || (t2 = this.r) == 0 || (abstractC1023460cdB = (AbstractC1023460cdB) t2.getModel()) == null || !abstractC1023460cdB.isHasMore()) {
                return false;
            }
            return true;
        }
        return super.BV();
    }

    public final boolean UV() {
        String eventType = this.d;
        if (TextUtils.isEmpty(eventType)) {
            LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactoryRV = RV();
            liveSubMultiTabExtensionsFactoryRV.getClass();
            eventType = new AbsLiveTabExtensionsFactory$getMobDataContributor$1(liveSubMultiTabExtensionsFactoryRV).getEventType();
        }
        if (TextUtils.isEmpty(eventType)) {
            RV().getClass();
            eventType = "unknown_channel";
        }
        if (TextUtils.isEmpty(eventType)) {
            return false;
        }
        if (!TextUtils.equals(eventType, "homepage_xlive") && !TextUtils.equals(eventType, "homepage_tablive")) {
            return false;
        }
        return true;
    }

    public final void WV() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Object c1008830cFa = new C1008830cFa(1, 1, "", new LinkedHashMap(), -1, arguments);
        RV().LJIIL();
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(1, c1008830cFa);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetach ");
        sb.append(hashCode());
        sb.append(", uniqueLabel:");
        sb.append(TV());
        C932530aGW.LJ("LiveSubMultiTabFeedFragment", StringBuilderCache.release(sb));
    }

    public final void XV() {
        C932530aGW.LJ("LiveSubMultiTabFeedFragment", "tryAutoRefresh   >>>>>>>");
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        C1008830cFa c1008830cFa = new C1008830cFa(1, 1, "", new LinkedHashMap(), -1, arguments);
        c1008830cFa.LIZLLL.put("SHOULD_LOCAL_REFRESH", "SHOULD_LOCAL_REFRESH");
        RV().LJIIL();
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(1, c1008830cFa);
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1007540cDV c1007540cDVLIZ = C1007540cDV.LIZ();
        LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactoryRV = RV();
        liveSubMultiTabExtensionsFactoryRV.getClass();
        c1007540cDVLIZ.LIZJ(new AbsLiveTabExtensionsFactory$getMobDataContributor$1(liveSubMultiTabExtensionsFactoryRV).getEventType(), false);
        SV().onDestroyView();
        T t2 = this.r;
        if (t2 != 0) {
            t2.unBindView();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroyView ");
        sb.append(hashCode());
        sb.append(", uniqueLabel: ");
        sb.append(TV());
        C932530aGW.LJ("LiveSubMultiTabFeedFragment", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        SV().mFeedComponentsRoot.LJ(z);
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        if (F.contains(this.d) && StringUtilsKt.isNonNullOrEmpty(str)) {
            deleteItem(str);
            return null;
        }
        return null;
    }

    @Override // X.C140Z
    public final DmtStatusView IV(boolean z) {
        DmtStatusView dmtStatusViewIV = super.IV(z);
        if (dmtStatusViewIV != null) {
            dmtStatusViewIV.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtStatusViewIV.getContext().getResources(), R.color.ConstBGInverse));
            return dmtStatusViewIV;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0G80] */
    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        List<Aweme> list = insertParam.toInsertList;
        if (list != null) {
            int i = insertParam.position;
            if (!list.isEmpty()) {
                this.E.LJJJJZ(list, i);
                ((AbsLiveTabExtensionsFactory$getDataFetcher$1) RV().LJIIL()).LJFF((FeedItemList) this.E.getModel().getData());
            }
        }
    }

    public final void VV(int i) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        Object c1008830cFa = new C1008830cFa(4, 2, "", new LinkedHashMap(), i, arguments);
        RV().LJIIL();
        T t2 = this.r;
        if (t2 != 0) {
            t2.sendRequest(4, c1008830cFa);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV().handlePauseP(c1690660tzJ);
        } else {
            C822060W6n.LIZ(LiveSubMultiTabFeedFragment.class.getSimpleName());
            SV().handlePauseP(c1690660tzJ);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV().handleResumeP(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(LiveSubMultiTabFeedFragment.class.getSimpleName());
            SV().handleResumeP(c1690660tzJ);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        if (!LiveTabPreviewPlayerStallFixSetting.LIZ() || C932210aG0.LIZLLL()) {
            super.setUserVisibleHint(z);
            SV().setUserVisibleHint(z);
            if (!z && isViewValid()) {
                LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactoryRV = RV();
                liveSubMultiTabExtensionsFactoryRV.getClass();
                C19353610gt.LIZIZ(new AbsLiveTabExtensionsFactory$getMobDataContributor$1(liveSubMultiTabExtensionsFactoryRV).getEventType());
            }
        }
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        C283910Axm c283910Axm = new C283910Axm(context2);
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        C565580M0b c565580M0b = new C565580M0b(context);
        c565580M0b.LIZIZ(1);
        this.C = c565580M0b;
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4410);
        FeedNetworkStateManager.LIZ.getClass();
        ACListenerS62S0100000_25 aCListenerS62S0100000_25LJFF = FeedNetworkStateManager.LJFF(aCListenerS40S0100000_2);
        Context context3 = getContext();
        if (context3 == null) {
            context3 = AppContextManager.INSTANCE.getApplicationContext();
        }
        C565580M0b c565580M0b2 = new C565580M0b(context3);
        c565580M0b2.LIZIZ(2);
        c565580M0b2.setRetryClickListener(aCListenerS62S0100000_25LJFF);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        builderCreateDefaultBuilder.setEmptyView(this.C);
        builderCreateDefaultBuilder.setErrorView(c565580M0b2);
        builderCreateDefaultBuilder.setColorMode(1);
        c283910Axm.setBuilder(builderCreateDefaultBuilder);
        Context context4 = getContext();
        Intrinsics.checkNotNull(context4);
        c283910Axm.setUseScreenHeight(context4.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        c283910Axm.setForceDarkTheme(Boolean.TRUE);
        return c283910Axm;
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        if (UV()) {
            BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        }
        EventBusWrapper.post(new C1679660thZ(2, SV().getCurrentAweme(), SV()));
        EventBusWrapper.post(new C1384070m0o(2, SV().getCurrentAweme()));
        SV().handlePageStop(z);
        SV().LLLJ();
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        C904480ZTn<Boolean> c904480ZTn;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRefresh ");
        sb.append(hashCode());
        sb.append(", uniqueLabel: ");
        sb.append(TV());
        sb.append(", isTriggeredByNav:");
        sb.append(z);
        C932530aGW.LJ("LiveSubMultiTabFeedFragment", StringBuilderCache.release(sb));
        InterfaceC931920aFX interfaceC931920aFX = this.D;
        if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (c904480ZTn = liveTabFeedCommonViewModelLIZ.d) != null) {
            c904480ZTn.postValue(Boolean.TRUE);
        }
        if (super.nf(z)) {
            C1004260c8D c1004260c8D = (C1004260c8D) this.r;
            if (c1004260c8D != null) {
                ((C1008740cFR) c1004260c8D.mModel).b = z;
                c1004260c8D.a = z;
            }
            WV();
            return true;
        }
        return false;
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactoryRV = RV();
        C0APH c0aph = this.w;
        String strTV = TV();
        liveSubMultiTabExtensionsFactoryRV.getClass();
        if (c0aph != null && (str = c0aph.LJFF) != null && str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(liveSubMultiTabExtensionsFactoryRV.a);
            sb.append('_');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            liveSubMultiTabExtensionsFactoryRV.e = strRelease;
        }
        if (strTV != null) {
            liveSubMultiTabExtensionsFactoryRV.b = strTV;
        }
        if (c0aph != null) {
            liveSubMultiTabExtensionsFactoryRV.c = c0aph.LIZ;
            String str2 = c0aph.LIZJ;
            if (str2 != null) {
                liveSubMultiTabExtensionsFactoryRV.d = str2;
            }
        }
        super.onAttach(activity);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onAttach ");
        sb2.append(hashCode());
        sb2.append(", uniqueLabel:");
        sb2.append(TV());
        C932530aGW.LJ("LiveSubMultiTabFeedFragment", StringBuilderCache.release(sb2));
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        super.onCreate(bundle);
        LiveSubMultiTabExtensionsFactory liveSubMultiTabExtensionsFactoryRV = RV();
        liveSubMultiTabExtensionsFactoryRV.getClass();
        String eventType = new AbsLiveTabExtensionsFactory$getMobDataContributor$1(liveSubMultiTabExtensionsFactoryRV).getEventType();
        if (!C19353610gt.LIZJ(eventType).isValid() && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ(eventType), eventType)) != null) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
        }
        if (UV()) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b887131", (String) null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate ");
        sb.append(hashCode());
        sb.append(", uniqueLabel:");
        sb.append(TV());
        C932530aGW.LJ("LiveSubMultiTabFeedFragment", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void YV(X.C933190aHa r8) {
        /*
            r7 = this;
            r2 = 1
            r7.y = r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "initFeedListData "
            r1.append(r0)
            r5 = 0
            if (r8 == 0) goto L80
            X.0APH r0 = r8.LIZJ
            if (r0 == 0) goto L80
            int r0 = r0.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L19:
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            if (r8 == 0) goto L7e
            java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r8.LIZ
            if (r0 == 0) goto L7e
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2f:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveSubMultiTabFeedFragment"
            X.C932530aGW.LJ(r0, r1)
            if (r8 == 0) goto L3f
            com.bytedance.android.live.base.model.feed.FeedExtra r5 = r8.LIZIZ
        L3f:
            if (r8 == 0) goto Lb8
            java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r0 = r8.LIZ
            if (r0 == 0) goto Lb8
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto Lb8
            if (r5 == 0) goto Lb8
            java.util.List<com.bytedance.android.live.base.model.feed.FeedItem> r1 = r8.LIZ
            if (r1 == 0) goto Lb8
            java.util.ArrayList r6 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r6.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r1 = r2.next()
            com.bytedance.android.live.base.model.feed.FeedItem r1 = (com.bytedance.android.live.base.model.feed.FeedItem) r1
            X.0aIl r0 = X.C933920aIl.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0.getClass()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C933920aIl.LIZJ(r1, r5)
            r6.add(r0)
            goto L62
        L7e:
            r0 = r5
            goto L2f
        L80:
            r0 = r5
            goto L19
        L82:
            X.0c8D r0 = r7.E
            X.0G80 r4 = r0.getModel()
            X.0cFR r4 = (X.C1008740cFR) r4
            if (r4 == 0) goto Lb8
            com.ss.android.ugc.aweme.feed.model.FeedItemList r3 = new com.ss.android.ugc.aweme.feed.model.FeedItemList
            r3.<init>()
            r3.setItems(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            long r0 = r5.g
            r3.setMaxCursor(r0)
            com.google.gson.Gson r2 = X.C0E5W.LIZJ
            com.google.gson.JsonObject r1 = r5.LIZ()
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.LogPbBean> r0 = com.ss.android.ugc.aweme.feed.model.LogPbBean.class
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = (com.ss.android.ugc.aweme.feed.model.LogPbBean) r0
            r3.setLogPb(r0)
            boolean r0 = r5.hasMore
            r3.setHasMore(r0)
            r4.e = r3
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto Lcb
        Lb8:
            X.0c8D r0 = r7.E
            X.0G80 r1 = r0.getModel()
            X.0cFR r1 = (X.C1008740cFR) r1
            if (r1 == 0) goto Lc9
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = new com.ss.android.ugc.aweme.feed.model.FeedItemList
            r0.<init>()
            r1.e = r0
        Lc9:
            if (r8 == 0) goto Ld7
        Lcb:
            com.bytedance.android.live.base.model.feed.FeedExtra r0 = r8.LIZIZ
            if (r0 == 0) goto Ld7
            long r1 = r0.u
            com.ss.android.ugc.aweme.xtab.newtab.common.LiveSubMultiTabExtensionsFactory r0 = r7.RV()
            r0.f = r1
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabFeedFragment.YV(X.0aHa):void");
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        C0APH c0aph;
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            if (UV()) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            }
            EventBusWrapper.post(new C1679660thZ(1, SV().getCurrentAweme(), SV()));
            EventBusWrapper.post(new C1384070m0o(1, SV().getCurrentAweme()));
            if (z) {
                SV().tryResumePlay();
            } else {
                DmtStatusView dmtStatusViewIV = IV(false);
                if (dmtStatusViewIV == null || dmtStatusViewIV.isReset()) {
                    T t2 = this.r;
                    Intrinsics.checkNotNull(t2);
                    T t3 = t2.mModel;
                    if (t3 != 0 && ((AbstractC1023460cdB) t3).isDataEmpty() && (!((C933740aIT) LiveTabChannelDataRequestSetting.LIZIZ.getValue()).LIZJ() || (((c0aph = this.w) != null && !c0aph.LJIILIIL) || this.y))) {
                        nf(false);
                    }
                }
                SV().handlePageResume();
            }
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
            }
            xV();
            SV().LLLIZZ();
        }
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (TextUtils.equals(SV().getEventType(), str) && (viewHolderByAwemeId = SV().getViewHolderByAwemeId(str2)) != null) {
            return viewHolderByAwemeId.getTrackNode();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0100  */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabFeedFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[RETURN] */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) {
        /*
            r8 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r1 = 16384(0x4000, float:2.2959E-41)
            boolean r0 = com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting.LIZ(r1)
            r7 = 0
            r3 = 1
            r5 = 0
            if (r0 == 0) goto L83
            android.content.Context r2 = r8.getContext()
            com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo r4 = com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo.LIVE_TAB_FEED_SUB_CHANNEL_FRAGMENT_LAYOUT
            java.util.Set<java.lang.String> r0 = X.C933560aIB.LIZ
            java.lang.String r0 = "info"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting.LIZ(r1)
            if (r0 == 0) goto L47
            if (r2 == 0) goto L47
            boolean r0 = r2 instanceof android.app.Activity
            if (r0 == 0) goto L47
            java.util.Set<java.lang.String> r1 = X.C933560aIB.LIZIZ
            if (r1 == 0) goto L81
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L81
            r0 = 0
        L34:
            if (r0 != 0) goto L47
            java.lang.String r0 = r4.getViewTag()
            boolean r0 = r1.contains(r0)
            java.lang.String r6 = "LiveTabPreloadManager"
            if (r0 != 0) goto L4b
            java.lang.String r0 = "getLiveSubFeedLayout not preload "
            X.C932530aGW.LIZ(r6, r0)
        L47:
            r1 = r5
        L48:
            if (r1 == 0) goto L83
            return r1
        L4b:
            com.bytedance.nita.Nita r1 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = r4.getViewTag()     // Catch: java.lang.Exception -> L67
            com.bytedance.nita.api.INitaView r1 = r1.getNitaView(r0)     // Catch: java.lang.Exception -> L67
            com.bytedance.nita.api.AbsGlobalNitaView r1 = (com.bytedance.nita.api.AbsGlobalNitaView) r1     // Catch: java.lang.Exception -> L67
            int r0 = r4.getResId()     // Catch: java.lang.Exception -> L67
            android.app.Activity r2 = (android.app.Activity) r2     // Catch: java.lang.Exception -> L67
            android.view.View r1 = r1.getReuseViewWithActvity(r0, r2, r3)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "getLiveSubFeedLayout success "
            X.C932530aGW.LIZ(r6, r0)     // Catch: java.lang.Exception -> L67
            goto L48
        L67:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.xt.new10.pre1.liv170"
            java.lang.String r0 = "glivsubfescelay"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "getLiveSubFeedLayout failed  "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            X.C932530aGW.LIZ(r6, r0)
            goto L47
        L81:
            r0 = 1
            goto L34
        L83:
            com.ss.android.ugc.aweme.xtab.newtab.data.LiveSubMultiTabFeedFragmentPanel r0 = r8.SV()
            if (r0 == 0) goto L8d
            java.lang.String r5 = r0.getEventType()
        L8d:
            if (r5 == 0) goto La5
            int r0 = r5.length()
            if (r0 <= 0) goto L96
            r7 = 1
        L96:
            if (r7 == 0) goto La5
            X.1CXb r1 = X.C2236081CXb.LIZIZ
            android.content.Context r0 = r8.getContext()
            android.view.View r0 = r1.LJII(r0, r5)
            if (r0 == 0) goto La5
            return r0
        La5:
            com.ss.android.ugc.aweme.lego.Lego r1 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
            java.lang.Class<com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed> r0 = com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed.class
            java.lang.Object r2 = r1.getInflate(r0)
            com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate r2 = (com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate) r2
            android.content.Context r1 = r8.getContext()
            r0 = 2131560567(0x7f0d0877, float:1.874651E38)
            android.view.View r0 = r2.getView(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveSubMultiTabFeedFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        C1008740cFR c1008740cFR = (C1008740cFR) this.E.getModel();
        if (c1008740cFR instanceof InterfaceC1972907hM) {
            return c1008740cFR.replaceItems(newItemList, i, i2, interfaceC999670c0o);
        }
        interfaceC999670c0o.LIZ(null, "unsupported");
        return null;
    }
}
