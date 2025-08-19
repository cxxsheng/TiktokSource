package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1281390jLC;
import X.C1482405kR;
import X.C2222001Br9;
import X.C332601Ar;
import X.C342801Ep;
import X.C468560IIx;
import X.C793202wZ;
import X.InterfaceC2221041Bpb;
import X.RunnableC2221891Bqy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS78S1100000_47;
import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import Y.AUListenerS209S0200000_2;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.titlebar.DuxButtonTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ab.DiskDeepCleanUINewMBFormatOpt;
import com.ss.android.ugc.aweme.setting.ab.DraftPluginLoadOpt;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.widget.StorageCleaningDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.clientreport.data.Config;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS69S0100100_48;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes43.dex */
public final class DiskDeepCleanActivity extends C0XE4 implements View.OnClickListener {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public RunnableC2221891Bqy C1;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public double H0;
    public boolean H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12285J;
    public final Lazy K;
    public final Lazy L;
    public double L0;
    public IFileCacheManagerService L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f12286O;
    public final Lazy P;
    public boolean P0;
    public final TransmitHandler P1;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public int T1;
    public final Lazy U;
    public final Lazy V;
    public boolean V0;
    public int V1;
    public StorageCleaningDialog W;

    /* renamed from: X, reason: collision with root package name */
    public CircleLoadingDialog f12287X;

    /* renamed from: Y, reason: collision with root package name */
    public ValueAnimator f12288Y;
    public double Z;
    public boolean b1;
    public boolean g1;
    public boolean p1;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12290t;
    public final Lazy u;
    public boolean u1;
    public final Lazy v;
    public boolean v1;
    public final Lazy w;
    public final Lazy x;
    public boolean x1;
    public final Lazy y;
    public String y1;
    public final Lazy z;
    public Map<Integer, View> a = new LinkedHashMap();
    public final String b = "disk-deep";
    public final String c = "%.1fMB";
    public final String d = "enter_from";
    public final String e = "all";
    public final String f = BuiltinFetcher.BUILTIN_DIR;
    public final String g = "CACHE";
    public final String h = "RESOURCE";
    public final String i = "DEEPCLEAN";
    public final String j = "OFFLINE";
    public final long k = 300;
    public final long l = 1024;

