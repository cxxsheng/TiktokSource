package com.bytedance.squirtle.security.jump.safe;

import X.C0H25;
import X.C1236250iAO;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CreditIntentFactory {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CreditIntentFactory_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static final class CreditIntent extends Intent {
        public CreditIntent(Intent intent) {
            super(intent);
            String did = C1236250iAO.LJ;
            if (did == null && (did = AppLog.getDid()) == null) {
                did = "credit";
            }
            putExtra("__security_verify_auth_through__", did);
        }

        public final void LIZ(final Context context) {
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                CreditIntentFactory.LIZ.post(new Runnable() { // from class: X.0iLO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(context);
                    }
                });
            } else {
                LIZIZ(context);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(android.content.Context r13) {
            /*
                r12 = this;
                boolean r0 = r13 instanceof android.app.Activity
                if (r0 != 0) goto L10
                int r1 = r12.getFlags()
                r0 = 268435456(0x10000000, float:2.5243549E-29)
                r1 = r1 & r0
                if (r1 != 0) goto L10
                r12.addFlags(r0)
            L10:
                android.content.Context r1 = r13.getApplicationContext()
                java.lang.String r0 = "context.applicationContext"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                android.content.pm.PackageManager r8 = r1.getPackageManager()
                r4 = 101311(0x18bbf, float:1.41967E-40)
                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
                r3 = 0
                r1 = 1
                r2 = 65536(0x10000, float:9.18355E-41)
                if (r0 != 0) goto L74
                r0 = 2
                java.lang.Object[] r9 = new java.lang.Object[r0]
                r9[r3] = r12
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                r9[r1] = r0
                boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
                if (r0 != 0) goto L74
                com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
                r4.<init>()
                com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
                java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
                r11.<init>(r3, r0)
                r0 = 429233574(0x199595a6, float:1.5466681E-23)
                r11.setHashTokenValue(r0)
                r11.psm = r3
                r5 = 101311(0x18bbf, float:1.41967E-40)
                java.lang.String r6 = "android/content/pm/PackageManager"
                java.lang.String r7 = "queryIntentActivities"
                java.lang.String r10 = "java.util.List"
                com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
                boolean r0 = r1.isIntercept()
                if (r0 == 0) goto L74
                java.lang.Object r0 = r1.getReturnValue()
                java.util.List r0 = (java.util.List) r0
            L68:
                java.lang.String r1 = "m.queryIntentActivities(…nager.MATCH_DEFAULT_ONLY)"
                kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
                int r0 = r0.size()
                if (r0 <= 0) goto La6
                goto L79
            L74:
                java.util.List r0 = r8.queryIntentActivities(r12, r2)
                goto L68
            L79:
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r13, r12)     // Catch: java.lang.Throwable -> L82
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L82
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L82
                goto L95
            L82:
                r4 = move-exception
                java.lang.String r3 = "c.b.squirtle.sec.ju.saf2.CreditIntentFactory$CreditIntent"
                java.lang.String r2 = "startInMainThread"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r0)
            L95:
                java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                if (r2 == 0) goto La5
                java.lang.String r1 = "JumpTrafficShield"
                java.lang.String r0 = "startInMainThread: "
                X.C1235250i8m.LIZ(r1, r0, r2)
                com.bytedance.squirtle.security.jump.safe.CreditIntentFactory.LIZIZ(r13)
            La5:
                return
            La6:
                com.bytedance.squirtle.security.jump.safe.CreditIntentFactory.LIZIZ(r13)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.jump.safe.CreditIntentFactory.CreditIntent.LIZIZ(android.content.Context):void");
        }
    }

    public static boolean LIZ(Intent intent) {
        if (intent instanceof CreditIntent) {
            return true;
        }
        String strLIZIZ = C0H25.LIZIZ(intent, "__security_verify_auth_through__");
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Context context) {
        Context appContext = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(appContext, "appContext");
        UIMessage uIMessage = new UIMessage(appContext, 1);
        uIMessage.LIZJ = appContext.getString(R.string.__res_0x7f118516);
        uIMessage.LIZIZ();
    }
}
