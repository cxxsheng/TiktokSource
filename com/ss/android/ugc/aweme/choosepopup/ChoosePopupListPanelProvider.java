package com.ss.android.ugc.aweme.choosepopup;

import X.InterfaceC1335830kl0;

/* loaded from: classes22.dex */
public final class ChoosePopupListPanelProvider implements InterfaceC1335830kl0 {
    public static final ChoosePopupListPanelProvider LIZIZ = new ChoosePopupListPanelProvider();

    @Override // X.InterfaceC1335830kl0
    public final String getName() {
        return "list_panel";
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // X.InterfaceC1335830kl0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.content.Context r9, android.net.Uri r10, android.content.Intent r11) {
        /*
            r8 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            androidx.fragment.app.FragmentActivity r5 = com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt.LJ(r9)
            r7 = 0
            if (r5 != 0) goto L12
            return r7
        L12:
            java.lang.String r0 = "config"
            java.lang.String r1 = r10.getQueryParameter(r0)
            r6 = 1
            if (r1 == 0) goto L4c
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L4c
            java.lang.Class<X.0klH> r0 = X.C1336000klH.class
            java.lang.Object r2 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L2b
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L2b
            goto L3e
        L2b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.choosepopup.ChoosePopupListPanelProvider"
            java.lang.String r2 = "s"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L3e:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r0 == 0) goto L46
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
        L46:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L4d
        L4c:
            r2 = 0
        L4d:
            X.0klH r2 = (X.C1336000klH) r2
            if (r2 != 0) goto L52
            return r7
        L52:
            java.util.List r0 = r2.LIZJ()
            if (r0 == 0) goto L69
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L69
            kotlin.jvm.internal.ALambdaS553S0200000_28 r1 = new kotlin.jvm.internal.ALambdaS553S0200000_28
            r0 = 21
            r1.<init>(r5, r2, r0)
            com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt.LIZIZ(r1)
            return r6
        L69:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.choosepopup.ChoosePopupListPanelProvider.LIZ(android.content.Context, android.net.Uri, android.content.Intent):boolean");
    }
}