    /* renamed from: m, reason: collision with root package name */
    public final long f12289m = Config.DEFAULT_MAX_FILE_LENGTH;
    public final double n = 0.01d;
    public final int o = 100;
    public final float p = 0.5f;
    public final int q = 30;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3269;
    }

    public final View d4() {
        return (View) this.L.getValue();
    }

    public final View h4() {
        return (View) this.M.getValue();
    }

    public final DmtTextView j4() {
        return (DmtTextView) this.N.getValue();
    }

    public final DmtTextView k4() {
        return (DmtTextView) this.f12286O.getValue();
    }

    public final TextView l4() {
        return (TextView) this.f12290t.getValue();
    }

    public final TextView n4() {
        return (TextView) this.G.getValue();
    }

    public final DuxButton o4() {
        return (DuxButton) this.x.getValue();
    }

    @Override // X.C0XE4
    public final void onBackBtnClick() {
        if (C342801Ep.LIZ && this.H1) {
            return;
        }
        super.onBackBtnClick();
    }

    public final TextView q4() {
        return (TextView) this.w.getValue();
    }

    public final DuxButton r4() {
        return (DuxButton) this.A.getValue();
    }

    public final TextView t4() {
        return (TextView) this.f12285J.getValue();
    }

    public final boolean B4() {
        StorageCleaningDialog storageCleaningDialog;
        if (this.V0 || ((storageCleaningDialog = this.W) != null && storageCleaningDialog.isShowing())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ImmersionBar.with(this).destroy();
        super.onDestroy();
        IChatStorageService.LIZ.getClass();
        C1482405kR.LIZ().LJ();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.__res_0x7f06011f);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public static void H4() {
        C2222001Br9 c2222001Br9 = C2222001Br9.LIZ;
        C468560IIx c468560IIx = C468560IIx.LIZ;
        c2222001Br9.getClass();
        Intrinsics.checkNotNullParameter(c468560IIx, "<set-?>");
        C2222001Br9.LIZIZ = c468560IIx;
        C2222001Br9.LIZJ = 0.0d;
        C2222001Br9.LIZLLL = 0.0d;
        C2222001Br9.LJ = 0.0d;
        C2222001Br9.LJFF = 0.0d;
        C2222001Br9.LJI = 0.0d;
        C2222001Br9.LJII = 0.0d;
        C2222001Br9.LJIIIIZZ = 0.0d;
        C2222001Br9.LJIIJ = 0.0d;
        C2222001Br9.LJIIIZ = 0;
        C2222001Br9.LJIIJJI = 0.0d;
        C2222001Br9.LJIIL = 0.0d;
        C2222001Br9.LJIILIIL = 1.0d;
    }

    public final void F4() {
        if (!C332601Ar.LIZ) {
            return;
        }
        DuxToast.showText(this, "清理结束，5秒内重启应用");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiskDeepCleanActivity_reboot");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0jGI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a.getApplication(), Intent.makeRestartActivityTask(HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(this.a).getComponent()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_runtimeExit(Runtime.getRuntime(), 0);
            }
        }, 5000L);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (((View) this.R.getValue()).getVisibility() == 8) {
            StorageCleaningDialog storageCleaningDialog = this.W;
            if (storageCleaningDialog != null && storageCleaningDialog.isShowing()) {
                return;
            }
            if (C342801Ep.LIZ && this.H1) {
                return;
            }
            finish();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.DiskDeepCleanActivity", "com_ss_android_ugc_aweme_setting_ui_DiskDeepCleanActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.DiskDeepCleanActivity", "com_ss_android_ugc_aweme_setting_ui_DiskDeepCleanActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void hideLoading() {
        if (this.Q.getValue() != null) {
            ((DoubleColorBallAnimationView) this.R.getValue()).setVisibility(8);
            ((View) this.Q.getValue()).setVisibility(8);
            ((View) this.Q.getValue()).requestLayout();
            ((View) this.s.getValue()).setVisibility(0);
            k4().setVisibility(0);
            this.T1 = 101;
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (AppContextManager.INSTANCE.getAppId() != 1128 && ((Boolean) DraftPluginLoadOpt.LIZ.getValue()).booleanValue()) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.setSnapshot(new C1281390jLC("deep_clean", "", "深度清理"));
            asyncServiceAsyncSpi.execute(new ALambdaS69S0100100_48(this, jCurrentTimeMillis, 5));
            return;
        }
        w4();
    }

    public final void Y3() {
        if (C342801Ep.LIZ) {
            if (this.f12287X == null) {
                this.f12287X = new CircleLoadingDialog(this, null);
            }
            CircleLoadingDialog circleLoadingDialog = this.f12287X;
            if (circleLoadingDialog != null) {
                CharSequence text = getText(R.string.__res_0x7f117f09);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                circleLoadingDialog.LIZIZ(text);
            }
            CircleLoadingDialog circleLoadingDialog2 = this.f12287X;
            if (circleLoadingDialog2 != null) {
                circleLoadingDialog2.LIZJ(0);
            }
            CircleLoadingDialog circleLoadingDialog3 = this.f12287X;
            if (circleLoadingDialog3 != null) {
                circleLoadingDialog3.setCancelVisible(false);
            }
            CircleLoadingDialog circleLoadingDialog4 = this.f12287X;
            if (circleLoadingDialog4 != null) {
                circleLoadingDialog4.setAllowOutsideClick(false);
            }
            CircleLoadingDialog circleLoadingDialog5 = this.f12287X;
            if (circleLoadingDialog5 != null) {
                circleLoadingDialog5.LIZLLL();
            }
            this.H1 = true;
        } else {
            if (this.W == null) {
                StorageCleaningDialog storageCleaningDialog = new StorageCleaningDialog(this);
                storageCleaningDialog.setCancelable(false);
                this.W = storageCleaningDialog;
            }
            StorageCleaningDialog storageCleaningDialog2 = this.W;
            if (storageCleaningDialog2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(storageCleaningDialog2);
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(d4(), "alpha", 1.0f, this.p);
        this.f12288Y = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(this.k);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
        }
        ValueAnimator valueAnimator = this.f12288Y;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    public DiskDeepCleanActivity() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 231));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 228));
        this.f12290t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 211));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 210));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 223));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 221));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 219));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 222));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 220));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 224));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 214));
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 213));
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 212));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 209));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 218));
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 217));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 215));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 216));
        this.f12285J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 225));
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 230));
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 202));
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 203));
        this.N = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 204));
        this.f12286O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 205));
        this.P = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 207));
        this.Q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 227));
        this.R = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 226));
        this.S = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 206));
        this.T = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 229));
        this.U = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 208));
        this.V = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 201));
        this.P0 = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiskDeepCleanActivity_<init>_handler");
        this.P1 = transmitHandler;
        this.V1 = 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2222001Br9 E4() {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity.E4():X.1Br9");
    }

    public final void w4() {
        if (this.P0) {
            this.P0 = false;
            this.V0 = true;
            Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 86), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 87), 23), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 88), 23));
            return;
        }
        if (this.v1) {
            if (!B4() && this.v1) {
                this.v1 = false;
                Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 89), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 90), 23), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 91), 23));
                return;
            }
            return;
        }
        if (this.u1) {
            if (B4() || !this.u1) {
                return;
            }
            this.u1 = false;
            Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 95), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 96), 23), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 97), 23));
            return;
        }
        if (!this.x1 || B4() || !this.x1) {
            return;
        }
        this.x1 = false;
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 92), 12)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 93), 23), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 94), 23));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Z3(this, view);
        } else {
            OperateMonitor.onClick(view, DiskDeepCleanActivity.class.getName());
            Z3(this, view);
        }
    }

    public final void M4(final long j) {
        if (this.T1 > 100) {
            return;
        }
        j4().setText(getString(R.string.__res_0x7f117c44, Integer.valueOf(this.T1)));
        int i = this.T1;
        if (i < 100) {
            int i2 = i + 1;
            this.T1 = i2;
            TransmitHandler transmitHandler = this.P1;
            Runnable runnable = new Runnable() { // from class: X.1BrC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.M4(j);
                }
            };
            if (i2 >= this.V1) {
                j += 1000;
            }
            transmitHandler.postDelayed(runnable, j);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final double v4(String str) {
        long jLIZ;
        String module;
        List<InterfaceC2221041Bpb> storageList = StorageManagerService.LIZ().getStorageList();
        if (storageList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : storageList) {
                InterfaceC2221041Bpb interfaceC2221041Bpb = (InterfaceC2221041Bpb) obj;
                if (interfaceC2221041Bpb != null) {
                    module = interfaceC2221041Bpb.getModule();
                } else {
                    module = null;
                }
                if (Intrinsics.areEqual(str, module)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC2221041Bpb interfaceC2221041Bpb2 = (InterfaceC2221041Bpb) it.next();
                if (interfaceC2221041Bpb2 != null) {
                    jLIZ = interfaceC2221041Bpb2.LIZ();
                } else {
                    jLIZ = 0;
                }
                arrayList2.add(Double.valueOf(jLIZ / this.f12289m));
            }
            Double dValueOf = Double.valueOf(CollectionsKt___CollectionsKt.sumOfDouble(arrayList2));
            if (dValueOf != null) {
                return dValueOf.doubleValue();
            }
            return 0.0d;
        }
        return 0.0d;
    }

    public void com_ss_android_ugc_aweme_setting_ui_DiskDeepCleanActivity__onClick$___twin___(View view) {
        CharSequence text;
        String string;
        CharSequence text2;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        String str = "";
        if (id == R.id.s__res_0x7f0a0365) {
            if (this.p1) {
                return;
            }
            this.p1 = true;
            String str2 = this.e;
            TextView textViewL4 = l4();
            if (textViewL4 != null && (text2 = textViewL4.getText()) != null && (string2 = text2.toString()) != null) {
                str = string2;
            }
            J4(str2, str, R.string.__res_0x7f117c1f, new ALambdaS983S0100000_47(this, 11));
            return;
        }
        if (id == R.id.uk) {
            if (this.u1) {
                return;
            }
            this.u1 = true;
            if (C342801Ep.LIZ && C793202wZ.LIZ) {
                SmartRouter.buildRoute(this, "//aweme/offline/center").open();
                return;
            }
            return;
        }
        if (id == R.id.uh) {
            if (this.u1) {
                return;
            }
            this.u1 = true;
            if (C342801Ep.LIZ && C793202wZ.LIZ) {
                SmartRouter.buildRoute(this, "//aweme/offline/center").open();
                return;
            }
            String str3 = this.f;
            TextView textViewQ4 = q4();
            if (textViewQ4 != null && (text = textViewQ4.getText()) != null && (string = text.toString()) != null) {
                str = string;
            }
            J4(str3, str, R.string.__res_0x7f117c26, new ALambdaS983S0100000_47(this, 12));
            return;
        }
        if (id == R.id.tm) {
            if (this.v1) {
                return;
            }
            this.v1 = true;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://video/draft?enter_from=deep_clean_setting&enter_method=storage_clean_page");
            smartRouteBuildRoute.withAnimation(R.anim.__res_0x7f0102ad, R.anim.__res_0x7f0102ae);
            smartRouteBuildRoute.open();
            return;
        }
        if (id != R.id.ty || this.x1) {
            return;
        }
        this.x1 = true;
        IChatStorageService.LIZ.getClass();
        C1482405kR.LIZ().LJFF(this);
    }

    public final void X3(String str) {
        StorageCleaningDialog storageCleaningDialog;
        if (Intrinsics.areEqual(str, this.e)) {
            this.b1 = true;
        } else if (Intrinsics.areEqual(str, this.f)) {
            this.g1 = true;
        }
        StorageCleaningDialog storageCleaningDialog2 = this.W;
        if (storageCleaningDialog2 != null && storageCleaningDialog2.isShowing() && (storageCleaningDialog = this.W) != null) {
            storageCleaningDialog.dismiss();
        }
        if (C342801Ep.LIZ) {
            CircleLoadingDialog circleLoadingDialog = this.f12287X;
            if (circleLoadingDialog != null) {
                circleLoadingDialog.LIZ();
            }
            this.H1 = false;
        }
        ValueAnimator valueAnimator = this.f12288Y;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        d4().setAlpha(1.0f);
        C2222001Br9.LIZ.getClass();
        this.Z = C2222001Br9.LIZJ;
        this.H0 = C2222001Br9.LJIIL;
        this.L0 = C2222001Br9.LJIILIIL;
        double width = ((View) this.K.getValue()).getWidth();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(d4().getWidth(), (int) (this.H0 * width));
        valueAnimatorOfInt.setTarget(d4());
        valueAnimatorOfInt.setDuration(this.k);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0200000_2(this, valueAnimatorOfInt, 9));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(h4().getWidth(), (int) (width * ((1 - this.L0) - this.H0)));
        valueAnimatorOfInt2.setTarget(h4());
        valueAnimatorOfInt2.setDuration(this.k);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS209S0200000_2(this, valueAnimatorOfInt2, 10));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(j4(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(this.k);
        if (this.Z > this.l) {
            DmtTextView dmtTextViewJ4 = j4();
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(this.Z / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            dmtTextViewJ4.setText(str2);
            k4().setText(getString(R.string.__res_0x7f117c3a));
        } else {
            DmtTextView dmtTextViewJ42 = j4();
            String str3 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(this.Z)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            dmtTextViewJ42.setText(str3);
            k4().setText(getString(R.string.__res_0x7f117c3d));
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(k4(), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(this.k);
        double d = C2222001Br9.LJIIJJI;
        if (d < 1.0d) {
            t4().setText("0KB");
        } else if (d / this.l > 1.0d) {
            TextView textViewT4 = t4();
            String str4 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJJI / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textViewT4.setText(str4);
        } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
            TextView textViewT42 = t4();
            String str5 = String.format(this.c, Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textViewT42.setText(str5);
        } else {
            TextView textViewT43 = t4();
            String str6 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            textViewT43.setText(str6);
        }
        valueAnimatorOfInt.start();
        valueAnimatorOfInt2.start();
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat2.start();
        DuxToast.showText(this, getString(R.string.__res_0x7f117c2f));
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ILargeFontModeService iLargeFontModeServiceLIZ;
        FontMode fontMode;
        Float fValueOf;
        FontMode fontMode2;
        Float fValueOf2;
        String name = DiskDeepCleanActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
        Intrinsics.checkNotNullExpressionValue(iFileCacheManagerServiceLJIIJ, "getService(...)");
        this.L1 = iFileCacheManagerServiceLJIIJ;
        IChatStorageService.LIZ.getClass();
        if (!C1482405kR.LIZ().LIZLLL()) {
            ((View) this.E.getValue()).setVisibility(8);
            ((View) this.V.getValue()).setVisibility(8);
        } else {
            String strLJI = C1482405kR.LIZ().LJI();
            if (!TextUtils.isEmpty(strLJI)) {
                ((TextView) this.F.getValue()).setText(strLJI);
            }
            String strLIZJ = C1482405kR.LIZ().LIZJ();
            if (!TextUtils.isEmpty(strLIZJ)) {
                ((TextView) this.I.getValue()).setText(strLIZJ);
            }
        }
        if (C342801Ep.LIZ) {
            ILargeFontModeService iLargeFontModeServiceLIZ2 = LargeFontModeService.LIZ();
            if (iLargeFontModeServiceLIZ2 != null && (fontMode2 = iLargeFontModeServiceLIZ2.getFontMode()) != null && (fValueOf2 = Float.valueOf(fontMode2.getFontScale())) != null && fValueOf2.floatValue() >= 1.3f) {
                ((TextView) this.S.getValue()).setTextSize(10.0f);
                ((TextView) this.T.getValue()).setTextSize(10.0f);
                ((TextView) this.U.getValue()).setTextSize(10.0f);
                j4().setTextSize(30.0f);
            }
            ((TextView) this.z.getValue()).setText(getString(R.string.__res_0x7f117c38));
            if (C793202wZ.LIZ) {
                o4().setText(getString(R.string.__res_0x7f117c2c));
                o4().setVisibility(8);
                r4().setVisibility(0);
            }
            TextView textView = (TextView) findViewById(R.id.u1);
            if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f117c36));
            }
        } else if (C342801Ep.LIZIZ && (iLargeFontModeServiceLIZ = LargeFontModeService.LIZ()) != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null && (fValueOf = Float.valueOf(fontMode.getFontScale())) != null && fValueOf.floatValue() >= 1.3f) {
            ((TextView) this.S.getValue()).setTextSize(10.0f);
            ((TextView) this.T.getValue()).setTextSize(10.0f);
            ((TextView) this.U.getValue()).setTextSize(10.0f);
            j4().setTextSize(30.0f);
        }
        ((DuxButtonTitleBar) this.r.getValue()).getEndBtn().setTypeface(Typeface.defaultFromStyle(0));
        ((DuxButtonTitleBar) this.r.getValue()).getEndBtn().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.TextPrimary));
        ((DuxButtonTitleBar) this.r.getValue()).setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.1BrB
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (C342801Ep.LIZ && this.a.H1) {
                    return;
                }
                this.a.finish();
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                SmartRouter.buildRoute(this.a, "//setting/diskexplain").open();
            }
        });
        c4((DuxButton) this.u.getValue(), false);
        c4(o4(), false);
        c4(r4(), false);
        c4((DuxButton) this.D.getValue(), true);
        c4((DuxButton) this.H.getValue(), true);
        if (this.Q.getValue() != null) {
            ((View) this.Q.getValue()).setVisibility(0);
            ((DoubleColorBallAnimationView) this.R.getValue()).setVisibility(0);
            ((View) this.s.getValue()).setVisibility(8);
            k4().setVisibility(8);
        }
        M4(100L);
        this.V1 = 30;
        String stringExtra = getIntent().getStringExtra(this.d);
        this.y1 = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.y1 = "default";
        }
    }

    public final void L4(C2222001Br9 diskManagerInfo) {
        String string;
        Intrinsics.checkNotNullParameter(diskManagerInfo, "diskManagerInfo");
        diskManagerInfo.getClass();
        double d = C2222001Br9.LIZJ;
        this.Z = d;
        this.H0 = C2222001Br9.LJIIL;
        this.L0 = C2222001Br9.LJIILIIL;
        if (d > this.l) {
            DmtTextView dmtTextViewJ4 = j4();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(this.Z / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextViewJ4.setText(str);
            k4().setText(getString(R.string.__res_0x7f117c3a));
        } else {
            DmtTextView dmtTextViewJ42 = j4();
            String str2 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(this.Z)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            dmtTextViewJ42.setText(str2);
            k4().setText(getString(R.string.__res_0x7f117c3d));
        }
        double d2 = this.H0;
        double d3 = this.n;
        if (d2 != d3) {
            this.H0 = d2 + d3;
        }
        ((TextView) this.P.getValue()).setText(getString(R.string.__res_0x7f117c46, String.valueOf((int) (this.H0 * this.o))));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) this.K.getValue()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05bM
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) this.a.K.getValue()).getViewTreeObserver(), this);
                int width = ((View) this.a.K.getValue()).getWidth();
                ViewGroup.LayoutParams layoutParams = this.a.d4().getLayoutParams();
                double d4 = width;
                DiskDeepCleanActivity diskDeepCleanActivity = this.a;
                layoutParams.width = (int) (diskDeepCleanActivity.H0 * d4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(diskDeepCleanActivity.d4(), layoutParams);
                ViewGroup.LayoutParams layoutParams2 = this.a.h4().getLayoutParams();
                DiskDeepCleanActivity diskDeepCleanActivity2 = this.a;
                layoutParams2.width = (int) (d4 * ((1 - diskDeepCleanActivity2.L0) - diskDeepCleanActivity2.H0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(diskDeepCleanActivity2.h4(), layoutParams2);
            }
        });
        double d4 = C2222001Br9.LJI;
        if (d4 < 1.0d) {
            l4().setText("0KB");
            a4((DuxButton) this.u.getValue(), false);
        } else if (d4 / this.l > 1.0d) {
            TextView textViewL4 = l4();
            String str3 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJI / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textViewL4.setText(str3);
        } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
            TextView textViewL42 = l4();
            String str4 = String.format(this.c, Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textViewL42.setText(str4);
        } else {
            TextView textViewL43 = l4();
            String str5 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textViewL43.setText(str5);
        }
        double d5 = C2222001Br9.LJII;
        if (d5 < 1.0d) {
            q4().setText("0KB");
            a4(o4(), false);
            a4(r4(), false);
        } else if (d5 / this.l > 1.0d) {
            TextView textViewQ4 = q4();
            String str6 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJII / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            textViewQ4.setText(str6);
        } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
            TextView textViewQ42 = q4();
            String str7 = String.format(this.c, Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJII)}, 1));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            textViewQ42.setText(str7);
        } else {
            TextView textViewQ43 = q4();
            String str8 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJII)}, 1));
            Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
            textViewQ43.setText(str8);
        }
        double d6 = C2222001Br9.LJIIIIZZ;
        if (d6 < 1.0d) {
            ((TextView) this.C.getValue()).setText("0KB");
            a4((DuxButton) this.D.getValue(), true);
        } else if (d6 / this.l > 1.0d) {
            TextView textView = (TextView) this.C.getValue();
            String str9 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIIIZZ / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
            textView.setText(str9);
        } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
            TextView textView2 = (TextView) this.C.getValue();
            String str10 = String.format(this.c, Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIIIZZ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
            textView2.setText(str10);
        } else {
            TextView textView3 = (TextView) this.C.getValue();
            String str11 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIIIZZ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
            textView3.setText(str11);
        }
        TextView textView4 = (TextView) this.B.getValue();
        boolean z = C342801Ep.LIZ;
        if (z) {
            string = getString(R.string.__res_0x7f117c2e, Integer.valueOf(C2222001Br9.LJIIIZ));
        } else {
            string = getString(R.string.__res_0x7f117c2d, Integer.valueOf(C2222001Br9.LJIIIZ));
        }
        textView4.setText(string);
        if (z) {
            ((TextView) this.v.getValue()).setText(getString(R.string.__res_0x7f117c1e));
            ((TextView) this.y.getValue()).setText(getString(R.string.__res_0x7f117c3f));
        }
        double d7 = C2222001Br9.LJIIJJI;
        if (d7 < 1.0d) {
            t4().setText("0KB");
        } else if (d7 / this.l > 1.0d) {
            TextView textViewT4 = t4();
            String str12 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJJI / this.l)}, 1));
            Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
            textViewT4.setText(str12);
        } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
            TextView textViewT42 = t4();
            String str13 = String.format(this.c, Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
            textViewT42.setText(str13);
        } else {
            TextView textViewT43 = t4();
            String str14 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
            textViewT43.setText(str14);
        }
        C2222001Br9.LIZ.getClass();
        double d8 = C2222001Br9.LJIIJ;
        if (d8 == 0.0d) {
            n4().setText("0KB");
            a4((DuxButton) this.H.getValue(), true);
            return;
        }
        if (d8 < 1.0d) {
            double d9 = 1024L;
            if (d8 * d9 < 1.0d) {
                TextView textViewN4 = n4();
                String str15 = String.format("%.0fKB", Arrays.copyOf(new Object[]{Float.valueOf(0.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                textViewN4.setText(str15);
                a4((DuxButton) this.H.getValue(), true);
                return;
            }
            TextView textViewN42 = n4();
            String str16 = String.format("%.0fKB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJ * d9)}, 1));
            Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
            textViewN42.setText(str16);
            return;
        }
        double d10 = 1024L;
        if (d8 / d10 > 1.0d) {
            TextView textViewN43 = n4();
            String str17 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJ / d10)}, 1));
            Intrinsics.checkNotNullExpressionValue(str17, "format(...)");
            textViewN43.setText(str17);
            return;
        }
        if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
            TextView textViewN44 = n4();
            String str18 = String.format(this.c, Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str18, "format(...)");
            textViewN44.setText(str18);
            return;
        }
        TextView textViewN45 = n4();
        String str19 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222001Br9.LJIIJ)}, 1));
        Intrinsics.checkNotNullExpressionValue(str19, "format(...)");
        textViewN45.setText(str19);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DiskDeepCleanActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Z3(DiskDeepCleanActivity diskDeepCleanActivity, View view) {
        String simpleName;
        diskDeepCleanActivity.com_ss_android_ugc_aweme_setting_ui_DiskDeepCleanActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(diskDeepCleanActivity.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.DiskDeepCleanActivity", "com_ss_android_ugc_aweme_setting_ui_DiskDeepCleanActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void a4(DuxButton duxButton, boolean z) {
        if (!z && !Intrinsics.areEqual(duxButton, r4())) {
            if (C342801Ep.LIZ) {
                boolean z2 = C793202wZ.LIZ;
                if (C793202wZ.LIZ && Intrinsics.areEqual(duxButton, o4())) {
                    duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06016f));
                    duxButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e1));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, null);
                    duxButton.setEnabled(false);
                    return;
                }
            }
            duxButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06001f));
            duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f060097));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, null);
            duxButton.setEnabled(false);
            return;
        }
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06016f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, null);
        duxButton.setEnabled(false);
    }

    public final void c4(DuxButton duxButton, boolean z) {
        if (!z && !Intrinsics.areEqual(duxButton, r4()) && !Intrinsics.areEqual(duxButton, this.H.getValue())) {
            duxButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609dd));
            duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609de));
            if (C342801Ep.LIZ && C793202wZ.LIZ && Intrinsics.areEqual(duxButton, o4())) {
                duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e9));
                duxButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e1));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3780));
            return;
        }
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3779));
    }

    public final void J4(String str, String str2, int i, Function2 function2) {
        String string;
        Float fValueOf;
        String strReplace$default;
        FontMode fontMode;
        String string2 = getString(R.string.__res_0x7f110cca);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.__res_0x7f117f16);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        boolean z = C342801Ep.LIZ;
        if (z) {
            IStorageManagerService iStorageManagerService = DiskManagerActivity.v2;
            if (Intrinsics.areEqual(str, "all")) {
                string = getString(R.string.__res_0x7f117c22, str2);
            } else if (Intrinsics.areEqual(str, BuiltinFetcher.BUILTIN_DIR)) {
                string = getString(R.string.__res_0x7f117c29, str2);
            } else {
                string = getString(i);
            }
        } else {
            string = getString(i);
        }
        duxAlertDialogBuilder.title(string);
        String string4 = "";
        if (!z) {
            if (str.equals(this.f)) {
                string4 = getString(R.string.__res_0x7f117c27);
            } else {
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
                    fValueOf = Float.valueOf(fontMode.getFontScale());
                } else {
                    fValueOf = null;
                }
                if (fValueOf != null && fValueOf.floatValue() >= 1.3f && C342801Ep.LIZIZ) {
                    String string5 = getString(R.string.__res_0x7f117c21);
                    if (string5 != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(string5, "\n", "", false, 4, (Object) null)) != null) {
                        string4 = strReplace$default;
                    }
                } else {
                    string4 = getString(R.string.__res_0x7f117c21);
                    Intrinsics.checkNotNull(string4);
                }
            }
            Intrinsics.checkNotNull(string4);
        }
        duxAlertDialogBuilder.message(string4);
        duxAlertDialogBuilder.positiveButton(string3, function2);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string2, new ACListenerS78S1100000_47(str, this, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.show();
    }
}
