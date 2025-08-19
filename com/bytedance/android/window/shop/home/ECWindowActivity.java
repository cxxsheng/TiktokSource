package com.bytedance.android.window.shop.home;

import X.AbstractC1633080sUR;
import X.AbstractC281970Aue;
import X.ActivityC612480NtT;
import X.C08O3;
import X.C0D25;
import X.C0DTW;
import X.C0NMK;
import X.C0O0W;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1G3B;
import X.C282010Aui;
import X.C605410Ni4;
import X.C606040Nj5;
import X.C608470Nn0;
import X.C609560Nol;
import X.C609610Noq;
import X.C609940NpN;
import X.C609950NpO;
import X.C609960NpP;
import X.C611020Nr7;
import Y.ACallableS401S0100000_14;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmSDKWrapper;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.IECPendantStateListener;
import com.bytedance.android.ec.common.api.IECPendantStateService;
import com.bytedance.android.ec.core.imagex.ImageCallerContextRegistry;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.dynamicview.common.WindowDynamicViewCache;
import com.bytedance.android.ec.window.base.shop.PrefetchScene;
import com.bytedance.android.ec.window.base.shop.WindowPrefetchJobKey;
import com.bytedance.android.shopping.api.host.IECLightMissionService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.window.shop.WindowLaunchTask;
import com.bytedance.android.window.shop.home.module.ECWindowRootModule;
import com.bytedance.android.window.shop.home.tab.WindowTabFragmentBase;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.commerce.base.viewmodel.ViewModelLazy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowActivity extends ActivityC612480NtT implements QViewModelOwner {
    public static final /* synthetic */ int j = 0;
    public final IEShoppingHostService c;
    public final Lazy d;
    public long e;
    public final ViewModelLazy f;
    public ImmersionBar g;
    public long h;
    public Object i;

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    static {
        BtmSDKWrapper.INSTANCE.registerPageClass(ECWindowActivity.class, "a1.b7635", true);
    }

    public final QUIManager X3() {
        return (QUIManager) this.d.getValue();
    }

    public final ECWindowViewModel Y3() {
        return (ECWindowViewModel) this.f.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        if (this.g == null) {
            this.g = ImmersionBar.with(this);
        }
        ImmersionBar immersionBar = this.g;
        if (immersionBar != null) {
            immersionBar.statusBarDarkFont(true);
            immersionBar.init();
        }
    }

    public ECWindowActivity() {
        super(0);
        this.c = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(457));
        this.f = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ECWindowViewModel.class), new ALambdaS845S0100000_14((FragmentActivity) this, 627), new ALambdaS845S0100000_14(this, 628));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        Function1<? super AbstractC281970Aue, Boolean> function1 = Y3().Q;
        if (function1 != null) {
            if (function1.invoke(C282010Aui.LIZIZ).booleanValue()) {
                return;
            }
        } else {
            C611020Nr7 c611020Nr7 = Y3().a;
            if (!((ArrayList) c611020Nr7.LIZ).isEmpty()) {
                ((Runnable) ((ArrayList) c611020Nr7.LIZ).remove(0)).run();
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // X.ActivityC612480NtT, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.wi.sho1.hom.ECWindowActivity", "com_bytedance_android_window_shop_home_ECWindowActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.wi.sho1.hom.ECWindowActivity", "com_bytedance_android_window_shop_home_ECWindowActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
        if (TextUtils.isEmpty(Y3().i.getBackUrl())) {
            if (isTaskRoot()) {
                ECRouterService.INSTANCE.openMainPage(this);
            }
        } else {
            ECRouterService.INSTANCE.onFinish(this);
        }
        C0DTW.LIZJ("stay_page", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(this.e / 1000))), Y3().L);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        IECPendantStateListener pendantStateListener;
        super.onPause();
        ECWindowViewModel eCWindowViewModelY3 = Y3();
        PageFinder pageFinderVia = PageFinder.via(X3().rootView());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCWindowViewModelY3.doAnyEventActionWithBtm("a1.b7635.c0.d0", pageFinderVia, "stay_store_page", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.h))), new Pair[0]);
        IECPendantStateService iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class);
        if (iECPendantStateService != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            pendantStateListener.onHide(Y3().i.getAuthorId(), this, "window");
        }
        this.e += SystemClock.elapsedRealtime() - this.h;
        this.h = SystemClock.elapsedRealtime();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        IECPendantStateListener pendantStateListener;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (C0O0W.LIZ) {
            C0O0W.LIZ(this, true, null);
        }
        this.h = SystemClock.elapsedRealtime();
        Y3().N.getClass();
        IECPendantStateService iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class);
        if (iECPendantStateService != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            pendantStateListener.onShow(Y3().i.getAuthorId(), this, "window");
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() throws JSONException {
        IECPendantStateListener pendantStateListener;
        List<String> list;
        super.onDestroy();
        C0O0W.LIZIZ(this);
        C0DTW.LIZJ("landing_page", "button", null, Y3().L);
        X3().unbind(ECWindowRootModule.class);
        ImmersionBar immersionBar = this.g;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
        IECLightMissionService iECLightMissionService = this.c.getIECLightMissionService();
        if (iECLightMissionService != null) {
            iECLightMissionService.removeObserver(this, this.i);
        }
        this.i = null;
        C609960NpP.LIZJ(Y3().i.getLifecycleMonitorId());
        if (C606040Nj5.LIZIZ.size() > 0) {
            ((ArrayList) C606040Nj5.LIZ).add(C606040Nj5.LIZIZ);
        }
        List<List<String>> list2 = C606040Nj5.LIZ;
        ArrayList arrayList = (ArrayList) list2;
        if (arrayList.size() > 0 && C606040Nj5.LIZIZ.size() > 0) {
            arrayList.remove(arrayList.size() - 1);
        }
        if (arrayList.size() > 0 && (list = (List) CollectionsKt___CollectionsKt.getOrNull(list2, arrayList.size() - 1)) != null) {
            C606040Nj5.LIZIZ = list;
        }
        ImageCallerContextRegistry.LIZJ(this);
        PrefetchScene scene = PrefetchScene.WINDOW;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap<WindowPrefetchJobKey<?>, AbstractC1633080sUR<?>> concurrentHashMap = C609610Noq.LIZ.get(scene);
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        C609950NpO.LIZ.clear();
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDestroy]entranceInfo:");
        sb.append(Y3().K);
        eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onDestroy]secAuthorId:");
        sb2.append(Y3().i.getSecAuthorId());
        eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb2));
        IECPendantStateService iECPendantStateService = (IECPendantStateService) ECSdk.INSTANCE.getService(IECPendantStateService.class);
        if (iECPendantStateService != null && (pendantStateListener = iECPendantStateService.getPendantStateListener("XiguaPendant")) != null) {
            pendantStateListener.onDestroy(Y3().i.getAuthorId(), this, "window");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            IECLightMissionService iECLightMissionService = this.c.getIECLightMissionService();
            if (iECLightMissionService != null) {
                iECLightMissionService.dispatchShopPageTouchEvent(ev, this.i);
            }
            return super.dispatchTouchEvent(ev);
        }
        Intrinsics.checkNotNullParameter(ev, "ev");
        IECLightMissionService iECLightMissionService2 = this.c.getIECLightMissionService();
        if (iECLightMissionService2 != null) {
            iECLightMissionService2.dispatchShopPageTouchEvent(ev, this.i);
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        OperateMonitor.LIZJ(ev);
        return zDispatchTouchEvent;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String queryParameter;
        Serializable serializableExtra;
        ECWindowParam eCWindowParam;
        JSONObject jSONObjectOrNull;
        String strOptString;
        View view$default;
        Object value;
        Object value2;
        Uri data;
        String name = ECWindowActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01012a, R.anim.__res_0x7f010130);
        C0D25.LIZ.getClass();
        C0D25.LIZ(this);
        C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
        if (((Boolean) WindowConstDef.LJI.getValue()).booleanValue()) {
            InflateTransaction inflateTransactionAsyncInflate = W3().asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0f15, ((Number) WindowConstDef.LJIIJJI.getValue()).intValue(), "ec_window_layout_hybrid_list");
            inflateTransactionAsyncInflate.commit();
        }
        for (int i = 1; i < 3; i++) {
            InflateTransaction inflateTransactionAsyncInflate2 = W3().asyncInflate();
            inflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0f13, 2, "ec_window_layout_holder_product_single");
            inflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0f0e, 3, "ec_shop_layout_holder_shopwindow_product");
            inflateTransactionAsyncInflate2.commit();
        }
        getLifecycle().addObserver(WindowDynamicViewCache.a);
        Y3().nl1(new ALambdaS845S0100000_14(this, 623));
        super.onCreate(bundle);
        BtmSDKWrapper btmSDKWrapper = BtmSDKWrapper.INSTANCE;
        Intent intent = getIntent();
        Object lifeCycleObserver = null;
        if (intent != null && (data = intent.getData()) != null) {
            queryParameter = data.getQueryParameter("source_btm_token");
        } else {
            queryParameter = null;
        }
        btmSDKWrapper.registerBtmPageOnCreate(this, "a1.b7635", queryParameter);
        ImageCallerContextRegistry.LIZIZ(this, Y3().bl1());
        Intent intent2 = getIntent();
        if (intent2 != null) {
            serializableExtra = intent2.getSerializableExtra("shop_param");
        } else {
            serializableExtra = null;
        }
        if (serializableExtra instanceof ECWindowParam) {
            eCWindowParam = (ECWindowParam) serializableExtra;
        } else {
            eCWindowParam = null;
        }
        if (eCWindowParam != null) {
            C609560Nol c609560NolLIZ = C609960NpP.LIZ(eCWindowParam.getLifecycleMonitorId());
            if (c609560NolLIZ != null) {
                c609560NolLIZ.LJIIIZ(this, eCWindowParam);
            }
            Y3().hl1(eCWindowParam, getIntent().getData(), C608470Nn0.LIZLLL(this));
            C1G3B<?> c1g3bFl1 = Y3().fl1();
            if (c1g3bFl1 != null) {
                c1g3bFl1.LIZIZ(WindowLaunchTask.LIZIZ, Unit.INSTANCE);
            }
            Y3().appendEventParams(TuplesKt.to("icon_page", "101"));
            Y3().ll1();
            if (((Boolean) WindowConstDef.LJIIJ.getValue()).booleanValue()) {
                view$default = PluginResourcesKt.inflate(this, R.layout.__res_0x7f0d0c54, null, false);
            } else {
                view$default = IAsyncInflater.DefaultImpls.getView$default(W3(), R.layout.__res_0x7f0d0c54, null, false, 6, null);
            }
            C0NMK.LIZ(X3(), new ECWindowRootModule(view$default, new ALambdaS845S0100000_14(this, 624), false, false), this, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, X3().rootView());
            if (!((Boolean) WindowConstDef.LJIIIZ.getValue()).booleanValue()) {
                Single.fromCallable(new ACallableS401S0100000_14(this, 7)).subscribeOn(Schedulers.io()).subscribe();
                ECWindowViewModel eCWindowViewModelY3 = Y3();
                List list = eCWindowViewModelY3.s.LIZIZ(TextView.class, new ALambdaS845S0100000_14(this, 626));
                Intrinsics.checkNotNullParameter(list, "list");
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    eCWindowViewModelY3.add((Disposable) it.next());
                }
                List list2 = eCWindowViewModelY3.s.LIZIZ(C08O3.class, new ALambdaS845S0100000_14(this, 625));
                Intrinsics.checkNotNullParameter(list2, "list");
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    eCWindowViewModelY3.add((Disposable) it2.next());
                }
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("window_opt_fragment_pre_create", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("window_opt_fragment_pre_create", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("window_opt_fragment_pre_create", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    ECWindowViewModel eCWindowViewModelY32 = Y3();
                    CopyOnWriteArrayList<WindowTabFragmentBase> copyOnWriteArrayList = C609950NpO.LIZ;
                    C609950NpO.LIZ.add(C609940NpN.LIZ(100, "0", "", eCWindowViewModelY32.i.getLifecycleMonitorId(), true));
                }
            }
            X3().bind(ECWindowRootModule.class, null);
        }
        Y3().i.setBtmPageId(BtmSDK.INSTANCE.getPageId(PageFinder.via(this)));
        IECLightMissionService iECLightMissionService = this.c.getIECLightMissionService();
        if (iECLightMissionService != null) {
            lifeCycleObserver = iECLightMissionService.getLifeCycleObserver(this);
        }
        this.i = lifeCycleObserver;
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCreate]entranceInfo:");
        sb.append(Y3().K);
        eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onCreate]secAuthorId:");
        sb2.append(Y3().i.getSecAuthorId());
        eCALogService.logINFO("WINDOW", StringBuilderCache.release(sb2));
        Map params = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("author_id", Y3().i.getAuthorId()));
        String bcm = Y3().i.getBcm();
        if (bcm != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(bcm)) != null && (strOptString = jSONObjectOrNull.optString("bcm_share_id")) != null) {
            params.put("bcm_share_id", strOptString);
        }
        View view = X3().rootView();
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        BcmParams bcmParams = new BcmParams();
        for (Map.Entry entry : params.entrySet()) {
            bcmParams.put((String) entry.getKey(), entry.getValue());
        }
        BcmSDK.setPageParams(PageFinder.via(view), "page_show", bcmParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ECWindowActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
