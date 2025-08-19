package com.ss.android.ugc.aweme.goldbooster.taskpage.loading;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1EG0;
import X.C2282581EFx;
import X.C2282591EFy;
import X.C785100UkD;
import X.C785110UkE;
import X.C786720Ump;
import Y.AConsumerS106S0100000_19;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class PluginDialogBlankActivity extends FragmentActivity {
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.loa5.PluginDialogBlankActivity", "com_ss_android_ugc_aweme_goldbooster_taskpage_loading_PluginDialogBlankActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.go.tas1.loa5.PluginDialogBlankActivity", "com_ss_android_ugc_aweme_goldbooster_taskpage_loading_PluginDialogBlankActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ArrayList<String> textLists;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (C2282591EFy.LIZJ == null) {
            synchronized (C2282591EFy.class) {
                if (C2282591EFy.LIZJ == null) {
                    C2282591EFy.LIZJ = new C2282591EFy();
                }
            }
        }
        C2282591EFy c2282591EFy = C2282591EFy.LIZJ;
        Intrinsics.checkNotNull(c2282591EFy);
        c2282591EFy.getClass();
        WeakReference weakReference = new WeakReference(this);
        C2282581EFx c2282581EFx = new C2282581EFx();
        c2282581EFx.LIZ = 0;
        c2282581EFx.LIZIZ = true;
        c2282581EFx.LIZJ = 90;
        c2282581EFx.LIZLLL = 1000L;
        String strLIZIZ = ExtKt.LIZIZ(R.string.__res_0x7f113759);
        if (strLIZIZ != null) {
            c2282581EFx.LJ = strLIZIZ;
        }
        c2282581EFx.LJFF = Integer.valueOf(R.color.white);
        c2282581EFx.LJII = Integer.valueOf(R.color.white);
        c2282581EFx.LJIIIIZZ = 1000L;
        c2282581EFx.LJIIIZ = PageSessionHandleDelay.DEFAULT;
        C785100UkD c785100UkD = C785110UkE.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C785100UkD c785100UkD2 = C785110UkE.LIZ;
        C785100UkD c785100UkD3 = (C785100UkD) settingsManager.getValueSafely("task_page_loading_optimize", C785100UkD.class, c785100UkD2);
        if (c785100UkD3 == null || (textLists = c785100UkD3.LIZIZ()) == null) {
            textLists = c785100UkD2.LIZIZ();
        }
        Intrinsics.checkNotNullParameter(textLists, "textLists");
        c2282581EFx.LJI = textLists;
        c2282581EFx.LJIIJ = Integer.valueOf(R.drawable.__res_0x7f08239d);
        c2282581EFx.LJIIJJI = ExtKt.LIZIZ(R.string.__res_0x7f11375b);
        c2282581EFx.LJIIL = Integer.valueOf(R.color.white);
        c2282581EFx.LJIILIIL = ExtKt.LIZIZ(R.string.__res_0x7f113758);
        c2282581EFx.LJIILJJIL = Integer.valueOf(R.color.__res_0x7f060d71);
        c2282581EFx.LJIILL = ExtKt.LIZIZ(R.string.__res_0x7f11375a);
        c2282581EFx.LJIILLIIL = Integer.valueOf(R.color.white);
        c2282581EFx.LJIIZILJ = Integer.valueOf(R.drawable.__res_0x7f08239c);
        TaskPageLoadingDialog taskPageLoadingDialog = new TaskPageLoadingDialog(new C1EG0(this, c2282581EFx));
        c2282591EFy.LIZIZ = taskPageLoadingDialog;
        Intrinsics.checkNotNull(taskPageLoadingDialog);
        taskPageLoadingDialog.setOnDismissListener(new ALambdaS574S0200000_49(weakReference, (WeakReference<FragmentActivity>) c2282591EFy, (C2282591EFy) 19));
        TaskPageLoadingDialog taskPageLoadingDialog2 = c2282591EFy.LIZIZ;
        Intrinsics.checkNotNull(taskPageLoadingDialog2);
        taskPageLoadingDialog2.setOnCancelListener(new ALambdaS880S0100000_49(c2282591EFy, 153));
        TaskPageLoadingDialog taskPageLoadingDialog3 = c2282591EFy.LIZIZ;
        Intrinsics.checkNotNull(taskPageLoadingDialog3);
        taskPageLoadingDialog3.addRetryListener(new ALambdaS880S0100000_49(c2282591EFy, 154));
        try {
            if (!isFinishing() && !isDestroyed()) {
                TaskPageLoadingDialog taskPageLoadingDialog4 = c2282591EFy.LIZIZ;
                if (taskPageLoadingDialog4 != null) {
                    taskPageLoadingDialog4.show(getSupportFragmentManager(), c2282591EFy.LIZ);
                }
                if (C786720Ump.LIZ == null) {
                    C786720Ump.LIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS408S0000000_49.get$arr$(38), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                }
                C786720Ump.LIZ("show");
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginDialog("m.l.lynx.svs.impl", "style_optimize", 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.loa5.plu6", "sdi", "java/lang/Exception", ProfileManager.VERSION);
            String str = c2282591EFy.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show dialog failed, exception is ");
            sb.append(e.getMessage());
            ALog.i(str, StringBuilderCache.release(sb));
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
