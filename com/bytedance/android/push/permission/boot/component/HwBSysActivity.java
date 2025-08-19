package com.bytedance.android.push.permission.boot.component;

import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C452310Hhi;
import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class HwBSysActivity extends Activity {
    public static WeakReference<HwBSysActivity> i;
    public boolean a;
    public boolean b;
    public String c = "null";
    public boolean d;
    public ImageView e;
    public ImageView f;
    public ImageView g;
    public FrameLayout h;

    public static HwBSysActivity LIZ() {
        WeakReference<HwBSysActivity> weakReference = i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void LIZIZ() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.2f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    public final void finish() {
        C0HZA.LJI("HwBSysActivity", "[finish]");
        i = null;
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDestroy]mFinishShowResult:");
        sb.append(this.b);
        sb.append(" mFinishShowMsg:");
        sb.append(this.c);
        C0HZA.LIZIZ("HwBSysActivity", StringBuilderCache.release(sb));
        if (this.a) {
            C452310Hhi.LIZIZ().LIZJ(this.c, this.b);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onResume]mAllowFinish:");
        sb.append(this.d);
        C0HZA.LJI("HwBSysActivity", StringBuilderCache.release(sb));
        if (this.d) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.HwBSysActivity", "com_bytedance_android_push_permission_boot_component_HwBSysActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.HwBSysActivity", "com_bytedance_android_push_permission_boot_component_HwBSysActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.HwBSysActivity", "INVOKESPECIAL_com_bytedance_android_push_permission_boot_component_HwBSysActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        i = new WeakReference<>(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00d9);
        if (!C452310Hhi.LIZIZ().LJI) {
            LIZIZ();
        }
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.bls);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.blq);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.hna);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.a_x_res_0x7f0a0c61);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
