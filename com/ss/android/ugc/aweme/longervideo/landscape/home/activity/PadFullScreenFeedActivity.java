package com.ss.android.ugc.aweme.longervideo.landscape.home.activity;

import X.C1261510ip8;
import X.C1261570ipE;
import android.util.TypedValue;
import android.view.KeyEvent;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class PadFullScreenFeedActivity extends LandscapeFeedActivity {
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity
    public final boolean X3() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity
    public final void onActivityCreate() {
        if (!getIntent().getBooleanExtra("forceLandscape", true)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
            breakPointConfig.setOrientation(3);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0Vle
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    int iMin = Math.min(DuxWindowAdaptManager.LJI(null).LIZJ, DuxWindowAdaptManager.LJI(null).LIZLLL);
                    if (IPadUIService.LIZ.getInstance().isFold() && iMin >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.a) != 1) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this.a, 1);
                        }
                    } else {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(this.a) == 6) {
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this.a, 6);
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.hom.act.PadFullScreenFeedActivity", "com_ss_android_ugc_aweme_longervideo_landscape_home_activity_PadFullScreenFeedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lon.lan.hom.act.PadFullScreenFeedActivity", "com_ss_android_ugc_aweme_longervideo_landscape_home_activity_PadFullScreenFeedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PadFullScreenFeedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
