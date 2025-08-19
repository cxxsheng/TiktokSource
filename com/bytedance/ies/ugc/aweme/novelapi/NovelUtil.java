package com.bytedance.ies.ugc.aweme.novelapi;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes52.dex */
public final class NovelUtil {
    public static final NovelUtil INSTANCE = new NovelUtil();

    private final String getThemeColor(Context context) {
        Object objCreateFailure;
        try {
            String hexString = Integer.toHexString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
            new StringBuilder();
            Intrinsics.checkNotNull(hexString);
            objCreateFailure = O.C(StringsKt___StringsKt.takeLast(hexString, 6), StringsKt___StringsKt.dropLast(hexString, 6));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.nov1.NovelUtil", "gthecol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.net.Uri appendThemeParaToUrl(android.net.Uri r10, android.content.Context r11) {
        /*
            r9 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r6 = "url"
            java.lang.String r1 = r10.getQueryParameter(r6)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L17
            return r10
        L17:
            java.lang.String r5 = java.net.URLDecoder.decode(r1)
            r8 = 0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L57
            java.lang.String r2 = "container_bgcolor="
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r2, r8, r1, r0)     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L65
            java.lang.String r3 = r9.getThemeColor(r11)     // Catch: java.lang.Throwable -> L57
            if (r3 == 0) goto L65
            android.net.Uri r0 = android.net.Uri.parse(r5)     // Catch: java.lang.Throwable -> L57
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "container_bgcolor"
            android.net.Uri$Builder r2 = r1.appendQueryParameter(r0, r3)     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = "enable_immersion_keyboard_control"
            java.lang.String r0 = "0"
            android.net.Uri$Builder r1 = r2.appendQueryParameter(r1, r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "status_bar_color"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r3)     // Catch: java.lang.Throwable -> L57
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L57
            r7 = 1
            java.lang.String r5 = r0.toString()     // Catch: java.lang.Throwable -> L55
            goto L66
        L55:
            r4 = move-exception
            goto L59
        L57:
            r4 = move-exception
            r7 = 0
        L59:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.nov1.NovelUtil"
            java.lang.String r0 = "appendThemeParaToUrl"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            goto L66
        L65:
            r7 = 0
        L66:
            if (r7 == 0) goto Lbc
            android.net.Uri$Builder r0 = r10.buildUpon()
            android.net.Uri$Builder r7 = r0.clearQuery()
            java.util.Set r1 = r10.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r1.iterator()
        L88:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r2 = r3.next()
            int r1 = r8 + 1
            if (r8 >= 0) goto L99
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L99:
            java.lang.String r2 = (java.lang.String) r2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
            if (r0 == 0) goto Laa
            android.net.Uri$Builder r0 = r7.appendQueryParameter(r6, r5)
        La5:
            r4.add(r0)
            r8 = r1
            goto L88
        Laa:
            java.lang.String r0 = r10.getQueryParameter(r2)
            android.net.Uri$Builder r0 = r7.appendQueryParameter(r2, r0)
            goto La5
        Lb3:
            android.net.Uri r10 = r7.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)
        Lbc:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.novelapi.NovelUtil.appendThemeParaToUrl(android.net.Uri, android.content.Context):android.net.Uri");
    }
}
