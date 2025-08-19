package com.bytedance.android.shopping.anchorv4.containers;

import X.C0B0T;
import X.C0D0D;
import X.C0D0X;
import X.C0D56;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C2399551Ipq;
import X.C303640BoV;
import X.C332540Cu1;
import X.C333670Cvq;
import X.C333930CwG;
import X.C333950CwI;
import X.C333980CwL;
import X.C333990CwM;
import X.C334200Cwh;
import X.C334640CxP;
import X.C334690CxU;
import X.C334710CxW;
import X.C337370D4i;
import X.C337620D5h;
import X.C346430DbK;
import X.InterfaceC330860CrJ;
import X.InterfaceC333710Cvu;
import X.InterfaceC333960CwJ;
import X.InterfaceC334070CwU;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.common.api.IPageStateListenerHelper;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerMarketingService;
import com.bytedance.android.ec.common.api.usertracker.IECUserTrackerService;
import com.bytedance.android.ec.common.api.usertracker.PostActionType;
import com.bytedance.android.ec.common.api.usertracker.UserTrackerContext;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.hybrid.service.MallDeepFeedAnimationServiceImpl;
import com.bytedance.android.ec.model.event.AnchorV4OpenedEvent;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.compat.AdNationalTaskInfo;
import com.bytedance.android.shopping.anchorv4.containers.ProductDetailActivity;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.containers.page.FullScreenProductDetailPage;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;
import com.bytedance.android.shopping.api.PageDestroyTypeEvent;
import com.bytedance.android.shopping.api.anchorv3.ECSceneTransitionData;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.service.ECAnchorV3Service;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.gyf.barlibrary.OSUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes53.dex */
public final class ProductDetailActivity extends AbsActivity implements InterfaceC334070CwU, C0D0D, InterfaceC330860CrJ {
    public boolean a;
    public Object b;
    public ImmersionBar c;
    public FrameLayout d;
    public C333930CwG e;
    public IPageStateListenerHelper i;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 327));
    public final C333670Cvq g = new C333670Cvq();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(299));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(300));
    public final int k = System.identityHashCode(this);
    public final C333990CwM l = new C333990CwM(this);

    @Override // X.C0D0D
    public final void closeComment() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            interfaceC333960CwJ.LJI();
        }
    }

    @Override // X.C0D0D
    public final String getSessionId() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            return interfaceC333960CwJ.getSessionId();
        }
        return null;
    }

    @Override // X.C15PE
    public final View provideTopRightViews() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            return interfaceC333960CwJ.provideTopRightViews();
        }
        return null;
    }

    public final String W3() {
        V4NativeParams nativeParams;
        String fractionListenerId;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams == null || (nativeParams = defaultPageParams.getNativeParams()) == null || (fractionListenerId = nativeParams.getFractionListenerId()) == null || !C337620D5h.LIZJ(fractionListenerId)) {
            return null;
        }
        return fractionListenerId;
    }

    @Override // X.InterfaceC334070CwU
    public final AnchorV4Param getDefaultPageParams() {
        Object obj;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            obj = extras.get("param_key");
        } else {
            obj = null;
        }
        if (!(obj instanceof AnchorV4Param)) {
            return null;
        }
        return (AnchorV4Param) obj;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC333960CwJ interfaceC333960CwJ;
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null && interfaceC333960CwJ.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        IPageStateListenerHelper iPageStateListenerHelper = this.i;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStart();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        AdNationalTaskInfo taskInfo;
        V4NativeParams nativeParams;
        super.onPause();
        IPageStateListenerHelper iPageStateListenerHelper = this.i;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onPause();
        }
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) this.j.getValue();
        if (iEShoppingHostService != null) {
            iEShoppingHostService.onConvertPagePause(this.k);
        }
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            taskInfo = nativeParams.getTaskInfo();
        } else {
            taskInfo = null;
        }
        C0D56.LIZ(taskInfo);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (!OSUtils.isEMUI3_0() && !OSUtils.isEMUI3_1()) {
            C346430DbK c346430DbK = C346430DbK.LIZ;
            Window window = getWindow();
            c346430DbK.getClass();
            C346430DbK.LIZ(window);
            ImmersionBar immersionBarWith = ImmersionBar.with(this);
            this.c = immersionBarWith;
            if (immersionBarWith != null) {
                immersionBarWith.statusBarDarkFont(true);
                immersionBarWith.init();
            }
        }
    }

    public ProductDetailActivity() {
        int i = C332540Cu1.LIZIZ;
        if (i == 2 || i == 4) {
            C337370D4i.LIZ();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        V4NativeParams nativeParams;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        String strW3 = W3();
        if (strW3 != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJ.iterator();
            while (it.hasNext()) {
                it.next().invoke(strW3);
            }
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.i;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onResume();
        }
        AdNationalTaskInfo taskInfo = null;
        this.g.LIZIZ(null);
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) this.j.getValue();
        if (iEShoppingHostService != null) {
            iEShoppingHostService.onConvertPageResume(this.k);
        }
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams = defaultPageParams.getNativeParams()) != null) {
            taskInfo = nativeParams.getTaskInfo();
        }
        C0D56.LIZIZ(taskInfo);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        String strW3 = W3();
        if (strW3 != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJFF.iterator();
            while (it.hasNext()) {
                it.next().invoke(strW3);
            }
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.i;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onStop();
        }
        this.g.LIZJ(null, this);
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.pro236", "com_bytedance_android_shopping_anchorv4_containers_ProductDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.con19.pro236", "com_bytedance_android_shopping_anchorv4_containers_ProductDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        IECUserTrackerMarketingService marketingService;
        super.onDestroy();
        if (this.a) {
            return;
        }
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null) {
            C333930CwG.LIZ(c333930CwG.LIZJ);
        }
        C2399551Ipq.LIZIZ.getIECLightMissionService().removeObserver(this, this.b);
        this.b = null;
        ImmersionBar immersionBar = this.c;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        String strW3 = W3();
        if (strW3 != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJI.iterator();
            while (it.hasNext()) {
                it.next().invoke(strW3);
            }
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.i;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onDestroy();
        }
        C303640BoV.LIZIZ();
        ECSdk eCSdk = ECSdk.INSTANCE;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null) {
            iECUserTrackerService.leavePage(new UserTrackerContext(this, "product_detail", true, null, null));
        }
        IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService2 != null && (marketingService = iECUserTrackerService2.getMarketingService()) != null) {
            marketingService.postAction("product_detail_visit_seconds", PostActionType.END_DURATION, "product_detail");
        }
        EventBusWrapper.post(PageDestroyTypeEvent.PRODUCT_DETAIL_FULL);
        C333670Cvq c333670Cvq = this.g;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        c333670Cvq.getClass();
        C333670Cvq.LIZ(null, defaultPageParams);
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) this.j.getValue();
        if (iEShoppingHostService != null) {
            iEShoppingHostService.onLeaveConvertPage(this.k);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        InterfaceC333960CwJ interfaceC333960CwJ;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            interfaceC333960CwJ.onSaveInstanceState(outState);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            C2399551Ipq.LIZIZ.getIECLightMissionService().dispatchShopPageTouchEvent(motionEvent, this.b);
            return super.dispatchTouchEvent(motionEvent);
        }
        C2399551Ipq.LIZIZ.getIECLightMissionService().dispatchShopPageTouchEvent(motionEvent, this.b);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zDispatchTouchEvent;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        InterfaceC333960CwJ interfaceC333960CwJ;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.con19.pro236", "INVOKESPECIAL_com_bytedance_android_shopping_anchorv4_containers_ProductDetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C333930CwG c333930CwG = this.e;
        if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
            interfaceC333960CwJ.onConfigurationChanged(newConfig);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        V4NativeParams nativeParams;
        V4NativeParams nativeParams2;
        IPageStateListenerHelper iPageStateListenerHelperCreatePageStateListenerHelper;
        ECSceneTransitionData sceneTransitionData;
        Integer transitionSharedViewId;
        Object objCreateFailure;
        IECUserTrackerMarketingService marketingService;
        V4NativeParams nativeParams3;
        boolean z;
        String name = ProductDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C334200Cwh.LIZIZ(this);
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        super.onCreate(bundle);
        C333980CwL.LIZ(true);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        String sourceBtmToken = null;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.pro236", "chlivplusta1", "java/lang/Throwable", ProfileManager.VERSION);
            booleanRef.element = false;
        }
        if (ECAppInfoService.INSTANCE.isSaas()) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && iAdapterService.isLiveServiceReady()) {
                z = true;
            } else {
                z = false;
            }
            booleanRef.element = z;
            new BaseMetricsEvent() { // from class: X.0Cw2
                @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
                public final void buildParams() {
                    String str;
                    if (booleanRef.element) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    InterfaceC330220CqH.LIZ.getClass();
                    appendParam("live_plugin_has_init", str, C330200CqF.LIZIZ);
                }

                {
                    super("saas_anchorv4_create_event");
                }
            }.post(null, null);
            if (!booleanRef.element) {
                this.a = true;
                finish();
                C0D0X.LIZJ("page_create", "failed", "插件加载失败", true, null);
                return;
            }
        }
        IECWeakNetService iECWeakNetServiceLIZ = C334640CxP.LIZ();
        if (iECWeakNetServiceLIZ != null) {
            iECWeakNetServiceLIZ.tryOpenECWeakNetOpt();
        }
        FrameLayout frameLayout = new FrameLayout(this);
        this.d = frameLayout;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, frameLayout);
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            frameLayout2 = null;
        }
        C333930CwG c333930CwG = new C333930CwG(this, new C333950CwI(frameLayout2, null, null), this);
        this.e = c333930CwG;
        c333930CwG.LIZIZ(bundle);
        C0D56 c0d56 = C0D56.LIZ;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        c0d56.getClass();
        if (C0D56.LIZJ(this, intent)) {
            IEcTurnaroundService iEcTurnaroundService = (IEcTurnaroundService) this.h.getValue();
            if (iEcTurnaroundService != null) {
                iEcTurnaroundService.bindActivity(this);
            }
            IEcTurnaroundService iEcTurnaroundService2 = (IEcTurnaroundService) this.h.getValue();
            if (iEcTurnaroundService2 != null) {
                iEcTurnaroundService2.tryAddTurnaroundView();
            }
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        AnchorV4Param defaultPageParams = getDefaultPageParams();
        if (defaultPageParams != null && (nativeParams3 = defaultPageParams.getNativeParams()) != null) {
            sourceBtmToken = nativeParams3.getSourceBtmToken();
        }
        btmSDK.registerBtmPageOnCreate(this, "a1.b8094", sourceBtmToken);
        this.b = C2399551Ipq.LIZIZ.getIECLightMissionService().getLifeCycleObserver(this);
        ECSdk eCSdk = ECSdk.INSTANCE;
        IECUserTrackerService iECUserTrackerService = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService != null) {
            iECUserTrackerService.enterPage(new UserTrackerContext(this, "product_detail", true, null, null));
        }
        IECUserTrackerService iECUserTrackerService2 = (IECUserTrackerService) eCSdk.getService(IECUserTrackerService.class);
        if (iECUserTrackerService2 != null && (marketingService = iECUserTrackerService2.getMarketingService()) != null) {
            marketingService.postAction("product_detail_visit_seconds", PostActionType.START_DURATION, "product_detail");
        }
        C333990CwM c333990CwM = this.l;
        AnchorV4Param defaultPageParams2 = getDefaultPageParams();
        if (defaultPageParams2 != null) {
            nativeParams = defaultPageParams2.getNativeParams();
        } else {
            nativeParams = null;
        }
        c333990CwM.getClass();
        if (nativeParams != null && (sceneTransitionData = nativeParams.getSceneTransitionData()) != null && (transitionSharedViewId = sceneTransitionData.getTransitionSharedViewId()) != null) {
            transitionSharedViewId.intValue();
            String transitionName = nativeParams.getSceneTransitionData().getTransitionName();
            if (transitionName != null) {
                c333990CwM.LIZ.overridePendingTransition(0, 0);
                View viewFindViewById = c333990CwM.LIZ.findViewById(R.id.as5);
                ViewCompat.setTransitionName(viewFindViewById, transitionName);
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setDuration(300L);
                changeBounds.setInterpolator(new DecelerateInterpolator());
                changeBounds.addTarget(viewFindViewById);
                c333990CwM.LIZ.getWindow().setSharedElementEnterTransition(changeBounds);
                Fade fade = new Fade();
                fade.setDuration(350L);
                c333990CwM.LIZ.getWindow().setEnterTransition(fade);
            } else {
                try {
                    if (C303640BoV.LIZ != null && C303640BoV.LIZIZ != null && C303640BoV.LIZJ > 0 && C303640BoV.LIZLLL > 0 && C303640BoV.LJ > 0 && C303640BoV.LJFF > 0) {
                        c333990CwM.LIZLLL = C303640BoV.LIZJ;
                        c333990CwM.LJ = C303640BoV.LIZLLL;
                        c333990CwM.LJFF = C303640BoV.LJ;
                        c333990CwM.LJI = C303640BoV.LJFF;
                        c333990CwM.LIZIZ = MallDeepFeedAnimationServiceImpl.LJII().LIZ(c333990CwM.LIZ, C303640BoV.LIZ, true);
                        c333990CwM.LIZJ = MallDeepFeedAnimationServiceImpl.LJII().LIZ(c333990CwM.LIZ, C303640BoV.LIZIZ, false);
                        C303640BoV.LIZJ(c333990CwM.LIZ, c333990CwM.LIZJ, c333990CwM.LIZIZ, c333990CwM.LIZLLL, c333990CwM.LJ, c333990CwM.LJFF, c333990CwM.LJI);
                    }
                    C303640BoV.LIZIZ();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.anc1.con19.pdt", "inscetra6ani1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        String strW3 = W3();
        if (strW3 != null) {
            ECAnchorV3Service.LIZ.getClass();
            Iterator<Function1<String, Unit>> it = ECAnchorV3Service.LJII.iterator();
            while (it.hasNext()) {
                it.next().invoke(strW3);
            }
        }
        AnchorV4Param defaultPageParams3 = getDefaultPageParams();
        if (defaultPageParams3 != null && (nativeParams2 = defaultPageParams3.getNativeParams()) != null && C337620D5h.LIZJ(nativeParams2.getPageStateListenerId())) {
            IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
            if (iECCommonService != null) {
                iPageStateListenerHelperCreatePageStateListenerHelper = iECCommonService.createPageStateListenerHelper(nativeParams2.getPageStateListenerId(), nativeParams2.getPageStateListenerExtra());
            } else {
                iPageStateListenerHelperCreatePageStateListenerHelper = null;
            }
            this.i = iPageStateListenerHelperCreatePageStateListenerHelper;
        }
        IPageStateListenerHelper iPageStateListenerHelper = this.i;
        if (iPageStateListenerHelper != null) {
            iPageStateListenerHelper.onCreate();
        }
        this.g.LJ(true, isActive());
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) this.j.getValue();
        if (iEShoppingHostService != null) {
            iEShoppingHostService.onEnterConvertPage(this.k);
        }
        EventBusWrapper.post(new AnchorV4OpenedEvent());
        Map<String, String> map = C334710CxW.LIZJ;
        C334690CxU.LIZ(-1, this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ProductDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0CwE] */
    @Override // X.InterfaceC334070CwU
    public final InterfaceC333960CwJ createPage(AnchorV4Param anchorV4Param, Bundle bundle, String viewModelKey) {
        Intrinsics.checkNotNullParameter(viewModelKey, "viewModelKey");
        C0B0T c0b0t = new C0B0T(this);
        ViewModelStore viewModelStore = getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return new FullScreenProductDetailPage(this, c0b0t, viewModelStore, viewModelKey, anchorV4Param, bundle, new InterfaceC333710Cvu() { // from class: X.0CwE
            @Override // X.InterfaceC333710Cvu
            public final void LJIIIZ(boolean z) {
            }

            @Override // X.InterfaceC333710Cvu
            public final Fragment getFragment() {
                return null;
            }

            @Override // X.InterfaceC333710Cvu
            public final Object LJI() {
                return this.LIZ;
            }

            @Override // X.InterfaceC333710Cvu
            public final PageFinder LIZJ() {
                PageFinder pageFinder = (PageFinder) this.LIZ.f.getValue();
                Intrinsics.checkNotNullExpressionValue(pageFinder, "access$getPageFinder(...)");
                return pageFinder;
            }

            @Override // X.InterfaceC333710Cvu
            public final void LIZIZ(RecyclerView recyclerView) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            }

            @Override // X.InterfaceC333710Cvu
            public final void LIZLLL(PackResponseDTO packDTO) {
                Intrinsics.checkNotNullParameter(packDTO, "packDTO");
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJFF(HeadGaussRecyclerView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.InterfaceC333710Cvu
            public final FragmentManager LJIIIIZZ(boolean z) {
                FragmentManager supportFragmentManager = this.LIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                return supportFragmentManager;
            }

            @Override // X.InterfaceC333710Cvu
            public final void toggleStatusFont(boolean z) {
                ImmersionBar immersionBar = this.LIZ.c;
                if (immersionBar != null) {
                    immersionBar.reset();
                    immersionBar.statusBarDarkFont(z);
                    immersionBar.init();
                }
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJ(BaseProductDetailPage page) {
                RunnableC333970CwK runnableC333970CwK;
                Intrinsics.checkNotNullParameter(page, "page");
                C333930CwG c333930CwG = this.LIZ.e;
                if (c333930CwG != null && Intrinsics.areEqual(page, c333930CwG.LIZJ) && (runnableC333970CwK = c333930CwG.LJ) != null) {
                    runnableC333970CwK.run();
                }
            }

            @Override // X.InterfaceC333710Cvu
            public final void LJII(boolean z) {
                Comparable transitionSharedViewId;
                V4NativeParams nativeParams;
                ECSceneTransitionData sceneTransitionData;
                Object objCreateFailure;
                String fractionListenerId;
                InterfaceC333960CwJ interfaceC333960CwJ;
                V4NativeParams nativeParams2;
                ProductDetailActivity productDetailActivity = this.LIZ;
                productDetailActivity.getClass();
                ECAnchorV3Service.LIZ.getClass();
                Iterator<Function2<String, String, Unit>> it = ECAnchorV3Service.LJIIIIZZ.iterator();
                while (true) {
                    transitionSharedViewId = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Function2 next = it.next();
                    AnchorV4Param defaultPageParams = productDetailActivity.getDefaultPageParams();
                    if (defaultPageParams != null && (nativeParams2 = defaultPageParams.getNativeParams()) != null) {
                        fractionListenerId = nativeParams2.getFractionListenerId();
                    } else {
                        fractionListenerId = null;
                    }
                    C333930CwG c333930CwG = productDetailActivity.e;
                    if (c333930CwG != null && (interfaceC333960CwJ = c333930CwG.LIZJ) != null) {
                        transitionSharedViewId = interfaceC333960CwJ.LIZLLL();
                    }
                    next.invoke(fractionListenerId, transitionSharedViewId);
                }
                C333990CwM c333990CwM = productDetailActivity.l;
                AnchorV4Param defaultPageParams2 = productDetailActivity.getDefaultPageParams();
                if (defaultPageParams2 != null) {
                    nativeParams = defaultPageParams2.getNativeParams();
                } else {
                    nativeParams = null;
                }
                c333990CwM.getClass();
                if (nativeParams != null) {
                    ECSceneTransitionData sceneTransitionData2 = nativeParams.getSceneTransitionData();
                    if (sceneTransitionData2 != null) {
                        transitionSharedViewId = sceneTransitionData2.getTransitionSharedViewId();
                    }
                    if (transitionSharedViewId != null && sceneTransitionData2.getTransitionName() == null && C303640BoV.LIZ(c333990CwM.LIZJ, c333990CwM.LIZIZ, c333990CwM.LIZLLL, c333990CwM.LJ, c333990CwM.LJFF, c333990CwM.LJI)) {
                        try {
                            C303640BoV.LIZLLL(c333990CwM.LIZ, c333990CwM.LIZJ, c333990CwM.LIZIZ, c333990CwM.LIZLLL, c333990CwM.LJ, c333990CwM.LJFF, c333990CwM.LJI);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.con19.pdt", "hexi", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            c333990CwM.LIZ.finish();
                            return;
                        }
                        return;
                    }
                    if (nativeParams != null && (sceneTransitionData = nativeParams.getSceneTransitionData()) != null && sceneTransitionData.getTransitionSharedViewId() != null && sceneTransitionData.getTransitionName() != null) {
                        c333990CwM.LIZ.finishAfterTransition();
                        return;
                    }
                }
                productDetailActivity.finish();
            }

            @Override // X.InterfaceC333710Cvu
            public final void LIZ(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                IPageStateListenerHelper iPageStateListenerHelper = this.LIZ.i;
                if (iPageStateListenerHelper != null) {
                    iPageStateListenerHelper.onPageScroll(i);
                }
                String strW3 = this.LIZ.W3();
                if (strW3 != null) {
                    ECAnchorV3Service.LIZ.getClass();
                    Iterator<Function2<String, Integer, Unit>> it = ECAnchorV3Service.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(strW3, Integer.valueOf(i));
                    }
                }
            }
        });
    }
}
