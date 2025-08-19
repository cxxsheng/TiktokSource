package com.bytedance.android.push.permission.boot.component;

import X.C0HAY;
import X.C0HZA;
import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class HwBackHelperActivity extends Activity {
    public static ISysPermissionPageCallback a;

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.HwBackHelperActivity", "com_bytedance_android_push_permission_boot_component_HwBackHelperActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.pus.per.boo2.com3.HwBackHelperActivity", "com_bytedance_android_push_permission_boot_component_HwBackHelperActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        GifPermissionBootActivity gifPermissionBootActivity;
        GifPermissionDynamicActivity gifPermissionDynamicActivity;
        WeakReference<GifPermissionBootActivity> weakReference = GifPermissionBootActivity.e;
        if (weakReference != null) {
            gifPermissionBootActivity = weakReference.get();
        } else {
            gifPermissionBootActivity = null;
        }
        WeakReference<GifPermissionDynamicActivity> weakReference2 = GifPermissionDynamicActivity.e;
        if (weakReference2 != null) {
            gifPermissionDynamicActivity = weakReference2.get();
        } else {
            gifPermissionDynamicActivity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackHelperActivity#finish,sCallback:");
        sb.append(a);
        sb.append(" showingPermissionBootActivity:");
        sb.append(gifPermissionBootActivity);
        sb.append(" showingPermissionDynamicActivity: ");
        sb.append(gifPermissionDynamicActivity);
        C0HZA.LIZIZ("HwBackHelperActivity", StringBuilderCache.release(sb));
        if (gifPermissionBootActivity != null) {
            if (TextUtils.isEmpty(GifPermissionBootActivity.d)) {
                GifPermissionBootActivity.d = "maybe usr click action_bar back btn";
            }
            gifPermissionBootActivity.finish();
        }
        if (gifPermissionDynamicActivity != null) {
            if (TextUtils.isEmpty(GifPermissionDynamicActivity.d)) {
                GifPermissionDynamicActivity.d = "maybe usr click action_bar back btn";
            }
            gifPermissionDynamicActivity.finish();
        }
        super.finish();
        if (a != null) {
            int iLIZLLL = ToolUtils.LIZLLL(C0HAY.LIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BackHelperActivity#finish,areNotificationsEnabled:");
            sb2.append(iLIZLLL);
            C0HZA.LIZIZ("HwBackHelperActivity", StringBuilderCache.release(sb2));
            if (iLIZLLL == 1) {
                a.onUserGranted();
            } else {
                a.onUserDenied();
            }
            a = null;
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent.getBooleanExtra("need_finish_self", false)) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.pus.per.boo2.com3.HwBackHelperActivity", "INVOKESPECIAL_com_bytedance_android_push_permission_boot_component_HwBackHelperActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C0HZA.LIZIZ("HwBackHelperActivity", "BackHelperActivity#onCreate");
        finish();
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
