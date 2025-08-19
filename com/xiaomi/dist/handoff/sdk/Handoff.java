package com.xiaomi.dist.handoff.sdk;

import X.C2215191BgA;
import android.app.Activity;
import com.xiaomi.dist.handoff.sdk.HandoffSession;

/* loaded from: classes43.dex */
public final class Handoff {
    public static HandoffSession.Builder from(Activity activity) {
        C2215191BgA.LIZJ("Handoff", "from:%s", activity.getClass().getName());
        return new HandoffSession.Builder(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isSupport(android.content.Context r8) {
        /*
            java.lang.String r0 = X.C1C7Z.LIZ(r8)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r6 = 1
            r2 = r0 ^ 1
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r5 = 0
            r1[r5] = r0
            java.lang.String r0 = "isSupported=%s"
            java.lang.String r7 = "HU"
            X.C2215191BgA.LIZJ(r7, r0, r1)
            if (r2 != 0) goto L66
            java.lang.String r2 = "com.xiaomi.mirror"
            android.content.pm.PackageManager r0 = r8.getPackageManager()
            android.content.pm.PackageInfo r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r0, r2, r5)     // Catch: java.lang.Throwable -> L28
            goto L36
        L28:
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r5] = r2
            java.lang.String r0 = "isn't SupportRelay:%s"
            java.lang.String.format(r0, r1)     // Catch: java.util.IllegalFormatException -> L32
            goto L35
        L32:
            java.util.Arrays.toString(r1)
        L35:
            r2 = 0
        L36:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L64
            if (r2 == 0) goto L64
            android.content.pm.ApplicationInfo r0 = r2.applicationInfo
            if (r0 == 0) goto L64
            int r1 = r0.uid
            r0 = 1000(0x3e8, float:1.401E-42)
            if (r1 != r0) goto L64
            long r3 = r2.getLongVersionCode()
            r1 = 20000(0x4e20, double:9.8813E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L64
            r2 = 1
        L53:
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1[r5] = r0
            java.lang.String r0 = "SupportRelay=%s"
            X.C2215191BgA.LIZJ(r7, r0, r1)
            if (r2 != 0) goto L66
            r3 = 0
            goto L67
        L64:
            r2 = 0
            goto L53
        L66:
            r3 = 1
        L67:
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r2[r5] = r0
            java.lang.String r1 = "Handoff"
            java.lang.String r0 = "isSupport=%s"
            X.C2215191BgA.LIZJ(r1, r0, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.dist.handoff.sdk.Handoff.isSupport(android.content.Context):boolean");
    }
}
