package com.ss.android.ugc.aweme.diversion;

import X.InterfaceC21571319Nk;
import Y.AConsumerS131S0100000_44;
import android.net.Uri;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.ALambdaS95S1000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ReportShortChainHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036 A[PHI: r5
      0x0036: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:10:0x0031, B:6:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(X.C19NX r7) {
        /*
            java.lang.String r0 = "diversionAppConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r5 = ""
            java.lang.String r1 = r7.LIZ     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "packageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Exception -> L86
            android.app.Application r0 = X.C440190H7u.LIZ     // Catch: java.lang.Exception -> L86
            boolean r0 = com.ss.android.ugc.aweme.utils.ThirdApkUtils.isAppInstall(r0, r1)     // Catch: java.lang.Exception -> L86
            r6 = 0
            if (r0 == 0) goto L2d
            java.lang.String r5 = r7.LIZLLL     // Catch: java.lang.Exception -> L86
            X.19NJ r0 = r7.LJIIJ     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L36
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r0.LJFF     // Catch: java.lang.Exception -> L86
        L1f:
            android.net.Uri r0 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L86
            android.net.Uri$Builder r3 = r0.buildUpon()     // Catch: java.lang.Exception -> L86
            X.19NJ r2 = r7.LJIIJ     // Catch: java.lang.Exception -> L86
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Exception -> L86
            goto L38
        L2d:
            java.lang.String r5 = r7.LJI     // Catch: java.lang.Exception -> L86
            X.19NJ r0 = r7.LJIIJ     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L36
            java.util.HashMap<java.lang.String, java.lang.String> r4 = r0.LJ     // Catch: java.lang.Exception -> L86
            goto L1f
        L36:
            r4 = r6
            goto L1f
        L38:
            if (r2 == 0) goto L3b
            goto L3d
        L3b:
            r1 = r6
            goto L3f
        L3d:
            java.lang.String r1 = r2.LIZ     // Catch: java.lang.Exception -> L86
        L3f:
            java.lang.String r0 = "enter_from"
            r3.appendQueryParameter(r0, r1)     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "did"
            java.lang.String r0 = com.ss.android.common.applog.TeaAgent.getServerDeviceId()     // Catch: java.lang.Exception -> L86
            r3.appendQueryParameter(r1, r0)     // Catch: java.lang.Exception -> L86
            if (r2 == 0) goto L51
            java.lang.String r6 = r2.LIZIZ     // Catch: java.lang.Exception -> L86
        L51:
            java.lang.String r0 = "gid"
            r3.appendQueryParameter(r0, r6)     // Catch: java.lang.Exception -> L86
            if (r4 == 0) goto L7c
            java.util.Set r0 = r4.entrySet()     // Catch: java.lang.Exception -> L86
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Exception -> L86
        L60:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Exception -> L86
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Exception -> L86
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> L86
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L86
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L86
            r3.appendQueryParameter(r1, r0)     // Catch: java.lang.Exception -> L86
            goto L60
        L7c:
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L86
            return r1
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.div.rep90"
            java.lang.String r2 = "apptzlin"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.diversion.ReportShortChainHelper.LIZ(X.19NX):java.lang.String");
    }

    public static void LIZIZ(String endPoint, InterfaceC21571319Nk interfaceC21571319Nk) {
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Uri uri = Uri.parse(endPoint);
        if (uri == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getScheme());
        sb.append("://");
        sb.append(uri.getHost());
        String strRelease = StringBuilderCache.release(sb);
        ((IXiGuaLaxinApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strRelease).build().create(IXiGuaLaxinApi.class)).sendAcq(endPoint).subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS95S1000000_44(strRelease, 4), 34), new AConsumerS131S0100000_44((Function1) new ALambdaS76S1000000_25(strRelease, 1), 34));
        if (interfaceC21571319Nk != null) {
            interfaceC21571319Nk.LIZ(endPoint);
        }
    }
}
