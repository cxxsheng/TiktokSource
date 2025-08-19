package com.bytedance.android.shopping.feed.activity;

import X.C0D6Y;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C340300DFp;
import X.InterfaceC336920D2p;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.legacy.StatusBarUtils;
import com.bytedance.android.shopping.feed.activity.LynxTransparentProxyActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LynxTransparentProxyActivity extends FragmentActivity {
    public static final LinkedList<Pair<Context, InterfaceC336920D2p>> c = new LinkedList<>();
    public static boolean d = true;
    public static boolean e;
    public Context a;
    public final C0D6Y b;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0D6Y] */
    public LynxTransparentProxyActivity() {
        QmiHandler.setName2(new TransmitHandler(), "LynxTransparentProxyActivity_<init>_mHandler");
        this.b = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0D6Y
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDetached(fm, f);
                LynxTransparentProxyActivity.e = true;
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentDestroyed(fm, f);
                List<Fragment> fragments = fm.getFragments();
                if (fragments == null || fragments.isEmpty()) {
                    C340300DFp.LIZIZ.interruptResumePlayerOnResume(false, this.a.a);
                    this.a.finish();
                }
            }
        };
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C340300DFp c340300DFp = C340300DFp.LIZIZ;
        c340300DFp.isPlaying();
        if (!e && d) {
            c340300DFp.pauseVideoPlaying();
        }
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
        if (!isFinishing()) {
            C340300DFp.LIZIZ.interruptResumePlayerOnResume(true, this.a);
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.act.LynxTransparentProxyActivity", "com_bytedance_android_shopping_feed_activity_LynxTransparentProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.f.act.LynxTransparentProxyActivity", "com_bytedance_android_shopping_feed_activity_LynxTransparentProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = LynxTransparentProxyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        StatusBarUtils.setTransparentSystemUI(this);
        e = false;
        if (bundle == null) {
            Pair<Context, InterfaceC336920D2p> pairPoll = c.poll();
            this.a = pairPoll.getFirst();
            pairPoll.getSecond().LIZ(this);
            getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.b, false);
            if (d) {
                C340300DFp c340300DFp = C340300DFp.LIZIZ;
                c340300DFp.recoverVideo();
                c340300DFp.recoverAudio();
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LynxTransparentProxyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
