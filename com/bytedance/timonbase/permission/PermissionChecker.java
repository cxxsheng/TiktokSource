package com.bytedance.timonbase.permission;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class PermissionChecker {
    public static Function1<? super String, Integer> LIZ;

    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r13, java.lang.String r14) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            r2 = 0
            if (r0 == 0) goto L8
            return r2
        L8:
            kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Integer> r0 = com.bytedance.timonbase.permission.PermissionChecker.LIZ
            if (r0 == 0) goto L19
            java.lang.Object r0 = r0.invoke(r14)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L19
            int r2 = r0.intValue()
        L18:
            return r2
        L19:
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 != 0) goto L18
            int r4 = android.os.Process.myPid()
            int r3 = android.os.Process.myUid()
            r5 = 102607(0x190cf, float:1.43783E-40)
            r10 = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r10)
            if (r0 != 0) goto L8c
            r0 = 3
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r11[r2] = r14
            r1 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r11[r1] = r0
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r11[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r10, r11)
            if (r0 != 0) goto L8c
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;II)I"
            r13.<init>(r2, r0)
            r5 = -1503241022(0xffffffffa6665cc2, float:-7.992299E-16)
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r13.proxyCallerToken = r0
            r13.setHashTokenValue(r5)
            r13.psm = r2
            r7 = 102607(0x190cf, float:1.43783E-40)
            java.lang.String r8 = "android/content/Context"
            java.lang.String r9 = "checkPermission"
            java.lang.String r12 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
        L87:
            r0 = -1
            if (r1 != r0) goto L91
            r2 = -1
            return r2
        L8c:
            int r1 = r10.checkPermission(r14, r4, r3)
            goto L87
        L91:
            java.lang.String r4 = X.C0HKI.LIZLLL(r14)
            if (r4 == 0) goto L18
            java.lang.String r0 = "appops"
            java.lang.Object r3 = r10.getSystemService(r0)
            android.app.AppOpsManager r3 = (android.app.AppOpsManager) r3
            if (r3 == 0) goto L18
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 29
            if (r1 < r0) goto Lb7
            int r1 = android.os.Process.myUid()
            java.lang.String r0 = r10.getPackageName()
            int r0 = r3.unsafeCheckOpNoThrow(r4, r1, r0)
        Lb3:
            if (r0 == 0) goto L18
            r2 = -2
            return r2
        Lb7:
            int r1 = android.os.Process.myUid()
            java.lang.String r0 = r10.getPackageName()
            int r0 = r3.checkOpNoThrow(r4, r1, r0)
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timonbase.permission.PermissionChecker.LIZ(android.content.Context, java.lang.String):int");
    }
}
