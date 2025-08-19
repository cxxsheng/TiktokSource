package com.ss.android.ugc.aweme.share.utils;

import X.C1093370eRw;
import X.InterfaceC1147480frD;
import android.content.Context;
import android.content.Intent;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS483S0200000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ShareAppJumpUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(int i) {
        Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(C1093370eRw.LIZ);
        mutableMap.put("is_mini_window", Integer.valueOf(i));
        if ((!mutableMap.isEmpty()) && mutableMap.get("schema_type") != null) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("46080002", mutableMap, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0316, code lost:
    
        if (X.C0HIF.LJFF(r8, r3) != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0348, code lost:
    
        if (X.C0HIF.LJFF(r9, r3) != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x034a, code lost:
    
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log("ShareAppJumpUtils", "华为手机小窗功能");
        LIZJ(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0359, code lost:
    
        if (com.bytedance.common.utility.StringUtils.isEmpty(r21) != false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x035b, code lost:
    
        r0 = r20.getPackageManager();
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r1 = X.C0H70.LIZ(r0, r21, r20);
        r0 = new android.os.Bundle();
        X.C0H70.LIZIZ(r1, r0);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r20, r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0371, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0372, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0373, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.sha.ut.sha106", "startActivityMultiWindowForHuaWei", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log("ShareAppJumpUtils", r4.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0388, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils.LIZLLL(android.content.Context, java.lang.String):void");
    }

    public static boolean LIZIZ(InterfaceC1147480frD interfaceC1147480frD, Context context, TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (interfaceC1147480frD != null) {
            if (ToolUtils.isInstalledApp(context, interfaceC1147480frD.getPackageName())) {
                AppJumpEntry.checkStartActivityAuth(cert, null, new ALambdaS483S0200000_10(context, interfaceC1147480frD, 4));
                return true;
            }
            if (context != null) {
                DuxToast.showText(context, interfaceC1147480frD.LIZ(context));
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJ(Context context, Intent intent, TokenCert cert) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(cert, "cert");
        try {
            AppJumpEntry.startActivityUnsafe(context, intent, cert);
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.sha106", "stacwcer", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            CrashlyticsWrapper.log("ShareAppJumpUtils", "start activity fail");
        }
    }

    public static void LIZ(InterfaceC1147480frD interfaceC1147480frD, Context context, TokenCert cert, boolean z) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        if (interfaceC1147480frD != null) {
            if (ToolUtils.isInstalledApp(context, interfaceC1147480frD.getPackageName())) {
                AppJumpEntry.checkStartActivityAuth(cert, null, new ALambdaS483S0200000_10(context, interfaceC1147480frD, 3));
            } else {
                if (!z || context == null) {
                    return;
                }
                DuxToast.showText(context, interfaceC1147480frD.LIZ(context));
            }
        }
    }
}
