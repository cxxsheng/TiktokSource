package com.ss.android.ugc.aweme.legoImp.task.allProcessTask;

import X.C1277760jFL;
import X.C21704019q7;
import Y.ACallableS414S0100000_27;
import android.content.Context;
import android.os.Build;
import android.webkit.WebView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.experiment.MemLowConfig;
import com.ss.android.ugc.aweme.nunki.TTWebViewInitDegradeAB;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class TTWebViewLegoTask {
    public static boolean LIZIZ(Context context) {
        String curProcessName = ToolUtils.getCurProcessName(context);
        Intrinsics.checkNotNull(curProcessName);
        if (!StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":miniapp", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) ":minigame", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static void LIZ(Context context) {
        String curProcessName = ToolUtils.getCurProcessName(context);
        if (LIZIZ(context)) {
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    WebView.setDataDirectorySuffix(curProcessName);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.all4.ttw9", "sewebdsuf", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            } else {
                TTWebSdk.setIsolateDirectorySuffix(context, curProcessName);
            }
        }
        C21704019q7.LIZLLL("initTTWebView start");
        AFLambdaS325S0000000_27 aFLambdaS325S0000000_27 = AFLambdaS325S0000000_27.get$arr$(1253);
        if (((Boolean) TTWebViewInitDegradeAB.LIZ.getValue()).booleanValue() && "com.ss.android.ugc.aweme".equals(ToolUtils.getCurProcessName(context))) {
            Task.call(new ACallableS414S0100000_27((Function0) aFLambdaS325S0000000_27, 24), Task.BACKGROUND_EXECUTOR);
        } else {
            aFLambdaS325S0000000_27.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r5) {
        /*
            com.ss.aweme.paas.CallScope r4 = new com.ss.aweme.paas.CallScope
            r4.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r4.getHasMatched()
            if (r0 != 0) goto L4b
            com.ss.aweme.paas.CallResult r2 = r4.getCallResult()
            boolean r0 = X.C1277760jFL.LIZ()
            java.lang.String r1 = "com.ss.android.ugc.aweme"
            if (r0 != 0) goto Lad
            int r0 = com.ss.android.ugc.aweme.experiment.MemLowConfig.MemoryTTWebviewSensitive.LIZ()
            if (r0 != 0) goto L53
            java.lang.String r0 = com.ss.android.common.util.ToolUtils.getCurProcessName(r5)
            boolean r1 = r1.equals(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.InitTTWebviewOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4f
            if (r1 != 0) goto L44
            boolean r0 = com.bytedance.lynx.webview.TTWebSdk.needInitIndependent(r5)
            if (r0 != 0) goto L44
            boolean r0 = LIZIZ(r5)
            if (r0 == 0) goto L47
        L44:
            LIZ(r5)
        L47:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r2.value = r0
        L4b:
            r4.getCallResult()
            return
        L4f:
            LIZ(r5)
            goto L47
        L53:
            java.lang.String r0 = com.ss.android.common.util.ToolUtils.getCurProcessName(r5)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L71
            int r1 = com.ss.android.ugc.aweme.experiment.MemLowConfig.MemoryTTWebviewSensitive.LIZ()
            r0 = 1
            r3 = 0
            if (r1 != r0) goto L81
            if (r5 == 0) goto La9
            r0 = 7
            boolean r0 = com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil.hasUsedMiniAppWithinNDays(r5, r0)
            if (r0 == 0) goto La9
        L6e:
            LIZ(r5)
        L71:
            boolean r0 = com.bytedance.lynx.webview.TTWebSdk.needInitIndependent(r5)
            if (r0 != 0) goto L7d
            boolean r0 = LIZIZ(r5)
            if (r0 == 0) goto L47
        L7d:
            LIZ(r5)
            goto L47
        L81:
            int r1 = com.ss.android.ugc.aweme.experiment.MemLowConfig.MemoryTTWebviewSensitive.LIZ()
            r0 = 2
            if (r1 != r0) goto L93
            if (r5 == 0) goto La9
            r0 = 14
            boolean r0 = com.ss.android.ugc.aweme.miniapp_api.MiniAppLaunchSpUtil.hasUsedMiniAppWithinNDays(r5, r0)
            if (r0 == 0) goto La9
            goto L6e
        L93:
            java.lang.Class<com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppActivenessService> r0 = com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppActivenessService.class
            java.lang.Object r0 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r3)
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppActivenessService r0 = (com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppActivenessService) r0
        L9d:
            boolean r0 = r0.isHighActivenessUserForColdBoot()
            if (r0 == 0) goto La9
            goto L6e
        La4:
            com.ss.android.ugc.aweme.miniapp_impl.MiniAppActivenessService r0 = com.ss.android.ugc.aweme.miniapp_impl.MiniAppActivenessService.LIZ()
            goto L9d
        La9:
            LIZLLL(r5)
            goto L6e
        Lad:
            java.lang.String r0 = com.ss.android.common.util.ToolUtils.getCurProcessName(r5)
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lbd
            LIZLLL(r5)
            LIZ(r5)
        Lbd:
            boolean r0 = com.bytedance.lynx.webview.TTWebSdk.needInitIndependent(r5)
            if (r0 != 0) goto Lc9
            boolean r0 = LIZIZ(r5)
            if (r0 == 0) goto L47
        Lc9:
            LIZ(r5)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.allProcessTask.TTWebViewLegoTask.LIZJ(android.content.Context):void");
    }

    public static void LIZLLL(Context context) {
        boolean z;
        if (C1277760jFL.LIZ()) {
            if (MemLowConfig.LIZ().getLong("mem_low_day", 0L) == 0) {
                if (TTWebSdk.clearTTWebView(context)) {
                    MemLowConfig.LIZ().storeLong("mem_low_day", System.currentTimeMillis());
                }
                z = true;
            } else {
                z = false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - MemLowConfig.LIZ().getLong("mem_low_day", 0L);
            TimeUnit timeUnit = TimeUnit.DAYS;
            if (jCurrentTimeMillis >= timeUnit.toMillis(30L)) {
                if (DeviceInfo.getAvailableInternalStorageSize() / 1073741824 <= 1) {
                    if (TTWebSdk.clearTTWebView(context)) {
                        MemLowConfig.LIZ().storeLong("mem_low_day", System.currentTimeMillis());
                        z = true;
                    }
                } else {
                    MemLowConfig.LIZ().storeBoolean("mem_ttweview_opt", false);
                }
            }
            if (MemLowConfig.MemoryTTWebviewSensitive.LIZ() != 0 && !z) {
                if (MemLowConfig.LIZ().getLong("mem_sensitive_day", 0L) == 0 && TTWebSdk.clearTTWebView(context)) {
                    MemLowConfig.LIZ().storeLong("mem_sensitive_day", System.currentTimeMillis());
                }
                if (System.currentTimeMillis() - MemLowConfig.LIZ().getLong("mem_sensitive_day", 0L) >= timeUnit.toMillis(30L) && TTWebSdk.clearTTWebView(context)) {
                    MemLowConfig.LIZ().storeLong("mem_sensitive_day", System.currentTimeMillis());
                    return;
                }
                return;
            }
            return;
        }
        if (MemLowConfig.MemoryTTWebviewSensitive.LIZ() == 0) {
            return;
        }
        if (MemLowConfig.LIZ().getLong("mem_sensitive_day", 0L) == 0 && TTWebSdk.clearTTWebView(context)) {
            MemLowConfig.LIZ().storeLong("mem_sensitive_day", System.currentTimeMillis());
        }
        if (System.currentTimeMillis() - MemLowConfig.LIZ().getLong("mem_sensitive_day", 0L) < TimeUnit.DAYS.toMillis(30L) || !TTWebSdk.clearTTWebView(context)) {
            return;
        }
        MemLowConfig.LIZ().storeLong("mem_sensitive_day", System.currentTimeMillis());
    }
}
