package com.bytedance.ies.ugc.aweme.dito.base;

import X.C1229020hyj;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C490510J5i;
import X.C506300Jmb;
import X.InterfaceC1297760jlb;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class AwemeDitoBaseActivity extends AmeSSActivity {
    public InterfaceC1297760jlb b;
    public WeakReference<Activity> c;
    public boolean a = true;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 24));
    public final long e = 200;

    public abstract void M0();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        InterfaceC1297760jlb interfaceC1297760jlb = this.b;
        if (interfaceC1297760jlb != null && interfaceC1297760jlb.onBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Z3(this, true, 2);
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ba.AwemeDitoBaseActivity", "com_bytedance_ies_ugc_aweme_dito_base_AwemeDitoBaseActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.dit.ba.AwemeDitoBaseActivity", "com_bytedance_ies_ugc_aweme_dito_base_AwemeDitoBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean Y3(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.a) {
            InterfaceC1297760jlb interfaceC1297760jlb = this.b;
            if (interfaceC1297760jlb != null && interfaceC1297760jlb.dispatchTouchEvent(ev)) {
                finish();
                return true;
            }
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return Y3(motionEvent);
        }
        boolean zY3 = Y3(motionEvent);
        OperateMonitor.LIZJ(motionEvent);
        return zY3;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = AwemeDitoBaseActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (((Boolean) this.d.getValue()).booleanValue()) {
            this.a = false;
            EventBusWrapper.post(new C1229020hyj(new WeakReference(this)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).setAlpha(0.0f);
            C490510J5i.LIZIZ(this, null);
        }
        super.onCreate(bundle);
    }

    public final void X3(DitoFragment oldFra, DitoFragment newFra) {
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        FragmentActivity activity = oldFra.getActivity();
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).setVisibility(4);
            this.c = new WeakReference<>(activity);
        }
        newFra.OV().LJJLIIIJILLIZJL().observe(this, new C506300Jmb(new ALambdaS912S0100000_28(this, 7)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), AwemeDitoBaseActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Z3(AwemeDitoBaseActivity awemeDitoBaseActivity, boolean z, int i) {
        long j;
        Activity activity;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            j = awemeDitoBaseActivity.e;
        } else {
            j = 0;
        }
        WeakReference<Activity> weakReference = awemeDitoBaseActivity.c;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(activity, awemeDitoBaseActivity, 8);
            if (z) {
                aLambdaS553S0200000_28.invoke();
            } else {
                MapModeKtxKt.runOnUiThread(activity, j, new ALambdaS859S0100000_28(aLambdaS553S0200000_28, (Function0<Unit>) 23));
            }
        }
    }
}
