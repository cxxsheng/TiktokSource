package com.ss.android.ugc.cut_ui.player;

/* loaded from: classes3.dex */
public final class CutPlayerInterface {
    public static final /* synthetic */ int LIZ = 0;

    /* loaded from: classes19.dex */
    public enum TemplateType {
        LV,
        NLE
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r11, android.content.Intent r12) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            android.content.pm.PackageManager r8 = r11.getPackageManager()
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L60
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r2] = r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r9[r3] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto L60
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r2, r0)
            r0 = 613892861(0x249742fd, float:6.5599294E-17)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L58:
            int r0 = r0.size()
            if (r0 > 0) goto L5f
            r3 = 0
        L5f:
            return r3
        L60:
            java.util.List r0 = r8.queryIntentActivities(r12, r2)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.cut_ui.player.CutPlayerInterface.LIZ(android.content.Context, android.content.Intent):boolean");
    }
}
