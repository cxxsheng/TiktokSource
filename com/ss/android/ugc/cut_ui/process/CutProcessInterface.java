package com.ss.android.ugc.cut_ui.process;

import X.C1112560ewt;
import X.C1112570ewu;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CutProcessInterface {
    public static final /* synthetic */ int LIZ = 0;

    public enum PickerMode {
        SINGLE,
        MULTI
    }

    public static C1112560ewt LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        C1112560ewt c1112560ewtLIZ = C1112570ewu.LIZ(intent);
        if (c1112560ewtLIZ != null) {
            return c1112560ewtLIZ;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZ(android.content.Context r9, X.C1112560ewt r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "interfaze"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r11)
            java.lang.String r0 = r9.getPackageName()
            r2.setPackage(r0)
            r10.LIZ(r2)
            android.content.pm.PackageManager r8 = r9.getPackageManager()
            r4 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r1 = 1
            r3 = 0
            if (r0 != 0) goto L73
            r0 = 2
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r3] = r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r11.<init>(r3, r0)
            r0 = -1745370587(0xffffffff97f7c225, float:-1.601101E-24)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r6 = "android/content/pm/PackageManager"
            java.lang.String r7 = "queryIntentActivities"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L6b:
            int r0 = r0.size()
            if (r0 > 0) goto L72
            r2 = 0
        L72:
            return r2
        L73:
            java.util.List r0 = r8.queryIntentActivities(r2, r3)
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.cut_ui.process.CutProcessInterface.LIZ(android.content.Context, X.0ewt, java.lang.String):android.content.Intent");
    }
}
