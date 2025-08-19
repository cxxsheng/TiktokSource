package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1281390jLC;
import X.C1482405kR;
import X.C164200dJ;
import X.C2222011BrA;
import X.C342801Ep;
import X.C468560IIx;
import X.C793202wZ;
import X.InterfaceC2221041Bpb;
import X.RunnableC2221911Br0;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS78S1100000_47;
import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import Y.AUListenerS209S0200000_2;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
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
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.service.chatstorage.IChatStorageService;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.setting.ab.DiskDeepCleanUINewMBFormatOpt;
import com.ss.android.ugc.aweme.setting.ab.DraftPluginLoadOpt;
import com.ss.android.ugc.aweme.setting.services.DiskCleanServiceImpl;
import com.ss.android.ugc.aweme.setting.services.IDisckCleanResService;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import com.ss.android.ugc.aweme.setting.widget.StorageCleaningDialog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.math.BigDecimal;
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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes43.dex */
public final class DiskManagerActivity extends C0XE4 implements View.OnClickListener {
    public static final IStorageManagerService v2 = StorageManagerService.LIZ();
    public static final IFileCacheManagerService x2 = FileCacheManagerServiceImpl.LJIIJ();
    public static final IDisckCleanResService y2;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public RunnableC2221911Br0 C1;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public double H0;
    public final Map<InterfaceC2221041Bpb, Double> H1;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12291J;
    public final Lazy K;
    public final Lazy L;
    public boolean L0;
    public boolean L1;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f12292O;
    public final Lazy P;
    public boolean P0;
    public boolean P1;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public boolean T1;
    public final Lazy U;
    public StorageCleaningDialog V;
    public boolean V0;
    public Integer V1;
    public CircleLoadingDialog W;

    /* renamed from: X, reason: collision with root package name */
    public ValueAnimator f12293X;

