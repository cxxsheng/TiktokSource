package com.bytedance.gamecp.cloudgame_impl.activity;

import X.C0X5R;
import X.C0X5S;
import X.C19758012Bz;
import X.C1EWE;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes14.dex */
public class CloudGameActivity extends C0X5R {
    public static final String c = Reflection.getOrCreateKotlinClass(CloudGameActivity.class).getQualifiedName();

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LIZJ();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJ();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJIIL();
        }
    }

    public final C0X5S X3() {
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C19758012Bz c19758012Bz = this.b;
        if (c19758012Bz != null && (cGRuntimeProviderDispatcher = c19758012Bz.LIZJ) != null) {
            return (C0X5S) cGRuntimeProviderDispatcher.LIZIZ.getValue();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJJIIZI();
        }
        C19758012Bz c19758012Bz = this.b;
        if (c19758012Bz != null) {
            c19758012Bz.LIZ = null;
        }
        this.b = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C1EWE.LIZIZ(4, this.a, "onPause");
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJJJJZ();
        }
    }

    @Override // X.C0X5R, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJJJJLL();
        }
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.act.CloudGameActivity", "com_bytedance_gamecp_cloudgame_impl_activity_CloudGameActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        CGRuntimeContainerProvider cGRuntimeContainerProvider;
        Intrinsics.checkNotNullParameter(ev, "ev");
        C19758012Bz c19758012Bz = this.b;
        if (c19758012Bz != null && (cGRuntimeContainerProvider = (CGRuntimeContainerProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContainerProvider.class))) != null) {
            cGRuntimeContainerProvider.onTouchEvent();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // X.C0X5R, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.dg(intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJIILLIIL(outState);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.g.cl.act.CloudGameActivity", "INVOKESPECIAL_com_bytedance_gamecp_cloudgame_impl_activity_CloudGameActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJJJJ(newConfig);
        }
    }

    @Override // X.C0X5R, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C0X5S c0x5sX3 = X3();
        if (c0x5sX3 != null) {
            c0x5sX3.LJJI(bundle);
        }
    }
}
