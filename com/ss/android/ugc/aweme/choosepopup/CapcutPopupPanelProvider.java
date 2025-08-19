package com.ss.android.ugc.aweme.choosepopup;

import X.InterfaceC1335830kl0;

/* loaded from: classes22.dex */
public final class CapcutPopupPanelProvider implements InterfaceC1335830kl0 {
    public static final CapcutPopupPanelProvider LIZIZ = new CapcutPopupPanelProvider();

    @Override // X.InterfaceC1335830kl0
    public final String getName() {
        return "capcut_panel";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    @Override // X.InterfaceC1335830kl0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.content.Context r11, android.net.Uri r12, android.content.Intent r13) {
        /*
            r10 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            androidx.fragment.app.FragmentActivity r5 = com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt.LJ(r11)
            r9 = 0
            if (r5 != 0) goto L12
            return r9
        L12:
            java.lang.String r7 = "config"
            java.lang.String r1 = r12.getQueryParameter(r7)
            r8 = 1
            if (r1 == 0) goto L26
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L26
            r0 = 0
        L22:
            r6 = 0
            if (r0 != 0) goto L53
            goto L28
        L26:
            r0 = 1
            goto L22
        L28:
            java.lang.Class<com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig> r0 = com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L32
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L32
            goto L45
        L32:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.choosepopup.CapcutPopupPanelProvider"
            java.lang.String r2 = "s"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L45:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto L4d
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
        L4d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L54
        L53:
            r2 = r6
        L54:
            com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig r2 = (com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig) r2
            if (r2 != 0) goto L65
            java.io.Serializable r2 = r13.getSerializableExtra(r7)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig r2 = (com.ss.android.ugc.aweme.choosepopup.CapcutPanelConfig) r2
            if (r2 != 0) goto L65
        L64:
            return r9
        L65:
            java.util.List r0 = r2.getItems()
            if (r0 == 0) goto L7c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7c
            kotlin.jvm.internal.ALambdaS553S0200000_28 r1 = new kotlin.jvm.internal.ALambdaS553S0200000_28
            r0 = 20
            r1.<init>(r5, r2, r0)
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LIZIZ(r1)
            return r8
        L7c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosepopup.CapcutPopupPanelProvider.LIZ(android.content.Context, android.net.Uri, android.content.Intent):boolean");
    }
}
