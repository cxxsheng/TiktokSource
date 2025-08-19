package com.bytedance.sdk.open.ixigua;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;

/* loaded from: classes5.dex */
public class XgAuthCallActivity extends Activity {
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
                CatcherTrace.reportThrowable(th, "c.b.sd.ope1.ixigua.XgAuthCallActivity", "com_bytedance_sdk_open_ixigua_XgAuthCallActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sd.ope1.ixigua.XgAuthCallActivity", "com_bytedance_sdk_open_ixigua_XgAuthCallActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[PHI: r9
      0x00c5: PHI (r9v1 android.os.Bundle) = (r9v0 android.os.Bundle), (r9v9 android.os.Bundle) binds: [B:43:0x00c2, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[PHI: r8 r9
      0x00c9: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v7 java.lang.String) binds: [B:46:0x00c6, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x00c9: PHI (r9v2 android.os.Bundle) = (r9v1 android.os.Bundle), (r9v8 android.os.Bundle) binds: [B:46:0x00c6, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd A[PHI: r8 r9 r12
      0x00cd: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v6 java.lang.String) binds: [B:49:0x00ca, B:27:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r9v3 android.os.Bundle) = (r9v2 android.os.Bundle), (r9v7 android.os.Bundle) binds: [B:49:0x00ca, B:27:0x007f] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:49:0x00ca, B:27:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1 A[PHI: r8 r9 r12 r14
      0x00d1: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String) binds: [B:52:0x00ce, B:30:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r9v4 android.os.Bundle) = (r9v3 android.os.Bundle), (r9v6 android.os.Bundle) binds: [B:52:0x00ce, B:30:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v4 java.lang.String) binds: [B:52:0x00ce, B:30:0x008b] A[DONT_GENERATE, DONT_INLINE]
      0x00d1: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:52:0x00ce, B:30:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            r17 = this;
            r2 = r17
            com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry.onExportedActivityInlet(r2)
            r0 = r18
            super.onCreate(r0)
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            boolean r0 = com.ss.android.ugc.aweme.preinstall.PreinstallUtils.LIZIZ(r0)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r1 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()     // Catch: java.lang.ClassCastException -> L24
            android.content.res.Resources r0 = r2.getResources()     // Catch: java.lang.ClassCastException -> L24
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.ClassCastException -> L24
            r1.setOrientationForBehind(r2, r0)     // Catch: java.lang.ClassCastException -> L24
            goto L37
        L24:
            r5 = move-exception
            java.lang.String r4 = "java/lang/ClassCastException"
            java.lang.String r3 = "1"
            java.lang.String r1 = "c.b.sd.ope1.ixigua.XgAuthCallActivity"
            java.lang.String r0 = "INVOKESPECIAL_com_bytedance_sdk_open_ixigua_XgAuthCallActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r3)
            java.lang.String r1 = "PadLancet"
            java.lang.String r0 = "setOrientationForBehind error:can't cast to Activity"
            com.ss.android.agilelogger.ALog.e(r1, r0)
        L37:
            android.content.Intent r4 = r2.getIntent()
            if (r4 == 0) goto Ld3
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto Ld3
            java.lang.String r0 = "_bytedance_params_error_code"
            int r7 = r1.getInt(r0)
        L49:
            r3 = 0
            if (r4 == 0) goto Lc1
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto Lc1
            java.lang.String r0 = "_bytedance_params_extra"
            android.os.Bundle r9 = r1.getBundle(r0)
        L58:
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto Lc5
            java.lang.String r0 = "_bytedance_params_error_msg"
            java.lang.String r8 = r1.getString(r0)
        L64:
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto L6f
            java.lang.String r0 = "_bytedance_params_type"
            r1.getInt(r0)
        L6f:
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto Lc9
            java.lang.String r0 = "_bytedance_params_authcode"
            java.lang.String r12 = r1.getString(r0)
        L7b:
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto Lcd
            java.lang.String r0 = "_bytedance_params_granted_permission"
            java.lang.String r14 = r1.getString(r0)
        L87:
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto Ld1
            java.lang.String r0 = "_bytedance_params_state"
            java.lang.String r13 = r1.getString(r0)
        L93:
            r10 = 1
            if (r7 != 0) goto Lab
            X.0LJW r11 = new X.0LJW
            r15 = r9
            r16 = r10
            r11.<init>(r12, r13, r14, r15, r16)
            X.0LJV r1 = new X.0LJV
            r0 = 4
            r1.<init>(r10, r11, r3, r0)
            X.C0LJX.LIZ(r1)
        La7:
            r2.finish()
            return
        Lab:
            X.0LJY r4 = new X.0LJY
            r5 = 0
            r0 = -2
            if (r7 != r0) goto Lbf
            r6 = 1
        Lb2:
            r4.<init>(r5, r6, r7, r8, r9, r10)
            X.0LJV r1 = new X.0LJV
            r0 = 2
            r1.<init>(r5, r3, r4, r0)
            X.C0LJX.LIZ(r1)
            goto La7
        Lbf:
            r6 = 0
            goto Lb2
        Lc1:
            r9 = r3
            if (r4 == 0) goto Lc5
            goto L58
        Lc5:
            r8 = r3
            if (r4 == 0) goto Lc9
            goto L64
        Lc9:
            r12 = r3
            if (r4 == 0) goto Lcd
            goto L7b
        Lcd:
            r14 = r3
            if (r4 == 0) goto Ld1
            goto L87
        Ld1:
            r13 = r3
            goto L93
        Ld3:
            r7 = -1
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.open.ixigua.XgAuthCallActivity.onCreate(android.os.Bundle):void");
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
