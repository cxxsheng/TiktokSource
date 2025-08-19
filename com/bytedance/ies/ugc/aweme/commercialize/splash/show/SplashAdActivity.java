package com.bytedance.ies.ugc.aweme.commercialize.splash.show;

import X.AbstractC21379218ep;
import X.C1259490ils;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1553270qPi;
import X.C1565020qif;
import X.C18NI;
import X.C18TQ;
import X.C18U7;
import X.C18UD;
import X.C18WU;
import X.C18YD;
import X.C18ZD;
import X.C18ZQ;
import X.C18ZT;
import X.C197100ic;
import X.C19909912oQ;
import X.C215293197g;
import X.InterfaceC1569450qpo;
import X.InterfaceC21347218Zf;
import X.InterfaceC21378918em;
import X.InterfaceC942810aX6;
import Y.ACListenerS69S1100000_11;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.InflateException;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.GeolocationPermissions;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.RemoveSplashAdBridgeCreateAB;
import com.bytedance.ies.ugc.aweme.commercialize.splash.depend.ISplashAdDepend;
import com.bytedance.ies.ugc.aweme.commercialize.splash.log.SplashAdClickMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ad.splash.monitor.NormalSplashAdBootMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.crash.CommercializeCrashDataManagerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.MaskAnimationView;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdActivity extends AbsActivity implements InterfaceC942810aX6, C18ZQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final TransmitHandler a;
    public ViewGroup b;
    public int c;
    public InterfaceC21378918em d;
    public MaskAnimationView e;
    public ViewGroup f;
    public boolean g;
    public int h;
    public String i;
    public final ReadWriteProperty j;
    public InterfaceC1569450qpo k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7650m;
    public final SplashAdClickMonitor n;
    public final Lazy o;

    @Override // X.InterfaceC942810aX6
    public final void g1() {
    }

    @Override // X.C18ZQ
    public final void LLZZJLIL() {
        if (C19909912oQ.LIZIZ) {
            C19909912oQ.LJIIL = System.currentTimeMillis();
        }
    }

    public final ViewGroup W3() {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        CommercializeCrashDataManagerServiceImpl.LIZIZ().onPagePause("splash");
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SplashAdActivity.class, "splashAdType", "getSplashAdType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        p = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public SplashAdActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SplashAdActivity_<init>_mHandler");
        this.a = transmitHandler;
        this.c = 1;
        this.h = -1;
        this.j = Delegates.INSTANCE.notNull();
        this.n = new SplashAdClickMonitor();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(64));
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        SplashAdLogger.SHOW.i("SplashAdActivity", "onDestroy");
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        super.onDestroy();
        CommercializeCrashDataManagerServiceImpl.LIZIZ().unRegisterPage("splash");
        this.k = null;
        SplashAdServices.getSplashServiceV2().LJFF();
        this.n.LIZIZ();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.sho41.spl30", "com_bytedance_ies_ugc_aweme_commercialize_splash_show_SplashAdActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.com1.spl.sho41.spl30", "com_bytedance_ies_ugc_aweme_commercialize_splash_show_SplashAdActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        CommercializeCrashDataManagerServiceImpl.LIZIZ().onPageResume("splash");
        C215293197g.LIZIZ.LJJIIJ().c3();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (this.b != null) {
                int childCount = W3().getChildCount();
                int i = 0;
                while (true) {
                    if (i < childCount) {
                        if (Intrinsics.areEqual("id_normal_splash_view", W3().getChildAt(i).getTag())) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        CrashlyticsWrapper.log("SplashAdActivity", "normal splash view has not add in root");
                        break;
                    }
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // android.app.Activity
    public final void finish() {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        SplashAdLogger.SHOW.i("SplashAdActivity", "real finish");
        Window window = getWindow();
        View viewFindFocus = null;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
        }
        if (viewFindFocus != null) {
            try {
                Object systemService = getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).hideSoftInputFromWindow(viewFindFocus.getWindowToken(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.sho41.spl30", "hikboa", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            viewFindFocus.clearFocus();
        }
        C1259490ils.LIZ.getClass();
        C1259490ils.LIZIZ = false;
        if (C1259490ils.LIZJ) {
            if (C197100ic.LIZ) {
                C1259490ils.LIZJ = false;
            } else {
                Boolean bool = Boolean.FALSE;
                Intrinsics.checkNotNullParameter(bool, "<set-?>");
                C1259490ils.LIZLLL = bool;
            }
            synchronized (C1259490ils.LIZLLL) {
                Object obj = C1259490ils.LIZLLL;
                if ((obj instanceof Object) && obj != null) {
                    obj.notifyAll();
                }
            }
        }
        super.finish();
        int i = this.h;
        if (i != 3) {
            if (i != 4) {
                overridePendingTransition(0, 0);
            } else {
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        } else {
            overridePendingTransition(R.anim.slide_in_bottom, R.anim.slide_out_top);
        }
        if (this.f7650m) {
            str = FreeSpaceBox.TYPE;
        } else if (this.h != -1) {
            str = "click";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        SplashAdServices.getSplashServiceV2().LJI(str);
        this.n.LIZIZ();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // X.C18ZQ
    public final void LLIIIL(InterfaceC21347218Zf interfaceC21347218Zf) {
        boolean z;
        SplashAdLogger.SHOW.d("SplashAdActivity", "finish by onSplashAdEnd");
        if (interfaceC21347218Zf != null) {
            z = ((C18ZT) interfaceC21347218Zf).LIZIZ;
        } else {
            z = false;
        }
        this.f7650m = z;
        finish();
        if (interfaceC21347218Zf != null && ((C18ZT) interfaceC21347218Zf).LIZ == 1) {
            overridePendingTransition(0, R.anim.__res_0x7f0102e1);
        }
        if (C19909912oQ.LIZIZ) {
            C19909912oQ.LJIIIIZZ = 4;
            C19909912oQ.LJIIIZ = System.currentTimeMillis();
        }
    }

    @Override // X.C18ZQ
    public final void Y2(C18YD c18yd) {
        String str;
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin;
        if (c18yd != null && (str = c18yd.l) != null && StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://goods/store", false, 2, null) && (iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false)) != null) {
            String str2 = c18yd.l;
            Intrinsics.checkNotNullExpressionValue(str2, "getOpenUrl(...)");
            iCommerceServiceCreateICommerceServicebyMonsterPlugin.preloadShopFromAD(str2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - SplashAdServices.LJ().LJIIJ();
        if (c18yd != null) {
            ISplashAdDepend iSplashAdDependLJ = SplashAdServices.LJ();
            long j = c18yd.k;
            String logExtra = c18yd.getLogExtra();
            Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
            iSplashAdDependLJ.LJIILIIL(this, logExtra, j, jCurrentTimeMillis);
        }
        int iIntValue = ((Number) this.j.getValue(this, p[0])).intValue();
        if (C19909912oQ.LIZ) {
            C19909912oQ.LIZIZ = true;
            C19909912oQ.LIZJ = 1;
            C19909912oQ.LIZLLL = iIntValue;
            C19909912oQ.LJ = System.currentTimeMillis();
        }
        C18U7 c18u7 = NormalSplashAdBootMonitor.LIZ;
        c18u7.LIZJ(SystemClock.uptimeMillis(), "splash_first_render_duration");
        c18u7.LIZ(SystemClock.uptimeMillis(), "splash_show_dutation");
        SplashAdServices.getSplashServiceV2().LIZJ();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            if (z && C19909912oQ.LIZIZ) {
                C19909912oQ.LJII = System.currentTimeMillis();
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        if (!z || !C19909912oQ.LIZIZ) {
            return;
        }
        C19909912oQ.LJII = System.currentTimeMillis();
    }

    /* JADX WARN: Type inference failed for: r0v42, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v77, types: [T, kotlin.Unit] */
    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int iLJFF;
        InterfaceC21378918em interfaceC21378918em;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        String name = SplashAdActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        splashAdLogger.i("SplashAdActivity", "onCreate");
        SplashAdServices.getSplashServiceV2().LIZ();
        if (C19909912oQ.LIZ) {
            C19909912oQ.LJI = System.currentTimeMillis();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            SplashAdServices.LJ().LJII();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        CommercializeCrashDataManagerServiceImpl.LIZIZ().registerPage("splash", new AbstractC21379218ep() { // from class: X.18el
            @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder
            public final void LIZ(int i, Object obj) {
                if (obj != null && (obj instanceof InterfaceC1569450qpo) && i == 1) {
                    InterfaceC1569450qpo interfaceC1569450qpo = (InterfaceC1569450qpo) obj;
                    this.LIZIZ.LIZIZ = interfaceC1569450qpo.getId();
                    this.LIZIZ.LIZJ = interfaceC1569450qpo.getLogExtra();
                    this.LIZIZ.LIZLLL = true;
                }
            }
        });
        CommercializeCrashDataManagerServiceImpl.LIZIZ().onPageResume("splash");
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0166);
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                getWindow().setAttributes(attributes);
            }
            C18UD c18udLJIJJ = SplashAdServices.getSplashServiceV2().LJIJJ();
            if (c18udLJIJJ == null) {
                splashAdLogger.i("SplashAdActivity", "onCreate finish by splashAdManager == null");
                finish();
                return;
            }
            View viewFindViewById = findViewById(R.id.ys8);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewFindViewById;
            Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
            this.b = viewGroup;
            this.f = (ViewGroup) findViewById(R.id.ysy);
            this.e = (MaskAnimationView) findViewById(R.id.ysx);
            int statusBarHeight = StatusBarUtils.getStatusBarHeight(this);
            ViewGroup viewGroup2 = this.f;
            String str = null;
            if (viewGroup2 != null) {
                layoutParams = viewGroup2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = statusBarHeight;
            }
            ViewGroup viewGroup3 = this.f;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams);
            }
            MaskAnimationView maskAnimationView = this.e;
            if (maskAnimationView != null) {
                layoutParams2 = maskAnimationView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = statusBarHeight;
            }
            MaskAnimationView maskAnimationView2 = this.e;
            if (maskAnimationView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(maskAnimationView2, layoutParams2);
            }
            C18WU c18wuLIZLLL = c18udLJIJJ.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(c18wuLIZLLL, "getSplashAdNative(...)");
            c18wuLIZLLL.a = this;
            this.k = c18udLJIJJ.LJ();
            C18ZD c18zdLIZ = c18wuLIZLLL.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            InterfaceC1569450qpo interfaceC1569450qpo = this.k;
            if (interfaceC1569450qpo != null) {
                iLJFF = interfaceC1569450qpo.LJFF();
            } else {
                iLJFF = 0;
            }
            this.j.setValue(this, p[0], Integer.valueOf(iLJFF));
            CommercializeCrashDataManagerServiceImpl.LIZIZ().onSelected(this.k);
            InterfaceC1569450qpo interfaceC1569450qpo2 = this.k;
            if (interfaceC1569450qpo2 != null) {
                boolean booleanExtra = getIntent().getBooleanExtra("is_from_cold_start", false);
                boolean booleanExtra2 = getIntent().getBooleanExtra("is_from_realtime", false);
                SplashAdClickMonitor splashAdClickMonitor = this.n;
                C18NI c18niLIZIZ = C18TQ.LIZIZ(interfaceC1569450qpo2, booleanExtra, booleanExtra2);
                splashAdClickMonitor.getClass();
                if (SplashAdClickMonitor.LIZJ()) {
                    SplashAdLogger.COMMON.i("splash_ad_click_tracer", "start");
                    splashAdClickMonitor.LIZJ = c18niLIZIZ;
                    C1565020qif.LIZJ(splashAdClickMonitor.LJIIIIZZ);
                }
                String webUrl = interfaceC1569450qpo2.getWebUrl();
                if (webUrl == null) {
                    webUrl = "";
                }
                this.i = webUrl;
                if (webUrl.length() > 0) {
                    if (interfaceC1569450qpo2.LJIIIIZZ()) {
                        this.d = C1553270qPi.LIZ(this, R.id.ysy, this.k);
                    } else {
                        interfaceC1569450qpo2.LJIIJJI();
                    }
                    if (!((Boolean) RemoveSplashAdBridgeCreateAB.LIZ.getValue()).booleanValue()) {
                        Task.callInBackground(new Callable() { // from class: X.18OY
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                SplashAdServices.LJ().LIZIZ();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    if (interfaceC1569450qpo2.LJIJJLI() == 1 && (interfaceC21378918em = this.d) != null) {
                        String str2 = this.i;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("url");
                        } else {
                            str = str2;
                        }
                        interfaceC21378918em.load(str);
                    }
                }
            }
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                CallResult callResult2 = callScope2.getCallResult();
                if (c18zdLIZ != null) {
                    c18zdLIZ.setTag("id_normal_splash_view");
                    ViewUtils.LJIIL(this);
                    if (this.c == 0) {
                        W3().addView(c18zdLIZ, 0);
                    } else {
                        W3().addView(c18zdLIZ);
                    }
                    CrashlyticsWrapper.log("SplashAdActivity", "SplashAdActivity normal ad show");
                } else {
                    CrashlyticsWrapper.log("SplashAdActivity", "normal splash view has not add in root");
                    finish();
                    overridePendingTransition(0, 0);
                }
                C1259490ils.LIZ.getClass();
                C1259490ils.LIZIZ = true;
                CrashlyticsWrapper.log("SplashAdActivity", "douyin normal splash view init finish");
                callResult2.value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
        } catch (InflateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.sho41.spl30", "com_bytedance_ies_ugc_aweme_commercialize_splash_show_SplashAdActivity__onCreate$___twin___", "android/view/InflateException", ProfileManager.VERSION);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.toString());
                TerminalMonitor.monitorCommonLog("splash_set_content_view", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.sho41.spl30", "com_bytedance_ies_ugc_aweme_commercialize_splash_show_SplashAdActivity__onCreate$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
            SplashAdLogger.SHOW.i("SplashAdActivity", "finish by onCreate InflateException");
            finish();
        }
    }

    public final void X3(String str, GeolocationPermissions.Callback callback) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.__res_0x7f1135f6);
        builder.setMessage(getString(R.string.__res_0x7f1135f5, str));
        ACListenerS69S1100000_11 aCListenerS69S1100000_11 = new ACListenerS69S1100000_11(callback, str, 1);
        builder.setNegativeButton(R.string.__res_0x7f1135f4, aCListenerS69S1100000_11);
        builder.setPositiveButton(R.string.__res_0x7f1135f3, aCListenerS69S1100000_11);
        builder.setCancelable(false);
        builder.show();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SplashAdActivity.class.getName(), null);
        }
        if (this.g) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i == 4) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x017e  */
    @Override // X.C18ZQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n3(final android.view.View r21, X.C18YM r22) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.show.SplashAdActivity.n3(android.view.View, X.18YM):void");
    }
}
