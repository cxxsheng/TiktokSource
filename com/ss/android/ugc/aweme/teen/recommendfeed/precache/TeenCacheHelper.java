package com.ss.android.ugc.aweme.teen.recommendfeed.precache;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class TeenCacheHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(268));
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static String LIZIZ(String str) {
        String strLIZ;
        if (TextUtils.isEmpty(str) || (strLIZ = LIZ(true)) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(File.separator);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(boolean r6) {
        /*
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
            java.lang.String r3 = r0.getAbsolutePath()
            r5 = 0
            if (r3 != 0) goto L12
            return r5
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = java.io.File.separator
            java.lang.String r1 = "teenFeedCache"
            java.lang.String r0 = "items"
            java.lang.String r2 = O.O.C(r3, r2, r1, r2, r0)
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L3b
            if (r0 != 0) goto L35
            if (r6 == 0) goto L39
            boolean r0 = r1.mkdirs()     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L39
        L35:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L3b
            goto L4e
        L39:
            r2 = r5
            goto L35
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.te.rec6.pre9.tee4"
            java.lang.String r2 = "gcaitdirpat"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L4e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto L55
            r5 = r2
        L55:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenCacheHelper.LIZ(boolean):java.lang.String");
    }
}
