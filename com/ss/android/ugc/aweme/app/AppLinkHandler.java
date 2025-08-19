package com.ss.android.ugc.aweme.app;

import X.C1261510ip8;
import X.C1261570ipE;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes21.dex */
public class AppLinkHandler extends DeepLinkHandlerActivity {
    @Override // com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity, X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity, X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.app26", "com_ss_android_ugc_aweme_app_AppLinkHandler_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.app26", "com_ss_android_ugc_aweme_app_AppLinkHandler_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x011b A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:30:0x00bd, B:32:0x00c7, B:34:0x00cf, B:36:0x00dd, B:38:0x00e5, B:39:0x00f5, B:41:0x00fb, B:43:0x00ff, B:44:0x010d, B:46:0x011b, B:47:0x011d, B:53:0x013e, B:55:0x0152, B:56:0x0159, B:57:0x0174, B:59:0x017a, B:61:0x019b, B:63:0x01a1, B:64:0x01a6, B:48:0x0132, B:49:0x0137, B:35:0x00d2), top: B:67:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:30:0x00bd, B:32:0x00c7, B:34:0x00cf, B:36:0x00dd, B:38:0x00e5, B:39:0x00f5, B:41:0x00fb, B:43:0x00ff, B:44:0x010d, B:46:0x011b, B:47:0x011d, B:53:0x013e, B:55:0x0152, B:56:0x0159, B:57:0x0174, B:59:0x017a, B:61:0x019b, B:63:0x01a1, B:64:0x01a6, B:48:0x0132, B:49:0x0137, B:35:0x00d2), top: B:67:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:30:0x00bd, B:32:0x00c7, B:34:0x00cf, B:36:0x00dd, B:38:0x00e5, B:39:0x00f5, B:41:0x00fb, B:43:0x00ff, B:44:0x010d, B:46:0x011b, B:47:0x011d, B:53:0x013e, B:55:0x0152, B:56:0x0159, B:57:0x0174, B:59:0x017a, B:61:0x019b, B:63:0x01a1, B:64:0x01a6, B:48:0x0132, B:49:0x0137, B:35:0x00d2), top: B:67:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0174 A[Catch: Exception -> 0x01ab, TryCatch #0 {Exception -> 0x01ab, blocks: (B:30:0x00bd, B:32:0x00c7, B:34:0x00cf, B:36:0x00dd, B:38:0x00e5, B:39:0x00f5, B:41:0x00fb, B:43:0x00ff, B:44:0x010d, B:46:0x011b, B:47:0x011d, B:53:0x013e, B:55:0x0152, B:56:0x0159, B:57:0x0174, B:59:0x017a, B:61:0x019b, B:63:0x01a1, B:64:0x01a6, B:48:0x0132, B:49:0x0137, B:35:0x00d2), top: B:67:0x00bd }] */
    @Override // com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity, X.C0WHN, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.app.AppLinkHandler.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
