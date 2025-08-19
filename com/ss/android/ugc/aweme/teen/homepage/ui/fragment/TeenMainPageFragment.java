package com.ss.android.ugc.aweme.teen.homepage.ui.fragment;

import X.AbstractC1306500jzh;
import X.AbstractC1307960k23;
import X.AnonymousClass0364;
import X.C09ET;
import X.C0VSS;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1300120jpP;
import X.C1300200jpX;
import X.C1300320jpj;
import X.C1303610jv2;
import X.C1303650jv6;
import X.C1304050jvk;
import X.C1304540jwX;
import X.C1304740jwr;
import X.C1305330jxo;
import X.C1305340jxp;
import X.C1305360jxr;
import X.C1305620jyH;
import X.C1307500k1J;
import X.C20281714Hk;
import X.C2282508qC;
import X.InterfaceC1303640jv5;
import X.InterfaceC1403770mWa;
import X.InterfaceC2337908z8;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS141S0100000_1;
import Y.AObjectS162S0100000_24;
import Y.AObjectS165S0100000_28;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.albumfeed.api.TeenAlbumService;
import com.ss.android.ugc.aweme.teen.base.extensions.ObservableExtKt;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SeekBarType;
import com.ss.android.ugc.aweme.teen.base.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SharePressGuideEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenBottomTabTransParentEvent;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import com.ss.android.ugc.aweme.teen.discovery.api.IDiscoverService;
import com.ss.android.ugc.aweme.teen.homepage.api.BottomTabController;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.MainBottomTabView;
import com.ss.android.ugc.aweme.teen.homepage.gray.MAGrayOpComponent;
import com.ss.android.ugc.aweme.teen.homepage.ui.LongPressGuideLayout;
import com.ss.android.ugc.aweme.teen.homepage.uitls.PublishGuideAnimationHelper;
import com.ss.android.ugc.aweme.teen.homepage.uitls.TeenHomeTabPopoverGuideComponent;
import com.ss.android.ugc.aweme.teen.host.ui.IPublishResult;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenMainPageFragment extends TeenAmeBaseFragment implements InterfaceC1303640jv5, FragmentTabHost.OnTabSwitchListener {
    public boolean B;
    public ScrollSwitchViewModel h;
    public MainPageDataViewModel j;
    public C1304540jwX k;
    public C1304740jwr l;
    public C1303610jv2 p;
    public DiscoverPopoverManager q;
    public PublishGuideAnimationHelper r;
    public float s;
    public int u;
    public boolean v;
    public Boolean w;
    public Map<Integer, View> g = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12982m = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 828));
    public final Lazy n = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 827));
    public final C1303650jv6 o = new C1303650jv6();

    /* renamed from: t, reason: collision with root package name */
    public String f12983t = "";
    public final Lazy x = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(597));
    public final TeenMainPageFragment$accountTeenChangeListener$1 y = new AbstractC1307960k23() { // from class: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment$accountTeenChangeListener$1
        @Override // X.AbstractC1307960k23
        public final void LIZIZ() {
            if (((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).isExperimentEnable()) {
                ((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).refreshAutoPlayEnableState();
            }
        }

        @Override // X.AbstractC1307960k23
        public final void LIZJ() {
            if (((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).isExperimentEnable()) {
                ((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).refreshAutoPlayEnableState();
            }
        }

        @Override // X.AbstractC1307960k23
        public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
            Observable<TeenCollectAlbumsResponse> collectedAlbums;
            Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
            Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
            if (!Intrinsics.areEqual(oldUserSelf.getUid(), newUserSelf.getUid()) && oldUserSelf.getHasLogin() && (collectedAlbums = TeenAlbumService.INSTANCE.getCollectedAlbums(0L, 1, null)) != null) {
                ObservableExtKt.LIZ(collectedAlbums, new TeenMainPageFragment$accountTeenChangeListener$1$onUserInfoUpdate$1(this.LIZ));
            }
            if (((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).isExperimentEnable() && !Intrinsics.areEqual(oldUserSelf.getUid(), newUserSelf.getUid())) {
                ((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).refreshAutoPlayEnableState();
            }
        }
    };
    public final Lazy z = UiExtKt.LJJI(new ALambdaS835S0100000_4(this, 681));
    public final AObjectS165S0100000_28 A = new AObjectS165S0100000_28(this, 182);
    public final Map<String, Long> C = new LinkedHashMap();
    public String D = "";

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/homepage/ui/fragment/TeenMainPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenMainPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public final HomePageTabActivityVM getHomePageTabVM() {
        return (HomePageTabActivityVM) this.f12982m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.D.length() > 0 && this.B) {
            BV(this.D);
            this.B = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.D.length() > 0 && !this.B) {
            CV(this.D);
            this.B = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        TeenHomeTabPopoverGuideComponent teenHomeTabPopoverGuideComponent;
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        C1305330jxo c1305330jxo = null;
        if (!TeenC2RecommendExp.INSTANCE.getEnable()) {
            teenHomeTabPopoverGuideComponent = null;
        } else {
            teenHomeTabPopoverGuideComponent = new TeenHomeTabPopoverGuideComponent();
        }
        ModelExtKt.LIZ(sparseArrayRegisterComponents, teenHomeTabPopoverGuideComponent);
        if (TeenCreationSettings.INSTANCE.isCreationEnable()) {
            c1305330jxo = new C1305330jxo();
        }
        ModelExtKt.LIZ(sparseArrayRegisterComponents, c1305330jxo);
        ModelExtKt.LIZ(sparseArrayRegisterComponents, ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getBBoxTeenInitComponent());
        return sparseArrayRegisterComponents;
    }

    public final String getEnterFrom() {
        String currentTab = ((MainBottomTabView) _$_findCachedViewById(R.id.qdv)).getCurrentTab();
        switch (currentTab.hashCode()) {
            case -1355066568:
                if (!currentTab.equals("TEEN_TAB_MESSAGE")) {
                    return "";
                }
                return "message";
            case -442642642:
                if (!currentTab.equals("TEEN_TAB_HOME")) {
                    return "";
                }
                if (HomePageTabActivityVMKt.getHomePageTopTabPos(getHomePageTabVM()) == 0) {
                    return "homepage_follow";
                }
                return "homepage_hot";
            case 1675549914:
                if (!currentTab.equals("TEEN_TAB_PROFILE")) {
                    return "";
                }
                return "personal_homepage";
            case 1677888184:
                if (!currentTab.equals("TEEN_TAB_DISCOVER")) {
                    return "";
                }
                return "explore";
            default:
                return "";
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
        IPublishResult.LIZ.getClass();
        IPublishResult iPublishResultLIZ = C1305360jxr.LIZ();
        if (iPublishResultLIZ != null) {
            EventBusWrapper.unregister(iPublishResultLIZ);
        }
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        c1305620jyH.removeTeenAccountChangeListener(this.y);
        DiscoverPopoverManager discoverPopoverManager = this.q;
        if (discoverPopoverManager != null) {
            C1305340jxp.LIZ();
            Disposable disposable = discoverPopoverManager.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            c1305620jyH.removeTeenAccountChangeListener(discoverPopoverManager.LJI);
        }
        C1305340jxp.LIZ();
        C1304540jwX c1304540jwX = this.k;
        if (c1304540jwX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPageSchemaDataVM");
            c1304540jwX = null;
        }
        c1304540jwX.d.removeObserver(this.A);
        ((LinkedHashMap) this.g).clear();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment$onViewCreated$3", f = "TeenMainPageFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment$onViewCreated$3, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AnonymousClass0364.LIZIZ.initData();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void BV(String str) {
        Long l = (Long) ((LinkedHashMap) this.C).get(str);
        if (l != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
            this.C.remove(str);
            if (jElapsedRealtime > 0 && Intrinsics.areEqual(str, "TEEN_TAB_DISCOVER")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("duration", String.valueOf(jElapsedRealtime));
                C1298460jmj.LIZ.onEvent("teen_explore_duration", linkedHashMap);
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumCollectEvent(C09ET event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Keva repo = Keva.getRepo("repo_has_used_album_collect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_collect_album");
        sb.append(C1305620jyH.LIZIZ.getCurUserId());
        String strRelease = StringBuilderCache.release(sb);
        boolean z = false;
        if (repo.getInt(strRelease, 0) > 0) {
            z = true;
        }
        zV(z);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLongClickGuideEvent(SharePressGuideEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        _$_findCachedViewById(R.id.p20).setVisibility(0);
        ((LottieAnimationView) _$_findCachedViewById(R.id.p22)).playAnimation();
        ScrollSwitchViewModel scrollSwitchViewModel = this.h;
        if (scrollSwitchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            scrollSwitchViewModel = null;
        }
        scrollSwitchViewModel.setPagingEnabled(false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        ScrollSwitchViewModel scrollSwitchViewModel = this.h;
        ScrollSwitchViewModel scrollSwitchViewModel2 = null;
        if (scrollSwitchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            scrollSwitchViewModel = null;
        }
        outState.putString("current_tab_name", scrollSwitchViewModel.getCurrentBottomTabName());
        ScrollSwitchViewModel scrollSwitchViewModel3 = this.h;
        if (scrollSwitchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
        } else {
            scrollSwitchViewModel2 = scrollSwitchViewModel3;
        }
        outState.putString("current_pager_name", scrollSwitchViewModel2.getCurrentPagerName());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTeenBottomTabTransParentEvent(TeenBottomTabTransParentEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.w, Boolean.valueOf(event.isTransparent()))) {
            return;
        }
        this.w = Boolean.valueOf(event.isTransparent());
        MainBottomTabView mainBottomTabView = (MainBottomTabView) _$_findCachedViewById(R.id.qdv);
        if (mainBottomTabView != null) {
            mainBottomTabView.LIZIZ(false);
        }
    }

    public final void zV(boolean z) {
        boolean z2 = Keva.getRepo("album_collect_dot_profile_tab").getBoolean("has_clicked", false);
        if (z && !z2) {
            AbstractC1306500jzh abstractC1306500jzhLIZ = ((MainBottomTabView) _$_findCachedViewById(R.id.qdv)).LIZ("TEEN_TAB_PROFILE");
            Intrinsics.checkNotNull(abstractC1306500jzhLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.homepage.bottomview.tab.NormalTab");
            abstractC1306500jzhLIZ.LJII();
        } else {
            AbstractC1306500jzh abstractC1306500jzhLIZ2 = ((MainBottomTabView) _$_findCachedViewById(R.id.qdv)).LIZ("TEEN_TAB_PROFILE");
            Intrinsics.checkNotNull(abstractC1306500jzhLIZ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.homepage.bottomview.tab.NormalTab");
            abstractC1306500jzhLIZ2.LIZ();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV(java.lang.String r9) {
        /*
            r8 = this;
            int r0 = r9.hashCode()
            java.lang.String r3 = "teen_explore_page_show"
            switch(r0) {
                case -1355066568: goto L9d;
                case -442642642: goto La9;
                case 1675549914: goto Lb5;
                case 1677888184: goto Lc1;
                default: goto L9;
            }
        L9:
            java.lang.String r2 = ""
        Lb:
            java.util.Map<java.lang.String, java.lang.Long> r4 = r8.C
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.put(r9, r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            r6 = 1
            r7 = 0
            if (r0 == 0) goto L73
            X.0jwX r0 = r8.k
            r1 = 0
            if (r0 != 0) goto L30
            java.lang.String r0 = "mainPageSchemaDataVM"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r1
        L30:
            androidx.lifecycle.MutableLiveData<X.0jxx> r0 = r0.d
            java.lang.Object r0 = r0.getValue()
            X.0jxx r0 = (X.C1305420jxx) r0
            if (r0 == 0) goto L3c
            java.lang.String r1 = r0.LIZIZ
        L3c:
            java.lang.String r5 = "click_message"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r0 == 0) goto L46
            r8.f12983t = r5
        L46:
            java.lang.String r4 = r8.f12983t
            int r1 = r4.hashCode()
            r0 = -1008311216(0xffffffffc3e66450, float:-460.7837)
            java.lang.String r3 = "enter_method"
            if (r1 == r0) goto L7f
            r0 = -777005199(0xffffffffd1afd771, float:-9.4404223E10)
            if (r1 == r0) goto L86
            r0 = 906452708(0x36075ee4, float:2.0171801E-6)
            if (r1 != r0) goto L65
            java.lang.String r0 = "click_h5"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L8e
        L65:
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            java.lang.String r0 = "click_buttom_tab"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            r1[r7] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r1)
        L73:
            int r0 = r2.length()
            if (r0 <= 0) goto L7e
            X.0jmj r0 = X.C1298460jmj.LIZ
            r0.onEvent(r2, r1)
        L7e:
            return
        L7f:
            boolean r0 = r4.equals(r5)
            if (r0 != 0) goto L8e
            goto L65
        L86:
            java.lang.String r0 = "click_push"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L65
        L8e:
            kotlin.Pair[] r1 = new kotlin.Pair[r6]
            java.lang.String r0 = r8.f12983t
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            r1[r7] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r1)
            goto L73
        L9d:
            java.lang.String r0 = "TEEN_TAB_MESSAGE"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L9
            java.lang.String r2 = "teen_message_page_show"
            goto Lb
        La9:
            java.lang.String r0 = "TEEN_TAB_HOME"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L9
            java.lang.String r2 = "teen_homepage_hot_page_show"
            goto Lb
        Lb5:
            java.lang.String r0 = "TEEN_TAB_PROFILE"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L9
            java.lang.String r2 = "teen_personal_homepage_page_show"
            goto Lb
        Lc1:
            java.lang.String r0 = "TEEN_TAB_DISCOVER"
            boolean r0 = r9.equals(r0)
            if (r0 == 0) goto L9
            r2 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment.CV(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        int iCoerceAtMost;
        String str;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel = this.h;
            if (scrollSwitchViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel = null;
            }
            scrollSwitchViewModel.setScreenOrientation(newConfig.orientation);
            int screenWidth = UIUtils.getScreenWidth(getContext());
            int screenHeight = UIUtils.getScreenHeight(getContext());
            if (newConfig.orientation == 2) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtLeast(screenWidth, screenHeight);
                str = "pad_enter_landscape_mode";
            } else {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(screenWidth, screenHeight);
                str = "pad_quit_landscape_mode";
            }
            ((MainBottomTabView) _$_findCachedViewById(R.id.qdv)).LJI(iCoerceAtMost);
            FragmentActivity activity = getActivity();
            if (activity != null && isActive() && !Intrinsics.areEqual(ScrollSwitchViewModel.Companion.get(activity).getCurrentPagerName(), "teen_page_profile")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", getEnterFrom());
                C1298460jmj.LIZ.onEvent(str, linkedHashMap);
                return;
            }
            return;
        }
        int i = this.u;
        int i2 = newConfig.screenWidthDp;
        if (i == i2) {
            return;
        }
        this.u = i2;
        MainBottomTabView mainBottomTabView = (MainBottomTabView) _$_findCachedViewById(R.id.qdv);
        int i3 = newConfig.screenWidthDp;
        mainBottomTabView.getClass();
        int iDp2px = UnitUtils.dp2px(i3) / mainBottomTabView.d.size();
        for (AbstractC1306500jzh abstractC1306500jzh : mainBottomTabView.d.values()) {
            Intrinsics.checkNotNullExpressionValue(abstractC1306500jzh, "next(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(abstractC1306500jzh, new LinearLayout.LayoutParams(iDp2px, -1));
        }
        mainBottomTabView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void AV(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment.AV(java.lang.String):void");
    }

    @Override // X.InterfaceC1303640jv5
    public final void K3(final String str, final String str2) {
        String str3;
        ScrollSwitchViewModel scrollSwitchViewModel = null;
        if (Intrinsics.areEqual(str, "TEEN_TAB_HOME")) {
            ScrollSwitchViewModel scrollSwitchViewModel2 = this.h;
            if (scrollSwitchViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel2 = null;
            }
            scrollSwitchViewModel2.setPagingEnabled(true ^ HomePageTabActivityVMKt.getRecommendC2IsSelected(getHomePageTabVM()));
            if (!Intrinsics.areEqual(str2, str) && str2 != null) {
                int iHashCode = str2.hashCode();
                if (iHashCode != -1355066568) {
                    if (iHashCode != 1675549914) {
                        if (iHashCode == 1677888184 && str2.equals("TEEN_TAB_DISCOVER")) {
                            str3 = "explore";
                            C1304050jvk.LIZIZ(str3, "click_button_icon");
                        }
                    } else if (str2.equals("TEEN_TAB_PROFILE")) {
                        str3 = "personal_homepage";
                        C1304050jvk.LIZIZ(str3, "click_button_icon");
                    }
                } else if (str2.equals("TEEN_TAB_MESSAGE")) {
                    str3 = "message";
                    C1304050jvk.LIZIZ(str3, "click_button_icon");
                }
            }
        } else if (Intrinsics.areEqual(str, "TEEN_TAB_PROFILE")) {
            ScrollSwitchViewModel scrollSwitchViewModel3 = this.h;
            if (scrollSwitchViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                scrollSwitchViewModel = scrollSwitchViewModel3;
            }
            scrollSwitchViewModel.setPagingEnabled(true);
        } else {
            ScrollSwitchViewModel scrollSwitchViewModel4 = this.h;
            if (scrollSwitchViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                scrollSwitchViewModel = scrollSwitchViewModel4;
            }
            scrollSwitchViewModel.setPagingEnabled(false);
        }
        final MainBottomTabView mainBottomTabView = (MainBottomTabView) _$_findCachedViewById(R.id.qdv);
        mainBottomTabView.getClass();
        Worker.postMain(new Runnable() { // from class: X.0jxq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str4;
                if (TextUtils.equals(str, str2) || (str4 = str) == null || TextUtils.equals(str4, "TEEN_TAB_PUBLISH")) {
                    return;
                }
                AbstractC1306500jzh abstractC1306500jzh = mainBottomTabView.d.get(str);
                if (abstractC1306500jzh != null) {
                    abstractC1306500jzh.c = true;
                    if (abstractC1306500jzh.b) {
                        abstractC1306500jzh.LJ();
                    } else {
                        abstractC1306500jzh.LIZIZ();
                    }
                }
                AbstractC1306500jzh abstractC1306500jzh2 = mainBottomTabView.d.get(str2);
                if (abstractC1306500jzh2 != null) {
                    abstractC1306500jzh2.c = false;
                    if (abstractC1306500jzh2.b) {
                        abstractC1306500jzh2.LJI();
                    } else {
                        abstractC1306500jzh2.LIZJ();
                    }
                }
                mainBottomTabView.LIZLLL(str);
                mainBottomTabView.LJ(str);
                mainBottomTabView.setCurrentTab(str);
                mainBottomTabView.LIZIZ(false);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) {
        String string;
        int i;
        String str;
        SupportSeekBarFrameLayout supportSeekBarFrameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MutableLiveData<TeenChannel> selectChannel;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent;
        MutableLiveData<Boolean> recommendTabSelectedEvent;
        LiveData<Pair<Integer, Boolean>> cleanModeEvent;
        Intrinsics.checkNotNullParameter(view, "view");
        ScrollSwitchViewModel scrollSwitchViewModel = null;
        if (bundle != null) {
            string = bundle.getString("current_tab_name");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, "TEEN_TAB_DISCOVER")) {
            ((IDiscoverService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IDiscoverService.class))).tryPreloadDiscoverData();
        }
        super.onViewCreated(view, bundle);
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 831), AFLambdaS326S0000000_28.get$arr$(594));
        this.s = UIUtils.dip2Px(getContext(), 250.0f);
        this.o.LIZ(this);
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            this.p = C1300200jpX.LIZ(activity);
            MainPageDataViewModel.Companion companion = MainPageDataViewModel.Companion;
            this.j = companion.get(activity);
            ScrollSwitchViewModel.Companion companion2 = ScrollSwitchViewModel.Companion;
            this.h = companion2.get(activity);
            this.k = C1300120jpP.LIZ(activity);
            this.l = C1300320jpj.LIZ(activity);
            MainPageDataViewModel mainPageDataViewModel = this.j;
            if (mainPageDataViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainPageDataViewModel");
                mainPageDataViewModel = null;
            }
            mainPageDataViewModel.getRefreshTab().observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 183));
            MainPageDataViewModel mainPageDataViewModel2 = this.j;
            if (mainPageDataViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainPageDataViewModel");
                mainPageDataViewModel2 = null;
            }
            mainPageDataViewModel2.getRefreshTabEnd().observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 184));
            C1304740jwr c1304740jwr = this.l;
            if (c1304740jwr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarVM");
                c1304740jwr = null;
            }
            View view2 = getView();
            if (view2 != null) {
                supportSeekBarFrameLayout = (SupportSeekBarFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qd__res_0x7f0a6d04);
            } else {
                supportSeekBarFrameLayout = null;
            }
            c1304740jwr.a = supportSeekBarFrameLayout;
            C1304740jwr c1304740jwr2 = this.l;
            if (c1304740jwr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarVM");
                c1304740jwr2 = null;
            }
            View view3 = getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xm_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            c1304740jwr2.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            C1304740jwr c1304740jwr3 = this.l;
            if (c1304740jwr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBarVM");
                c1304740jwr3 = null;
            }
            SeekBarType seekBarType = SeekBarType.FEED;
            c1304740jwr3.getClass();
            Intrinsics.checkNotNullParameter(seekBarType, "<set-?>");
            c1304740jwr3.d = seekBarType;
            ScrollSwitchViewModel scrollSwitchViewModel2 = this.h;
            if (scrollSwitchViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel2 = null;
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(this, 185);
            scrollSwitchViewModel2.getClass();
            scrollSwitchViewModel2.i.observe(viewLifecycleOwner, aObjectS165S0100000_28);
            ScrollSwitchViewModel scrollSwitchViewModel3 = this.h;
            if (scrollSwitchViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel3 = null;
            }
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 138);
            scrollSwitchViewModel3.getClass();
            scrollSwitchViewModel3.j.observe(viewLifecycleOwner2, aObjectS162S0100000_24);
            ScrollSwitchViewModel scrollSwitchViewModel4 = this.h;
            if (scrollSwitchViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel4 = null;
            }
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            AObjectS165S0100000_28 aObjectS165S0100000_282 = new AObjectS165S0100000_28(this, 186);
            scrollSwitchViewModel4.getClass();
            scrollSwitchViewModel4.e.observe(viewLifecycleOwner3, aObjectS165S0100000_282);
            ScrollSwitchViewModel scrollSwitchViewModel5 = this.h;
            if (scrollSwitchViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel5 = null;
            }
            LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            AObjectS165S0100000_28 aObjectS165S0100000_283 = new AObjectS165S0100000_28(this, 187);
            scrollSwitchViewModel5.getClass();
            scrollSwitchViewModel5.g.observe(viewLifecycleOwner4, aObjectS165S0100000_283);
            MainPageDataViewModel mainPageDataViewModel3 = this.j;
            if (mainPageDataViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainPageDataViewModel");
                mainPageDataViewModel3 = null;
            }
            mainPageDataViewModel3.getCurrentAweme().observe(getViewLifecycleOwner(), new C2282508qC(new ALambdaS912S0100000_28(this, 489)));
            TeenFeedStatusVM teenFeedStatusVM = (TeenFeedStatusVM) this.z.getValue();
            if (teenFeedStatusVM != null && (cleanModeEvent = teenFeedStatusVM.getCleanModeEvent()) != null) {
                cleanModeEvent.observe(getViewLifecycleOwner(), new C2282508qC(new ALambdaS912S0100000_28(this, 490)));
            }
            if (TeenC2RecommendExp.INSTANCE.getEnable()) {
                HomePageTabActivityVM homePageTabVM = getHomePageTabVM();
                if (homePageTabVM != null && (recommendTabSelectedEvent = homePageTabVM.getRecommendTabSelectedEvent()) != null) {
                    recommendTabSelectedEvent.observe(getViewLifecycleOwner(), new C2282508qC(new ALambdaS912S0100000_28(this, 491)));
                }
                HomePageTabActivityVM homePageTabVM2 = getHomePageTabVM();
                if (homePageTabVM2 != null && (recommendC2SelectedEvent = homePageTabVM2.getRecommendC2SelectedEvent()) != null) {
                    recommendC2SelectedEvent.observe(getViewLifecycleOwner(), new C2282508qC(new ALambdaS912S0100000_28(this, 487)));
                }
                TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.n.getValue();
                if (teenFeedChannelSelectActivityVM != null && (selectChannel = teenFeedChannelSelectActivityVM.getSelectChannel()) != null) {
                    selectChannel.observe(getViewLifecycleOwner(), new C2282508qC(new ALambdaS912S0100000_28(this, 488)));
                }
            }
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 829), AFLambdaS326S0000000_28.get$arr$(591));
            if (C20281714Hk.LIZIZ.LIZJ()) {
                MAGrayOpComponent.LIZ(activity);
            } else {
                C1300200jpX.LIZ(activity).Yk1(new InterfaceC1303640jv5() { // from class: X.03oa
                    @Override // X.InterfaceC1303640jv5
                    public final void K3(String str2, String str3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("teen onBottomTabChanged, toFragmentTag:");
                        sb.append(str2);
                        CrashlyticsWrapper.log("GlobalGrayManager", StringBuilderCache.release(sb));
                        ((HomePageTabActivityVM) ViewModelProviders.of(activity).get(HomePageTabActivityVM.class)).getMainTabSelectedEvent().setValue(Boolean.valueOf(Intrinsics.areEqual(str2, "TEEN_TAB_HOME")));
                        if (Intrinsics.areEqual(str2, "TEEN_TAB_HOME")) {
                            GlobalGrayManager.INSTANCE.getClass();
                            GlobalGrayManager.LJII().LJI();
                            return;
                        }
                        GlobalGrayManager.INSTANCE.getClass();
                        AbstractC21677719ls abstractC21677719lsLJII = GlobalGrayManager.LJII();
                        if (!abstractC21677719lsLJII.LIZJ) {
                            return;
                        }
                        ALog.i("GlobalGrayManager", "exitMainTab, resetMainActivity");
                        abstractC21677719lsLJII.LJIIJ();
                    }
                });
                ((HomePageTabActivityVM) ViewModelProviders.of(activity).get(HomePageTabActivityVM.class)).getRecommendTabSelectedEvent().observe(activity, new Observer() { // from class: X.03oY
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Boolean bool = (Boolean) obj;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("teen onTopTabChanged, recommendTabSelectedEvent:");
                        sb.append(bool);
                        CrashlyticsWrapper.log("GlobalGrayManager", StringBuilderCache.release(sb));
                        if (bool.booleanValue()) {
                            GlobalGrayManager.INSTANCE.getClass();
                            AbstractC21677719ls abstractC21677719lsLJII = GlobalGrayManager.LJII();
                            if (abstractC21677719lsLJII.LIZLLL()) {
                                ALog.i("GlobalGrayManager", "enterRecommendTab, applyToMainActivity");
                                abstractC21677719lsLJII.LIZ();
                                return;
                            }
                            return;
                        }
                        GlobalGrayManager.INSTANCE.getClass();
                        GlobalGrayManager.LJ();
                    }
                });
                ScrollSwitchViewModel scrollSwitchViewModel6 = companion2.get(activity);
                AObjectS165S0100000_28 aObjectS165S0100000_284 = new AObjectS165S0100000_28(scrollSwitchViewModel6, 252);
                scrollSwitchViewModel6.getClass();
                scrollSwitchViewModel6.a.observe(activity, aObjectS165S0100000_284);
                companion.get(activity).getFeedConsumeContent().observe(activity, new AObjectS141S0100000_1(activity, 82));
            }
        }
        ((LongPressGuideLayout) _$_findCachedViewById(R.id.p20)).setPageEnabledListener(new InterfaceC2337908z8() { // from class: X.0jvl
            @Override // X.InterfaceC2337908z8
            public final void LIZ() {
                ScrollSwitchViewModel scrollSwitchViewModel7 = this.LIZ.h;
                if (scrollSwitchViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                    scrollSwitchViewModel7 = null;
                }
                scrollSwitchViewModel7.setPagingEnabled(true);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z56), new ACListenerS42S0100000_4(this, 554));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass3(null), 2, null);
        Context context = getContext();
        boolean z = false;
        if (context != null && context.getResources().getConfiguration() != null) {
            i = context.getResources().getConfiguration().screenWidthDp;
        } else {
            i = 0;
        }
        this.u = i;
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 832), AFLambdaS326S0000000_28.get$arr$(595));
        C1303610jv2 c1303610jv2 = this.p;
        if (c1303610jv2 != null) {
            if (string == null) {
                str = "TEEN_TAB_HOME";
            } else {
                str = string;
            }
            c1303610jv2.Zk1(str, false);
        }
        if (Intrinsics.areEqual(string, "TEEN_TAB_PROFILE") && C1305620jyH.LIZIZ.hasLogin()) {
            ScrollSwitchViewModel scrollSwitchViewModel7 = this.h;
            if (scrollSwitchViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                scrollSwitchViewModel7 = null;
            }
            scrollSwitchViewModel7.setShowPage("teen_page_setting");
            if (Intrinsics.areEqual(bundle.getString("current_pager_name"), "teen_page_setting")) {
                _$_findCachedViewById(R.id.z56).setVisibility(0);
            }
        }
        if (string != null) {
            MainBottomTabView mainBottomTabView = (MainBottomTabView) _$_findCachedViewById(R.id.qdv);
            AbstractC1306500jzh abstractC1306500jzh = mainBottomTabView.d.get(string);
            if (abstractC1306500jzh != null) {
                abstractC1306500jzh.c = true;
                if (abstractC1306500jzh.b) {
                    abstractC1306500jzh.LJ();
                } else {
                    abstractC1306500jzh.LIZIZ();
                }
            }
            mainBottomTabView.LIZLLL(string);
            mainBottomTabView.LJ(string);
        }
        C1304540jwX c1304540jwX = this.k;
        if (c1304540jwX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mainPageSchemaDataVM");
            c1304540jwX = null;
        }
        c1304540jwX.d.observeForever(this.A);
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            TeenLaunchTaskUtils.LIZIZ(new ALambdaS553S0200000_28(this, activity2, 85), AFLambdaS326S0000000_28.get$arr$(596));
        }
        Keva repo = Keva.getRepo("repo_has_used_album_collect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_collect_album");
        sb.append(C1305620jyH.LIZIZ.getCurUserId());
        if (repo.getInt(StringBuilderCache.release(sb), 0) > 0) {
            z = true;
        }
        zV(z);
        SparseArray<InterfaceC1403770mWa> components = getComponents();
        if (components != null) {
            ModelExtKt.LJ(components, new ALambdaS501S0200000_28(view, bundle, 92));
        }
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel8 = this.h;
            if (scrollSwitchViewModel8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateManager");
            } else {
                scrollSwitchViewModel = scrollSwitchViewModel8;
            }
            scrollSwitchViewModel.setScreenOrientation(getResources().getConfiguration().orientation);
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0jvm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2;
                    if (view.getWidth() > view.getHeight()) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    ScrollSwitchViewModel scrollSwitchViewModel9 = this.h;
                    ScrollSwitchViewModel scrollSwitchViewModel10 = null;
                    if (scrollSwitchViewModel9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                        scrollSwitchViewModel9 = null;
                    }
                    Integer value = scrollSwitchViewModel9.getScreenOrientation().getValue();
                    if (value == null || value.intValue() != i2) {
                        ScrollSwitchViewModel scrollSwitchViewModel11 = this.h;
                        if (scrollSwitchViewModel11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("stateManager");
                        } else {
                            scrollSwitchViewModel10 = scrollSwitchViewModel11;
                        }
                        scrollSwitchViewModel10.setScreenOrientation(i2);
                        ((MainBottomTabView) this._$_findCachedViewById(R.id.qdv)).LJI(view.getWidth());
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0jv6 r4 = r5.o
            r4.getClass()
            java.lang.Class<com.ss.android.ugc.aweme.teen.api.ITeenHomepageService> r0 = com.ss.android.ugc.aweme.teen.api.ITeenHomepageService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r2 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.teen.api.ITeenHomepageService r2 = (com.ss.android.ugc.aweme.teen.api.ITeenHomepageService) r2
            r3 = 2131572345(0x7f0d3679, float:1.8770399E38)
            if (r2 == 0) goto L41
            androidx.fragment.app.FragmentActivity r1 = r5.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "HomepageNitaView"
            android.view.View r2 = r2.LIZIZ(r1, r3, r0)
            if (r2 == 0) goto L41
        L2c:
            r0 = 2131389748(0x7f0a6d34, float:1.8400048E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.ies.uikit.tabhost.FragmentTabHost r1 = (com.bytedance.ies.uikit.tabhost.FragmentTabHost) r1
            r4.LIZ = r1
            if (r1 == 0) goto L3d
            r0 = 1
            r1.setHideWhenTabChanged(r0)
        L3d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L41:
            r0 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r6, r3, r7, r0)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenMainPageFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost.OnTabSwitchListener
    public final void onTabSwitched(String str, Fragment fragment, Fragment fragment2) {
        C1307500k1J c1307500k1J;
        BottomTabController bottomTabController = BottomTabController.INSTANCE;
        bottomTabController.setNormalEnterMethod("click_buttom_tab");
        FragmentActivity activity = getActivity();
        if (str != null) {
            bottomTabController.notifyTabSelectedChange(this.D, str);
        }
        int i = 0;
        String str2 = "";
        boolean z = true;
        if (!Intrinsics.areEqual(this.D, str) && this.B) {
            if (str != null) {
                if (str.length() > 0) {
                    CV(str);
                    this.f12983t = "";
                    BV(this.D);
                    if (str != null) {
                    }
                }
                str2 = str;
            }
        } else if (str != null) {
            str2 = str;
        }
        this.D = str2;
        if (activity != null && fragment != null) {
            if (Intrinsics.areEqual(str, "TEEN_TAB_HOME") && (!HomePageTabActivityVMKt.getRecommendTabIsSelected(getHomePageTabVM()) || !HomePageTabActivityVMKt.getRecommendC2IsSelected(getHomePageTabVM()))) {
                TeenLaunchTaskUtils.LIZIZ(new ALambdaS848S0100000_17(activity, 341), AFLambdaS326S0000000_28.get$arr$(593));
            } else {
                ImmersionBar immersionBarWith = ImmersionBar.with(activity);
                immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
                immersionBarWith.init();
            }
            if (TeenC2RecommendExp.INSTANCE.getEnable()) {
                MainBottomTabView mainBottomTabView = (MainBottomTabView) _$_findCachedViewById(R.id.qdv);
                AbstractC1306500jzh abstractC1306500jzhLIZ = null;
                if (mainBottomTabView != null) {
                    abstractC1306500jzhLIZ = mainBottomTabView.LIZ("TEEN_TAB_HOME");
                }
                if ((abstractC1306500jzhLIZ instanceof C1307500k1J) && (c1307500k1J = (C1307500k1J) abstractC1306500jzhLIZ) != null) {
                    if (!Intrinsics.areEqual(str, "TEEN_TAB_HOME") || !HomePageTabActivityVMKt.getRecommendTabIsSelected(getHomePageTabVM()) || !TeenFeedChannelSelectActivityVMKt.isRecommendChannel((TeenFeedChannelSelectActivityVM) this.n.getValue())) {
                        z = false;
                    }
                    ImageView imageView = c1307500k1J.g;
                    if (!z) {
                        i = 4;
                    }
                    imageView.setVisibility(i);
                }
            }
        }
    }

    public static void EV(TeenMainPageFragment teenMainPageFragment, String str, String str2, String str3) {
        ALambdaS204S1100000_28 aLambdaS204S1100000_28 = new ALambdaS204S1100000_28(teenMainPageFragment, str, 14);
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (c1305620jyH.hasLogin()) {
            aLambdaS204S1100000_28.invoke();
            return;
        }
        FragmentActivity activity = teenMainPageFragment.getActivity();
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", str3);
        c1305620jyH.showLogin(activity, "homepage_hot", str2, c0vss.LIZ, null);
    }
}
