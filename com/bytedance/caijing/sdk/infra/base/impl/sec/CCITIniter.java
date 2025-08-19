package com.bytedance.caijing.sdk.infra.base.impl.sec;

import X.C1IQO;
import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.ccit.tiktok.CCITResultVo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CCITIniter {
    public static final CCITIniter LIZ = new CCITIniter();

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] LIZJ(java.lang.String r10, java.lang.String r11) {
        /*
            r4 = 2
            java.lang.String[] r5 = new java.lang.String[r4]
            if (r10 != 0) goto L7
            java.lang.String r10 = "-1"
        L7:
            r8 = 0
            r5[r8] = r10
            r6 = r11
            if (r6 != 0) goto L18
            java.lang.String r0 = "unknown"
        Lf:
            r3 = 1
            r5[r3] = r0
            java.lang.String r2 = "errorCode:"
            r11 = 0
            if (r6 == 0) goto L22
            goto L1a
        L18:
            r0 = r6
            goto Lf
        L1a:
            boolean r0 = kotlin.text.StringsKt.contains$default(r6, r2, r8, r4, r11)     // Catch: java.lang.Throwable -> L59
            if (r0 != r3) goto L22
            r0 = 1
            goto L23
        L22:
            r0 = 0
        L23:
            if (r0 == 0) goto L65
            java.lang.String r1 = ", errorMsg:"
            if (r6 == 0) goto L31
            boolean r0 = kotlin.text.StringsKt.contains$default(r6, r1, r8, r4, r11)     // Catch: java.lang.Throwable -> L59
            if (r0 != r3) goto L31
            r0 = 1
            goto L32
        L31:
            r0 = 0
        L32:
            if (r0 == 0) goto L65
            if (r6 == 0) goto L40
            java.lang.String[] r7 = new java.lang.String[]{r2, r1}     // Catch: java.lang.Throwable -> L59
            r10 = 6
            r9 = r8
            java.util.List r11 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L59
        L40:
            if (r11 == 0) goto L4c
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r11, r3)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L4c
            r5[r8] = r0     // Catch: java.lang.Throwable -> L59
        L4c:
            if (r11 == 0) goto L65
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r11, r4)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L65
            r5[r3] = r0     // Catch: java.lang.Throwable -> L59
            return r5
        L59:
            r4 = move-exception
            java.lang.String r3 = "c.b.cai.sd.inf1.ba.im.sec2.cci"
            java.lang.String r2 = "paerr2msfobus"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L65:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.caijing.sdk.infra.base.impl.sec.CCITIniter.LIZJ(java.lang.String, java.lang.String):java.lang.String[]");
    }

    public static String LIZ(String methodInfo, String errCode, String errMsg) {
        Intrinsics.checkNotNullParameter(methodInfo, "methodInfo");
        Intrinsics.checkNotNullParameter(errCode, "errCode");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(methodInfo);
        sb.append("--errorCode:");
        sb.append(errCode);
        sb.append(", errorMsg:");
        sb.append(errMsg);
        return StringBuilderCache.release(sb);
    }

    public static CJResult LIZIZ(Context context, C1IQO safeBox, String pin) {
        String hostAid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(safeBox, "safeBox");
        Intrinsics.checkNotNullParameter(pin, "pin");
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService == null || (hostAid = cJHostService.getHostAid()) == null) {
            hostAid = "1128";
        }
        CCITResultVo cCITResultVoLIZ = safeBox.LIZ(context, hostAid, pin, pin);
        if (Intrinsics.areEqual(cCITResultVoLIZ.getResultCode(), "0000")) {
            return CJResult.Companion.success(cCITResultVoLIZ.getResultMsg());
        }
        CJResult.Companion companion = CJResult.Companion;
        String resultCode = cCITResultVoLIZ.getResultCode();
        Intrinsics.checkNotNullExpressionValue(resultCode, "getResultCode(...)");
        String resultMsg = cCITResultVoLIZ.getResultMsg();
        Intrinsics.checkNotNullExpressionValue(resultMsg, "getResultMsg(...)");
        return companion.fail(-1, LIZ("ensureInit fail", resultCode, resultMsg), "");
    }
}
