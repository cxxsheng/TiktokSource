package com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet;

import X.C0DZF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1279870jIk;
import X.C19K3;
import X.InterfaceC1279880jIl;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.ToggleBottomSheetFragment;
import com.ss.android.ugc.aweme.commerce.sdk.togglebottomsheet.TransparentProxyActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TransparentProxyActivity extends FragmentActivity implements C0DZF {
    public static final LinkedList<Pair<Context, InterfaceC1279880jIl>> d = new LinkedList<>();
    public static final boolean e = true;
    public static final C19K3 f = new C19K3();
    public boolean a;
    public Context b;
    public final C1279870jIk c = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0jIk
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f2) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f2, "f");
            super.onFragmentDestroyed(fm, f2);
            List<Fragment> fragments = fm.getFragments();
            if (fragments == null || fragments.isEmpty()) {
                TransparentProxyActivity.f.interruptResumePlayerOnResume(false, this.a.b);
                this.a.finish();
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fm, Fragment f2, View v, Bundle bundle) {
            ToggleBottomSheetFragment toggleBottomSheetFragment;
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f2, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f2, v, bundle);
            if ((f2 instanceof ToggleBottomSheetFragment) && (toggleBottomSheetFragment = (ToggleBottomSheetFragment) f2) != null) {
                toggleBottomSheetFragment.addExpendStateChangedListener(this.a);
            }
        }
    };

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (e) {
            f.pauseVideoPlaying();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (!this.a && e) {
            C19K3 c19k3 = f;
            c19k3.recoverVideo();
            c19k3.recoverAudio();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (!isFinishing()) {
            f.interruptResumePlayerOnResume(true, this.b);
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.togglebottomsheet.TransparentProxyActivity", "com_ss_android_ugc_aweme_commerce_sdk_togglebottomsheet_TransparentProxyActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.togglebottomsheet.TransparentProxyActivity", "com_ss_android_ugc_aweme_commerce_sdk_togglebottomsheet_TransparentProxyActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0DZF
    public final void LJJJZ(boolean z) {
        this.a = z;
        if (z) {
            if (e) {
                f.pauseVideoPlaying();
            }
        } else {
            if (!e) {
                return;
            }
            C19K3 c19k3 = f;
            c19k3.recoverVideo();
            c19k3.recoverAudio();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = TransparentProxyActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (bundle == null) {
            Pair<Context, InterfaceC1279880jIl> pairPoll = d.poll();
            this.b = pairPoll.getFirst();
            pairPoll.getSecond().onActivityCreated();
            getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.c, false);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TransparentProxyActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