    /* renamed from: Y, reason: collision with root package name */
    public double f12294Y;
    public double Z;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b;
    public boolean b1;
    public String b2;
    public String c;
    public final boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public boolean g1;
    public final TransmitHandler g2;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12295m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public boolean p1;
    public int p2;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12296t;
    public final Lazy u;
    public boolean u1;
    public int u2;
    public final Lazy v;
    public boolean v1;
    public final Lazy w;
    public final Lazy x;
    public boolean x1;
    public final Lazy y;
    public boolean y1;
    public final Lazy z;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d326b;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        this.x1 = true;
    }

    public final DuxButtonTitleBar E4() {
        return (DuxButtonTitleBar) this.b.getValue();
    }

    public final View d4() {
        return (View) this.H.getValue();
    }

    public final View h4() {
        return (View) this.I.getValue();
    }

    public final DmtTextView j4() {
        return (DmtTextView) this.f12291J.getValue();
    }

    public final DmtTextView k4() {
        return (DmtTextView) this.K.getValue();
    }

    public final TextView n4() {
        return (TextView) this.i.getValue();
    }

    public final TextView o4() {
        return (TextView) this.o.getValue();
    }

    public final TextView q4() {
        return (TextView) this.C.getValue();
    }

    public final DuxButton r4() {
        return (DuxButton) this.s.getValue();
    }

    public final TextView t4() {
        return (TextView) this.r.getValue();
    }

    public final DuxButton v4() {
        return (DuxButton) this.f12296t.getValue();
    }

    public final TextView w4() {
        return (TextView) this.F.getValue();
    }

    static {
        IDisckCleanResService iDisckCleanResServiceLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDisckCleanResService.class, false);
        if (serviceFromMap != null) {
            iDisckCleanResServiceLJIIIZ = (IDisckCleanResService) serviceFromMap;
        } else {
            iDisckCleanResServiceLJIIIZ = DiskCleanServiceImpl.LJIIIZ();
        }
        y2 = iDisckCleanResServiceLJIIIZ;
    }

    public final boolean J4() {
        StorageCleaningDialog storageCleaningDialog;
        if (this.P0 || ((storageCleaningDialog = this.V) != null && storageCleaningDialog.isShowing())) {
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

    public static void P4() {
        C2222011BrA c2222011BrA = C2222011BrA.LIZ;
        C468560IIx c468560IIx = C468560IIx.LIZ;
        c2222011BrA.getClass();
        Intrinsics.checkNotNullParameter(c468560IIx, "<set-?>");
        C2222011BrA.LIZIZ = c468560IIx;
        C2222011BrA.LIZJ = 0.0d;
        C2222011BrA.LIZLLL = 0.0d;
        C2222011BrA.LJ = 0.0d;
        C2222011BrA.LJI = 0.0d;
        C2222011BrA.LJII = 0.0d;
        C2222011BrA.LJIIL = 0.0d;
        C2222011BrA.LJIIIIZZ = 0;
        C2222011BrA.LJIIIZ = 0.0d;
        C2222011BrA.LJIIJ = 0.0d;
        C2222011BrA.LJIIJJI = 1.0d;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (((View) this.l.getValue()).getVisibility() == 8) {
            StorageCleaningDialog storageCleaningDialog = this.V;
            if (storageCleaningDialog != null && storageCleaningDialog.isShowing()) {
                return;
            }
            if (!this.x1 && (this.P1 || this.L1 || this.T1)) {
                moveTaskToBack(true);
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.DiskManagerActivity", "com_ss_android_ugc_aweme_setting_ui_DiskManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.DiskManagerActivity", "com_ss_android_ugc_aweme_setting_ui_DiskManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void F4() {
        if (this.k.getValue() != null) {
            ((DoubleColorBallAnimationView) this.l.getValue()).setVisibility(8);
            ((View) this.k.getValue()).setVisibility(8);
            ((View) this.k.getValue()).requestLayout();
            ((View) this.n.getValue()).setVisibility(0);
            if (!this.d) {
                k4().setVisibility(0);
            }
            this.p2 = 101;
        }
    }

    public final void Y3() {
        if (C342801Ep.LIZ) {
            if (this.W == null) {
                this.W = new CircleLoadingDialog(this, new DuxToast.onLoadingCancelListener() { // from class: X.1Br2
                    @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                    public final void LIZ(PopupToast popupToast) {
                        this.LIZ.y1 = true;
                        if (C342801Ep.LIZ) {
                            C2221031Bpa.LIZIZ().storeBoolean("interruptByProgressDialog", true);
                        }
                        CircleLoadingDialog circleLoadingDialog = this.LIZ.W;
                        if (circleLoadingDialog != null) {
                            circleLoadingDialog.LIZ();
                        }
                    }
                });
            }
            CircleLoadingDialog circleLoadingDialog = this.W;
            if (circleLoadingDialog != null) {
                CharSequence text = getText(R.string.__res_0x7f117f09);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                circleLoadingDialog.LIZIZ(text);
            }
            CircleLoadingDialog circleLoadingDialog2 = this.W;
            if (circleLoadingDialog2 != null) {
                circleLoadingDialog2.LIZJ(0);
            }
            CircleLoadingDialog circleLoadingDialog3 = this.W;
            if (circleLoadingDialog3 != null) {
                circleLoadingDialog3.LIZLLL();
            }
        } else {
            if (this.V == null) {
                StorageCleaningDialog storageCleaningDialog = new StorageCleaningDialog(this);
                storageCleaningDialog.setCancelable(false);
                this.V = storageCleaningDialog;
            }
            StorageCleaningDialog storageCleaningDialog2 = this.V;
            if (storageCleaningDialog2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(storageCleaningDialog2);
            }
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(d4(), "alpha", 1.0f, 0.5f);
        this.f12293X = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
        }
        ValueAnimator valueAnimator = this.f12293X;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (AppContextManager.INSTANCE.getAppId() != 1128 && ((Boolean) DraftPluginLoadOpt.LIZ.getValue()).booleanValue()) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.setSnapshot(new C1281390jLC("disk_manager", "", "主动清理"));
            asyncServiceAsyncSpi.execute(new ALambdaS69S0100100_48(jCurrentTimeMillis, this, 6));
            return;
        }
        H4();
    }

    public final void H4() {
        if (this.L0 || (this.y1 && C342801Ep.LIZ)) {
            this.y1 = false;
            this.L0 = false;
            this.P0 = true;
            Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 101), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 102), 24), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 103), 24));
            return;
        }
        if (this.p1) {
            if (!J4() && this.p1) {
                this.p1 = false;
                Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 104), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 105), 24), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 106), 24));
                return;
            }
            return;
        }
        if (this.g1) {
            if (J4() || !this.g1) {
                return;
            }
            this.g1 = false;
            Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 110), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 111), 24), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 112), 24));
            return;
        }
        if (this.u1 && !J4() && this.u1) {
            this.u1 = false;
            Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS478S0100000_47((Function1) new ALambdaS931S0100000_47(this, 107), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 108), 24), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 109), 24));
        }
    }

    public DiskManagerActivity() {
        boolean z;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 275));
        if (C164200dJ.LIZ == 2) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 268));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 269));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 270));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 246));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 248));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 247));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 267));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 266));
        this.f12295m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 272));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 271));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 251));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 250));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 263));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 261));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 259));
        this.f12296t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 264));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 262));
        this.v = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 260));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 244));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 254));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 253));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 252));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 249));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 258));
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 257));
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 255));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 256));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 265));
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 274));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 238));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 239));
        this.f12291J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, ReportExperiment.MASK_REPORT));
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 243));
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 242));
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 237));
        this.N = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 235));
        this.f12292O = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 236));
        this.P = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 233));
        this.Q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 234));
        this.R = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 241));
        this.S = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 273));
        this.T = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 245));
        this.U = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 232));
        this.L0 = true;
        this.H1 = new LinkedHashMap();
        this.V1 = -1;
        this.b2 = "cache_size";
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DiskManagerActivity_<init>_handler");
        this.g2 = transmitHandler;
        this.u2 = 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0279  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2222011BrA L4() {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity.L4():X.1BrA");
    }

    public final double U4(double d) {
        return new BigDecimal(d).setScale(1, 4).doubleValue();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Z3(this, view);
        } else {
            OperateMonitor.onClick(view, DiskManagerActivity.class.getName());
            Z3(this, view);
        }
    }

    public final void N4(C2222011BrA c2222011BrA) {
        if (c2222011BrA == null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskManagerActivity$mobStorageSpacePageShow$1(this, null), 2, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DiskManagerActivity$mobStorageSpacePageShow$2(this, c2222011BrA, null), 2, null);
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

    public final void Z4(final long j) {
        if (this.p2 > 100) {
            return;
        }
        if (this.d) {
            n4().setText(getString(R.string.__res_0x7f117c44, Integer.valueOf(this.p2)));
        } else {
            j4().setText(getString(R.string.__res_0x7f117c44, Integer.valueOf(this.p2)));
        }
        int i = this.p2;
        if (i < 100) {
            int i2 = i + 1;
            this.p2 = i2;
            TransmitHandler transmitHandler = this.g2;
            Runnable runnable = new Runnable() { // from class: X.1BrD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.Z4(j);
                }
            };
            if (i2 >= this.u2) {
                j += 1000;
            }
            transmitHandler.postDelayed(runnable, j);
        }
    }

    public final String l4(String str) {
        List listSplit$default;
        String str2;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"com.ss.android.ugc.aweme/"}, false, 0, 6, (Object) null)) != null && listSplit$default.size() >= 2) {
            String str3 = (String) listSplit$default.get(listSplit$default.size() - 1);
            if (StringsKt__StringsKt.contains$default((CharSequence) listSplit$default.get(0), (CharSequence) "/storage", false, 2, (Object) null)) {
                str2 = "external/";
            } else {
                str2 = "internal/";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str3);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final double B4(String str) {
        File fileLIZIZ;
        long jLIZ;
        String absolutePath;
        String module;
        List<InterfaceC2221041Bpb> storageList = v2.getStorageList();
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
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getModuleSize name:");
                if (interfaceC2221041Bpb2 != null) {
                    fileLIZIZ = interfaceC2221041Bpb2.LIZIZ();
                } else {
                    fileLIZIZ = null;
                }
                sb.append(fileLIZIZ);
                StringBuilderCache.release(sb);
                if (interfaceC2221041Bpb2 != null) {
                    jLIZ = interfaceC2221041Bpb2.LIZ();
                } else {
                    jLIZ = 0;
                }
                double d = jLIZ / 1048576.0d;
                if (interfaceC2221041Bpb2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("module: ");
                    sb2.append(str);
                    sb2.append(", name = ");
                    sb2.append(interfaceC2221041Bpb2.getClass().getSimpleName());
                    sb2.append(", size = ");
                    sb2.append(d);
                    sb2.append("M, workspace: ");
                    File fileLIZIZ2 = interfaceC2221041Bpb2.LIZIZ();
                    if (fileLIZIZ2 != null) {
                        absolutePath = fileLIZIZ2.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb2.append(absolutePath);
                    sb2.append(",convertpath: ");
                    String absolutePath2 = interfaceC2221041Bpb2.LIZIZ().getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                    sb2.append(l4(absolutePath2));
                    StringBuilderCache.release(sb2);
                    this.H1.put(interfaceC2221041Bpb2, Double.valueOf(d));
                }
                arrayList2.add(Double.valueOf(d));
            }
            Double dValueOf = Double.valueOf(CollectionsKt___CollectionsKt.sumOfDouble(arrayList2));
            if (dValueOf != null) {
                return U4(dValueOf.doubleValue());
            }
            return 0.0d;
        }
        return 0.0d;
    }

    public void com_ss_android_ugc_aweme_setting_ui_DiskManagerActivity__onClick$___twin___(View view) {
        CharSequence text;
        String string;
        CharSequence text2;
        String string2;
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        String str = "";
        if (id == R.id.s__res_0x7f0a0365) {
            if (this.b1) {
                return;
            }
            this.b1 = true;
            y2.LIZ();
            TextView textViewO4 = o4();
            if (textViewO4 != null && (text2 = textViewO4.getText()) != null && (string2 = text2.toString()) != null) {
                str = string2;
            }
            V4("all", str, R.string.__res_0x7f117c1f, new ALambdaS983S0100000_47(this, 13));
            return;
        }
        if (id == R.id.uk) {
            if (this.g1) {
                return;
            }
            this.g1 = true;
            if (C342801Ep.LIZ && C793202wZ.LIZ) {
                SmartRouter.buildRoute(this, "//aweme/offline/center").open();
                return;
            }
            return;
        }
        if (id == R.id.uh) {
            if (this.g1) {
                return;
            }
            this.g1 = true;
            if (C342801Ep.LIZ && C793202wZ.LIZ) {
                SmartRouter.buildRoute(this, "//aweme/offline/center").open();
                return;
            }
            TextView textViewT4 = t4();
            if (textViewT4 != null && (text = textViewT4.getText()) != null && (string = text.toString()) != null) {
                str = string;
            }
            V4(BuiltinFetcher.BUILTIN_DIR, str, R.string.__res_0x7f117c26, new ALambdaS983S0100000_47(this, 14));
            return;
        }
        if (id == R.id.tm) {
            if (this.p1) {
                return;
            }
            this.p1 = true;
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "aweme://video/draft?enter_from=deep_clean_setting&enter_method=storage_clean_page");
            smartRouteBuildRoute.withAnimation(R.anim.__res_0x7f0102ad, R.anim.__res_0x7f0102ae);
            smartRouteBuildRoute.open();
            return;
        }
        if (id != R.id.ty || this.u1) {
            return;
        }
        this.u1 = true;
        IChatStorageService.LIZ.getClass();
        C1482405kR.LIZ().LJFF(this);
    }

    public final void W4(C2222011BrA diskManagerInfo) {
        Intrinsics.checkNotNullParameter(diskManagerInfo, "diskManagerInfo");
        diskManagerInfo.getClass();
        double d = C2222011BrA.LIZJ;
        this.f12294Y = d;
        this.Z = C2222011BrA.LJIIJ;
        this.H0 = C2222011BrA.LJIIJJI;
        if (this.d) {
            double d2 = C2222011BrA.LJFF + C2222011BrA.LJII + C2222011BrA.LJI + C2222011BrA.LJIIL;
            if (d2 > 1024.0d) {
                TextView textViewN4 = n4();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("%.1f");
                sb.append(getString(R.string.__res_0x7f117c3a));
                String str = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Double.valueOf(d2 / 1024)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textViewN4.setText(str);
            } else {
                TextView textViewN42 = n4();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("%.0f");
                sb2.append(getString(R.string.__res_0x7f117c3d));
                String str2 = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textViewN42.setText(str2);
            }
        } else if (d > 1024.0d) {
            DmtTextView dmtTextViewJ4 = j4();
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(this.f12294Y / 1024)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            dmtTextViewJ4.setText(str3);
            k4().setText(getString(R.string.__res_0x7f117c3a));
        } else {
            DmtTextView dmtTextViewJ42 = j4();
            String str4 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(this.f12294Y)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            dmtTextViewJ42.setText(str4);
            k4().setText(getString(R.string.__res_0x7f117c3d));
        }
        double d3 = this.Z;
        if (d3 != 0.01d) {
            this.Z = d3 + 0.01d;
        }
        if (this.d) {
            TextView textView = (TextView) this.j.getValue();
            y2.LIZLLL();
            textView.setText(getString(R.string.__res_0x7f117c41, String.valueOf((int) (this.Z * 100))));
        } else {
            ((TextView) this.L.getValue()).setText(getString(R.string.__res_0x7f117c46, String.valueOf((int) (this.Z * 100))));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) this.G.getValue()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05bN
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) this.a.G.getValue()).getViewTreeObserver(), this);
                int width = ((View) this.a.G.getValue()).getWidth();
                ViewGroup.LayoutParams layoutParams = this.a.d4().getLayoutParams();
                double d4 = width;
                DiskManagerActivity diskManagerActivity = this.a;
                layoutParams.width = (int) (diskManagerActivity.Z * d4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(diskManagerActivity.d4(), layoutParams);
                ViewGroup.LayoutParams layoutParams2 = this.a.h4().getLayoutParams();
                DiskManagerActivity diskManagerActivity2 = this.a;
                layoutParams2.width = (int) (d4 * ((1 - diskManagerActivity2.H0) - diskManagerActivity2.Z));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(diskManagerActivity2.h4(), layoutParams2);
            }
        });
        X4(diskManagerInfo);
    }

    public final void X3(String str) {
        CircleLoadingDialog circleLoadingDialog;
        StorageCleaningDialog storageCleaningDialog;
        if (Intrinsics.areEqual(str, "all")) {
            this.v1 = true;
        } else if (Intrinsics.areEqual(str, BuiltinFetcher.BUILTIN_DIR)) {
            this.V0 = true;
        }
        StorageCleaningDialog storageCleaningDialog2 = this.V;
        if (storageCleaningDialog2 != null && storageCleaningDialog2.isShowing() && (storageCleaningDialog = this.V) != null) {
            storageCleaningDialog.dismiss();
        }
        boolean z = C342801Ep.LIZ;
        if (z && (circleLoadingDialog = this.W) != null) {
            circleLoadingDialog.LIZ();
        }
        ValueAnimator valueAnimator = this.f12293X;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        d4().setAlpha(1.0f);
        C2222011BrA.LIZ.getClass();
        this.f12294Y = C2222011BrA.LIZJ;
        this.Z = C2222011BrA.LJIIJ;
        this.H0 = C2222011BrA.LJIIJJI;
        if (this.d) {
            double d = C2222011BrA.LJFF + C2222011BrA.LJII + C2222011BrA.LJI;
            if (d > 1024.0d) {
                TextView textViewN4 = n4();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("%.1f");
                sb.append(getString(R.string.__res_0x7f117c3a));
                String str2 = String.format(StringBuilderCache.release(sb), Arrays.copyOf(new Object[]{Double.valueOf(d / 1024)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textViewN4.setText(str2);
            } else {
                TextView textViewN42 = n4();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("%.0f");
                sb2.append(getString(R.string.__res_0x7f117c3d));
                String str3 = String.format(StringBuilderCache.release(sb2), Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textViewN42.setText(str3);
            }
        } else {
            double width = ((View) this.G.getValue()).getWidth();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(d4().getWidth(), (int) (this.Z * width));
            valueAnimatorOfInt.setTarget(d4());
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS209S0200000_2(this, valueAnimatorOfInt, 11));
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(h4().getWidth(), (int) (width * ((1 - this.H0) - this.Z)));
            valueAnimatorOfInt2.setTarget(h4());
            valueAnimatorOfInt2.setDuration(300L);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS209S0200000_2(this, valueAnimatorOfInt2, 12));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(j4(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            if (this.f12294Y > 1024.0d) {
                DmtTextView dmtTextViewJ4 = j4();
                String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(this.f12294Y / 1024)}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                dmtTextViewJ4.setText(str4);
                k4().setText(getString(R.string.__res_0x7f117c3a));
            } else {
                DmtTextView dmtTextViewJ42 = j4();
                String str5 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(this.f12294Y)}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                dmtTextViewJ42.setText(str5);
                k4().setText(getString(R.string.__res_0x7f117c3d));
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(k4(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            double d2 = C2222011BrA.LJIIIZ;
            if (d2 < 1.0d) {
                w4().setText("0KB");
            } else {
                double d3 = 1024L;
                if (d2 / d3 > 1.0d) {
                    TextView textViewW4 = w4();
                    String str6 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIIZ / d3)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    textViewW4.setText(str6);
                } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
                    TextView textViewW42 = w4();
                    String str7 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIIZ)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    textViewW42.setText(str7);
                } else {
                    TextView textViewW43 = w4();
                    String str8 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIIZ)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    textViewW43.setText(str8);
                }
            }
            valueAnimatorOfInt.start();
            valueAnimatorOfInt2.start();
            objectAnimatorOfFloat.start();
            objectAnimatorOfFloat2.start();
        }
        if (!z) {
            DuxToast.showText(this, getString(R.string.__res_0x7f117c2f));
        } else {
            if (this.y1) {
                return;
            }
            DuxToast.showText(this, getString(R.string.__res_0x7f117c2f));
        }
    }

    public final void X4(C2222011BrA c2222011BrA) {
        boolean z;
        String string;
        c2222011BrA.getClass();
        double d = C2222011BrA.LJFF;
        boolean z2 = false;
        if (d < 1.0d) {
            o4().setText("0KB");
            a4((DuxButton) this.p.getValue(), false);
        } else {
            double d2 = 1024L;
            if (d / d2 > 1.0d) {
                TextView textViewO4 = o4();
                z2 = false;
                String str = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJFF / d2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textViewO4.setText(str);
            } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
                TextView textViewO42 = o4();
                z2 = false;
                String str2 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJFF)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textViewO42.setText(str2);
            } else {
                z2 = false;
                TextView textViewO43 = o4();
                String str3 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJFF)}, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                textViewO43.setText(str3);
            }
        }
        double d3 = C2222011BrA.LJI;
        if (d3 < 1.0d) {
            t4().setText("0KB");
            a4(r4(), z2);
            a4(v4(), z2);
        } else {
            double d4 = 1024L;
            if (d3 / d4 > 1.0d) {
                TextView textViewT4 = t4();
                String str4 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJI / d4)}, 1));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                textViewT4.setText(str4);
            } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
                TextView textViewT42 = t4();
                String str5 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJI)}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                textViewT42.setText(str5);
            } else {
                TextView textViewT43 = t4();
                String str6 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJI)}, 1));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                textViewT43.setText(str6);
            }
        }
        double d5 = C2222011BrA.LJII;
        if (d5 == 0.0d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) this.y.getValue()).setText("0KB");
            a4((DuxButton) this.z.getValue(), true);
        } else if (d5 < 1.0d) {
            TextView textView = (TextView) this.y.getValue();
            String str7 = String.format("%.0fKB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJII * 1024)}, 1));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            textView.setText(str7);
        } else {
            double d6 = 1024L;
            if (d5 / d6 > 1.0d) {
                TextView textView2 = (TextView) this.y.getValue();
                String str8 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJII / d6)}, 1));
                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                textView2.setText(str8);
            } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
                TextView textView3 = (TextView) this.y.getValue();
                String str9 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJII)}, 1));
                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                textView3.setText(str9);
            } else {
                TextView textView4 = (TextView) this.y.getValue();
                String str10 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJII)}, 1));
                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                textView4.setText(str10);
            }
        }
        TextView textView5 = (TextView) this.x.getValue();
        boolean z3 = C342801Ep.LIZ;
        if (z3) {
            string = getString(R.string.__res_0x7f117c2e, Integer.valueOf(C2222011BrA.LJIIIIZZ));
        } else {
            string = getString(R.string.__res_0x7f117c2d, Integer.valueOf(C2222011BrA.LJIIIIZZ));
        }
        textView5.setText(string);
        if (z3) {
            ((TextView) this.q.getValue()).setText(getString(R.string.__res_0x7f117c1e));
            ((TextView) this.u.getValue()).setText(getString(R.string.__res_0x7f117c3f));
        }
        double d7 = C2222011BrA.LJIIIZ;
        if (d7 < 1.0d) {
            w4().setText("0KB");
        } else {
            double d8 = 1024L;
            if (d7 / d8 > 1.0d) {
                TextView textViewW4 = w4();
                String str11 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIIZ / d8)}, 1));
                Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                textViewW4.setText(str11);
            } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
                TextView textViewW42 = w4();
                String str12 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIIZ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                textViewW42.setText(str12);
            } else {
                TextView textViewW43 = w4();
                String str13 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIIZ)}, 1));
                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                textViewW43.setText(str13);
            }
        }
        double d9 = C2222011BrA.LJIIL;
        if (d9 == 0.0d) {
            q4().setText("0KB");
            a4((DuxButton) this.D.getValue(), true);
        } else if (d9 < 1.0d) {
            double d10 = 1024L;
            if (d9 * d10 < 1.0d) {
                TextView textViewQ4 = q4();
                String str14 = String.format("%.0fKB", Arrays.copyOf(new Object[]{Float.valueOf(0.0f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str14, "format(...)");
                textViewQ4.setText(str14);
                a4((DuxButton) this.D.getValue(), true);
            } else {
                TextView textViewQ42 = q4();
                String str15 = String.format("%.0fKB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIL * d10)}, 1));
                Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                textViewQ42.setText(str15);
            }
        } else {
            double d11 = 1024L;
            if (d9 / d11 > 1.0d) {
                TextView textViewQ43 = q4();
                String str16 = String.format("%.1fGB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIL / d11)}, 1));
                Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                textViewQ43.setText(str16);
            } else if (DiskDeepCleanUINewMBFormatOpt.LIZ()) {
                TextView textViewQ44 = q4();
                String str17 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIL)}, 1));
                Intrinsics.checkNotNullExpressionValue(str17, "format(...)");
                textViewQ44.setText(str17);
            } else {
                TextView textViewQ45 = q4();
                String str18 = String.format("%.0fMB", Arrays.copyOf(new Object[]{Double.valueOf(C2222011BrA.LJIIL)}, 1));
                Intrinsics.checkNotNullExpressionValue(str18, "format(...)");
                textViewQ45.setText(str18);
            }
        }
        TextView textView6 = (TextView) this.U.getValue();
        y2.LJI();
        textView6.setText(getString(R.string.__res_0x7f117c31));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0329  */
    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity.onCreate(android.os.Bundle):void");
    }

    public final void Y4(final double d, final double d2) {
        if (C342801Ep.LIZ && d > 0.0d && d2 >= 0.0d && d2 <= d) {
            this.g2.post(new Runnable() { // from class: X.1Br1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CircleLoadingDialog circleLoadingDialog = this.a.W;
                    if (circleLoadingDialog != null) {
                        circleLoadingDialog.LIZJ((int) ((d2 / d) * 100));
                    }
                }
            });
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DiskManagerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Z3(DiskManagerActivity diskManagerActivity, View view) {
        String simpleName;
        diskManagerActivity.com_ss_android_ugc_aweme_setting_ui_DiskManagerActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(diskManagerActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.DiskManagerActivity", "com_ss_android_ugc_aweme_setting_ui_DiskManagerActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void M4(InterfaceC2221041Bpb interfaceC2221041Bpb, double d) {
        if (interfaceC2221041Bpb != null) {
            double dLIZ = interfaceC2221041Bpb.LIZ() / U4(1048576.0d);
            double dU4 = d / U4(1048576.0d);
            String absolutePath = interfaceC2221041Bpb.LIZIZ().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String strL4 = l4(absolutePath);
            if (dLIZ > 0.0d) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("clean_module", strL4);
                eventMapBuilderNewBuilder.appendParam("clean_size", Double.valueOf(dLIZ));
                eventMapBuilderNewBuilder.appendParam("before_clean_size", Double.valueOf(dU4));
                eventMapBuilderNewBuilder.appendParam("is_new_version", "2");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("clean_cache_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity", "mobClickModuleDetailSize", "(Lcom/bytedance/storage/IStorage;D)V", "0");
            }
        }
    }

    public final void a4(DuxButton duxButton, boolean z) {
        if (!z && !Intrinsics.areEqual(duxButton, v4())) {
            if (C342801Ep.LIZ) {
                boolean z2 = C793202wZ.LIZ;
                if (C793202wZ.LIZ && Intrinsics.areEqual(duxButton, r4())) {
                    duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f06016f));
                    duxButton.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e1)));
                    duxButton.setEnabled(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, null);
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
        if (!z && !Intrinsics.areEqual(v4(), duxButton) && !Intrinsics.areEqual(this.D.getValue(), duxButton)) {
            duxButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609dd));
            duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609de));
            if (C342801Ep.LIZ && C793202wZ.LIZ && Intrinsics.areEqual(duxButton, r4())) {
                duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e9));
                duxButton.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e1));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3782));
            duxButton.setEnabled(true);
            return;
        }
        duxButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.__res_0x7f0609e9));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 3781));
        duxButton.setEnabled(true);
    }

    public final void V4(String str, String str2, int i, Function2 function2) {
        String string;
        String string2;
        String string3 = getString(R.string.__res_0x7f110cca);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.__res_0x7f117f16);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        boolean z = C342801Ep.LIZ;
        if (z) {
            if (Intrinsics.areEqual(str, "all")) {
                y2.LJIIIIZZ();
                string = getString(R.string.__res_0x7f117c22, str2);
            } else if (Intrinsics.areEqual(str, BuiltinFetcher.BUILTIN_DIR)) {
                y2.LJII();
                string = getString(R.string.__res_0x7f117c29, str2);
            } else {
                string = getString(i);
            }
        } else {
            string = getString(i);
        }
        duxAlertDialogBuilder.title(string);
        if (z) {
            string2 = "";
        } else {
            if (str.equals(BuiltinFetcher.BUILTIN_DIR)) {
                y2.LJFF();
                string2 = getString(R.string.__res_0x7f117c27);
            } else {
                y2.LJ();
                string2 = getString(R.string.__res_0x7f117c24);
            }
            Intrinsics.checkNotNull(string2);
        }
        duxAlertDialogBuilder.message(string2);
        duxAlertDialogBuilder.positiveButton(string4, function2);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string3, new ACListenerS78S1100000_47(str, this, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.show();
    }
}
