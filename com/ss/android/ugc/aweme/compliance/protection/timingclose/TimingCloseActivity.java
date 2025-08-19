package com.ss.android.ugc.aweme.compliance.protection.timingclose;

import X.C112J;
import X.C112K;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1317600kHb;
import X.C1318850kJc;
import X.C1318880kJf;
import X.C1318930kJk;
import X.C1319050kJw;
import X.C1319070kJy;
import X.C490510J5i;
import X.C856560XcB;
import X.InterfaceC1319060kJx;
import Y.ACListenerS552S0100000_28;
import Y.ADListenerS712S0100000_28;
import Y.ATListenerS634S0100000_28;
import android.animation.Animator;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.DisplayReminderManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.ab.TimingClosePlayActionAB;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.ab.TimingCloseUsePopViewAB;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.playcontroller.TimingClosePlayController;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.ui.TimingCloseDialogConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public final class TimingCloseActivity extends AppCompatActivity {
    public static boolean o;
    public static boolean p;
    public TimingCloseDialogConfig a;
    public TimingClosePlayController b;
    public long c;
    public long d;
    public boolean e;
    public DuxAlertDialog f;
    public TimingCloseType g;
    public String h;
    public final Lazy i;
    public Animator j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final ACListenerS552S0100000_28 f9252m;
    public final ACListenerS552S0100000_28 n;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        DuxAlertDialog duxAlertDialog = this.f;
        if (duxAlertDialog != null) {
            duxAlertDialog.dismiss();
        }
        Y3();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        o = false;
        ImmersionBar.with(this).destroy();
        if (this.a.LJIIJ) {
            Task.callInBackground(new Callable() { // from class: X.0kEQ
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AntiAddictionNoticeComponent.a.getClass();
                    DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
                    displayReminderManager.getClass();
                    Platform.LIZ.getClass();
                    displayReminderManager.LJFF(new RemindEvent(System.currentTimeMillis(), "", "", "", 15, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap()));
                    CrashlyticsWrapper.log("AntiAddiction: 标记定时关闭弹窗页面消失");
                    return Unit.INSTANCE;
                }
            });
        }
        if (TimingClosePlayActionAB.LIZJ) {
            LivePlayer.playerService().setInterceptStream(false);
        }
        if (!((Boolean) TimingCloseUsePopViewAB.LIZ.getValue()).booleanValue()) {
            C1319070kJy scene = C1319070kJy.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            PopViewManagerDelegate.LJIILL(scene);
        }
        this.b = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        p = false;
        if (PortraitSupportTimingCloseExp.LIZ()) {
            if (this.a.LIZ) {
                ((Handler) this.i.getValue()).postDelayed((Runnable) this.l.getValue(), this.a.LIZIZ * 1000);
            }
            W3();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.tim23.TimingCloseActivity", "com_ss_android_ugc_aweme_compliance_protection_timingclose_TimingCloseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com6.pro1.tim23.TimingCloseActivity", "com_ss_android_ugc_aweme_compliance_protection_timingclose_TimingCloseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public TimingCloseActivity() {
        Lazy<TimingCloseDialogConfig> lazy = TimingCloseDialogConfig.LJIIJJI;
        this.a = C1319050kJw.LIZ();
        this.b = new TimingClosePlayController();
        this.g = TimingCloseType.CUSTOM_TIME;
        this.i = LazyKt__LazyJVMKt.lazy((TimingCloseActivity$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TimingCloseActivity$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 171));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 192));
        this.f9252m = new ACListenerS552S0100000_28(this, 3);
        this.n = new ACListenerS552S0100000_28(this, 4);
    }

    public final void W3() {
        Float fValueOf;
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            fValueOf = Float.valueOf(attributes.screenBrightness);
        } else {
            fValueOf = null;
        }
        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
            WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
            attributes2.screenBrightness = -1.0f;
            getWindow().setAttributes(attributes2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setBackgroundColor(0);
            C490510J5i.LIZIZ(this, null);
            C1318880kJf.LIZ("定时关闭页面 点亮屏幕");
        }
        QmiHandler.removeCallbacks2((Handler) this.i.getValue(), (Runnable) this.k.getValue());
        ((Handler) this.i.getValue()).postDelayed((Runnable) this.k.getValue(), this.a.LIZJ * 1000);
        C1318880kJf.LIZ("触摸屏幕 重新发起延时息屏");
    }

    public final void Y3() {
        if (TimingClosePlayActionAB.LIZJ) {
            LivePlayer.playerService().setInterceptStream(false);
        }
        TimingClosePlayController timingClosePlayController = this.b;
        if (timingClosePlayController != null) {
            for (InterfaceC1319060kJx interfaceC1319060kJx : (List) timingClosePlayController.LIZ.getValue()) {
                if (((HashSet) timingClosePlayController.LIZIZ.getValue()).contains(interfaceC1319060kJx)) {
                    ((HashSet) timingClosePlayController.LIZIZ.getValue()).remove(interfaceC1319060kJx);
                    interfaceC1319060kJx.LIZIZ();
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Animator animator;
        super.onPause();
        if (!PortraitSupportTimingCloseExp.LIZ() && !isFinishing()) {
            DuxAlertDialog duxAlertDialog = this.f;
            if (duxAlertDialog != null) {
                duxAlertDialog.dismiss();
            }
            C856560XcB.LIZIZ.LIZ("dialog_timing_close", PopViewCloseType.CLOSE_BY_CHANGE_PAGE);
            finish();
        }
        if (this.a.LIZ) {
            QmiHandler.removeCallbacks2((Handler) this.i.getValue(), (Runnable) this.l.getValue());
        }
        QmiHandler.removeCallbacks2((Handler) this.i.getValue(), (Runnable) this.k.getValue());
        Animator animator2 = this.j;
        if (animator2 != null && animator2.isRunning() && (animator = this.j) != null) {
            animator.cancel();
        }
        this.j = null;
        if (PortraitSupportTimingCloseExp.LIZ()) {
            o = false;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return X3(motionEvent);
        }
        boolean zX3 = X3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zX3;
    }

    public final boolean X3(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        DuxAlertDialog duxAlertDialog = this.f;
        if (duxAlertDialog != null && duxAlertDialog.isShowing()) {
            if (ev.getAction() == 0) {
                W3();
            }
            return super.dispatchTouchEvent(ev);
        }
        if (ev.getAction() != 0) {
            return true;
        }
        C1318880kJf.LIZ("弹窗消失后，点击透明区域界面消失");
        Y3();
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean booleanExtra;
        int intExtra;
        String stringExtra;
        TimingCloseDialogConfig timingCloseDialogConfig;
        String strLJIIJJI;
        String strLJIILIIL;
        String strLJI;
        String strLJIIL;
        String strLJII;
        String strLJIIIIZZ;
        String name = TimingCloseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, new View(this));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.navigationBarColor("#01000000");
        immersionBarWith.init();
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 128);
        }
        Intent intent = getIntent();
        long longExtra = 0;
        if (intent != null) {
            longExtra = intent.getLongExtra("COUNTDOWN_TIME_MINUTE", 0L);
        }
        this.c = longExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            booleanExtra = intent2.getBooleanExtra("is_landscape_status", false);
        } else {
            booleanExtra = false;
        }
        this.e = booleanExtra;
        Intent intent3 = getIntent();
        if (intent3 != null) {
            intExtra = intent3.getIntExtra("timing_close_type", 0);
        } else {
            intExtra = 0;
        }
        this.g = C1318930kJk.LIZ(intExtra);
        Intent intent4 = getIntent();
        if (intent4 != null) {
            stringExtra = intent4.getStringExtra("pre_page");
        } else {
            stringExtra = null;
        }
        this.h = stringExtra;
        this.d = TimeUnit.MILLISECONDS.convert(this.c, TimeUnit.SECONDS);
        AntiAddictionNoticeComponent.a.getClass();
        C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
        c1317600kHb.LIZ();
        C1318850kJc c1318850kJc = c1317600kHb.LJJIL;
        if (c1318850kJc == null) {
            Lazy<TimingCloseDialogConfig> lazy = TimingCloseDialogConfig.LJIIJJI;
            timingCloseDialogConfig = C1319050kJw.LIZ();
        } else {
            boolean zLJFF = c1318850kJc.LJFF();
            int iLIZIZ = c1318850kJc.LIZIZ();
            int iLJ = c1318850kJc.LJ();
            int iLIZ = c1318850kJc.LIZ();
            String strLJIIJJI2 = c1318850kJc.LJIIJJI();
            if (strLJIIJJI2 != null && strLJIIJJI2.length() != 0) {
                strLJIIJJI = c1318850kJc.LJIIJJI();
            } else {
                strLJIIJJI = C1319050kJw.LIZ().LJ;
            }
            String strLJIILIIL2 = c1318850kJc.LJIILIIL();
            if (strLJIILIIL2 != null && strLJIILIIL2.length() != 0) {
                strLJIILIIL = c1318850kJc.LJIILIIL();
            } else {
                strLJIILIIL = C1319050kJw.LIZ().LJFF;
            }
            String strLJI2 = c1318850kJc.LJI();
            if (strLJI2 != null && strLJI2.length() != 0) {
                strLJI = c1318850kJc.LJI();
            } else {
                strLJI = C1319050kJw.LIZ().LJI;
            }
            String strLJIIL2 = c1318850kJc.LJIIL();
            if (strLJIIL2 != null && strLJIIL2.length() != 0) {
                strLJIIL = c1318850kJc.LJIIL();
            } else {
                strLJIIL = C1319050kJw.LIZ().LJII;
            }
            String strLJII2 = c1318850kJc.LJII();
            if (strLJII2 != null && strLJII2.length() != 0) {
                strLJII = c1318850kJc.LJII();
            } else {
                strLJII = C1319050kJw.LIZ().LJIIIIZZ;
            }
            if (c1318850kJc.LJIIIIZZ() != null && SmartRouter.canOpen(c1318850kJc.LJIIIIZZ())) {
                strLJIIIIZZ = c1318850kJc.LJIIIIZZ();
            } else {
                strLJIIIIZZ = C1319050kJw.LIZ().LJIIIZ;
            }
            timingCloseDialogConfig = new TimingCloseDialogConfig(zLJFF, iLIZIZ, iLJ, iLIZ, strLJIIJJI, strLJIILIIL, strLJI, strLJIIL, strLJII, strLJIIIIZZ, c1318850kJc.LIZJ());
        }
        this.a = timingCloseDialogConfig;
        Lazy lazy2 = TimingCloseUsePopViewAB.LIZ;
        if (((Boolean) lazy2.getValue()).booleanValue()) {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            PopViewManager.LJIILJJIL(C112K.LIZ(C112J.LIZJ, this, this), new TimingCloseForceTrigger(lifecycle));
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this);
        if (!PortraitSupportTimingCloseExp.LIZ()) {
            duxAlertDialogBuilder.LJ(R.drawable.__res_0x7f08168f);
            duxAlertDialogBuilder.imageSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        duxAlertDialogBuilder.title(this.a.LJ);
        duxAlertDialogBuilder.forceHideCloseIcon(true);
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, this.a.LJI, this.f9252m, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, this.a.LJII, this.n, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        final DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kJv
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
                    duxAlertDialogBuild.dismiss();
                    C856560XcB.LIZIZ.LIZ("dialog_timing_close", PopViewCloseType.CLOSE_BY_SYSTEM_BACK);
                    this.Y3();
                    this.finish();
                    return true;
                }
                return false;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new ADListenerS712S0100000_28(this, 5));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        this.f = duxAlertDialogBuild;
        Window window2 = duxAlertDialogBuild.getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 32, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 262144, 262144);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), new ATListenerS634S0100000_28(this, 1));
        }
        if (!((Boolean) lazy2.getValue()).booleanValue()) {
            C1319070kJy scene = C1319070kJy.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            PopViewManagerDelegate.LJIJI(scene);
        }
        if (this.a.LIZ) {
            ((Handler) this.i.getValue()).postDelayed((Runnable) this.l.getValue(), this.a.LIZIZ * 1000);
        }
        final long j = this.d;
        final boolean z = this.e;
        final TimingCloseType type = this.g;
        Intrinsics.checkNotNullParameter(type, "type");
        Task.callInBackground(new Callable() { // from class: X.0kJz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strValueOf;
                String str;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", C937990aPK.LIZ());
                if (type == TimingCloseType.PLAY_OVER) {
                    strValueOf = "after_play";
                } else {
                    strValueOf = String.valueOf(j);
                }
                eventMapBuilderNewBuilder.appendParam("time_status", strValueOf);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("timing_close_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timingclose.util.TimingCloseMobHelper", "com.ss.android.ugc.aweme.compliance.protection.timingclose.util.TimingCloseMobHelper$mobTimingCloseDialogShow$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
        if (this.a.LJIIJ) {
            Task.callInBackground(new Callable() { // from class: X.0kEN
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AntiAddictionNoticeComponent.a.getClass();
                    DisplayReminderManager displayReminderManager = AntiAddictionNoticeComponent.i;
                    displayReminderManager.getClass();
                    Platform.LIZ.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    RemindEvent remindEvent = new RemindEvent(jCurrentTimeMillis, "", String.valueOf(jCurrentTimeMillis), "", 15, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
                    displayReminderManager.LIZLLL.LJIIJJI(remindEvent);
                    displayReminderManager.LIZIZ().LIZ(remindEvent);
                    CrashlyticsWrapper.log("AntiAddiction: 标记定时关闭弹窗页面开始展示");
                    return Unit.INSTANCE;
                }
            });
        }
        TimingClosePlayController timingClosePlayController = this.b;
        if (timingClosePlayController != null) {
            timingClosePlayController.LIZIZ();
        }
        ((Handler) this.i.getValue()).postDelayed((Runnable) this.k.getValue(), this.a.LIZJ * 1000);
        if (TimingClosePlayActionAB.LIZJ) {
            LivePlayer.playerService().setInterceptStream(true);
        }
        o = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("定时关闭页面展示 任务运行时间 ");
        sb.append(this.c);
        sb.append((char) 31186);
        C1318880kJf.LIZ(StringBuilderCache.release(sb));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TimingCloseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
