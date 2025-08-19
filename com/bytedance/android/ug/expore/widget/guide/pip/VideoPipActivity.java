package com.bytedance.android.ug.expore.widget.guide.pip;

import X.C1106250emi;
import X.C1112760exD;
import X.C1120120f95;
import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC934300aJN;
import android.app.PictureInPictureParams;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Rational;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ug.expore.widget.guide.pip.VideoPipActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoPipActivity extends AppCompatActivity {
    public static C1112760exD f;
    public static WeakReference<AppCompatActivity> g;
    public boolean a;
    public C1120120f95 b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 454));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 455));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 453));

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ISimPlayer iSimPlayer;
        super.onDestroy();
        ALog.d("VideoPipActivity", "onDestroy");
        C1120120f95 c1120120f95 = this.b;
        if (c1120120f95 != null && (iSimPlayer = c1120120f95.LIZLLL) != null) {
            iSimPlayer.release();
        }
        f = null;
        g = null;
        finishAndRemoveTask();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        InterfaceC934300aJN interfaceC934300aJN;
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop: isInPiPMode=");
        sb.append(this.a);
        ALog.d("VideoPipActivity", StringBuilderCache.release(sb));
        if (this.a) {
            C1112760exD c1112760exD = f;
            if (c1112760exD != null && (interfaceC934300aJN = c1112760exD.LIZJ) != null) {
                interfaceC934300aJN.LIZJ();
            }
            finishAndRemoveTask();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.gu.pip.VideoPipActivity", "com_bytedance_android_ug_expore_widget_guide_pip_VideoPipActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ug.exp.w.gu.pip.VideoPipActivity", "com_bytedance_android_ug_expore_widget_guide_pip_VideoPipActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pipState) {
        Intrinsics.checkNotNullParameter(pipState, "pipState");
        super.onPictureInPictureUiStateChanged(pipState);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPictureInPictureUiStateChanged: ");
        sb.append(pipState);
        ALog.d("VideoPipActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = VideoPipActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d013b);
        C1120120f95 c1120120f95 = new C1120120f95();
        c1120120f95.LIZIZ = (FrameLayout) findViewById(R.id.tka);
        String strRelease = (String) this.c.getValue();
        if (strRelease.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("guideResource");
            sb.append(System.currentTimeMillis());
            strRelease = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c1120120f95.LIZ = strRelease;
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        c1120120f95.LIZ(lifecycle, new C1106250emi(((Number) this.d.getValue()).intValue(), ((Number) this.e.getValue()).intValue(), 0.0f));
        this.b = c1120120f95;
        g = new WeakReference<>(this);
        if (Build.VERSION.SDK_INT >= 26) {
            enterPictureInPictureMode(new PictureInPictureParams.Builder().setAspectRatio(new Rational(((Number) this.d.getValue()).intValue(), ((Number) this.e.getValue()).intValue())).build());
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "VideoPipActivity_enterPiPMode");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0ex9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC934300aJN interfaceC934300aJN;
                    Intent intent = new Intent("android.intent.action.MAIN");
                    intent.setFlags(268435456);
                    intent.addCategory("android.intent.category.HOME");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AppContextManager.INSTANCE.getApplicationContext(), intent);
                    C1112760exD c1112760exD = VideoPipActivity.f;
                    if (c1112760exD != null && (interfaceC934300aJN = c1112760exD.LIZJ) != null) {
                        interfaceC934300aJN.onShow();
                    }
                }
            }, 300L);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VideoPipActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration newConfig) {
        C1120120f95 c1120120f95;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onPictureInPictureModeChanged(z, newConfig);
        this.a = z;
        if (z && (c1120120f95 = this.b) != null) {
            if (c1120120f95.LJII) {
                ISimPlayer iSimPlayer = c1120120f95.LIZLLL;
                if (iSimPlayer != null) {
                    iSimPlayer.resume();
                }
            } else {
                c1120120f95.LIZIZ();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPictureInPictureModeChanged: ");
        sb.append(z);
        ALog.d("VideoPipActivity", StringBuilderCache.release(sb));
    }
}
