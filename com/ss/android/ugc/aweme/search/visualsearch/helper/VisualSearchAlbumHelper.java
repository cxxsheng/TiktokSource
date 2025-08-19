package com.ss.android.ugc.aweme.search.visualsearch.helper;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes5.dex */
public final class VisualSearchAlbumHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(890));

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0053: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17104979), block:B:24:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZ(android.net.Uri r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = 0
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJJLI(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            if (r0 == 0) goto L25
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            java.io.InputStream r5 = r0.openInputStream(r7)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(r5)     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L52
            goto L2e
        L23:
            r4 = move-exception
            goto L39
        L25:
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L37
            goto L2f
        L2e:
            r6 = r5
        L2f:
            if (r6 == 0) goto L34
            r6.close()
        L34:
            return r0
        L35:
            r0 = move-exception
            goto L54
        L37:
            r4 = move-exception
            r5 = r6
        L39:
            java.lang.String r3 = "c.s.a.u.aw.sea.vis1.h.vis34"
            java.lang.String r2 = "gbitfor4uri"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L52
            X.0YaY r1 = X.C881030YaY.LIZ     // Catch: java.lang.Throwable -> L52
            java.lang.String r0 = "VisualSearchImageGuide"
            r1.report(r0, r6, r4)     // Catch: java.lang.Throwable -> L52
            if (r5 == 0) goto L51
            r5.close()
            return r6
        L51:
            return r6
        L52:
            r0 = move-exception
            r6 = r5
        L54:
            if (r6 == 0) goto L59
            r6.close()
        L59:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.visualsearch.helper.VisualSearchAlbumHelper.LIZ(android.net.Uri):android.graphics.Bitmap");
    }
}
