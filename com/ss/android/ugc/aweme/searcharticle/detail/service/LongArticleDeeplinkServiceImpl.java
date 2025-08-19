package com.ss.android.ugc.aweme.searcharticle.detail.service;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.article.ILongArticleDeeplinkService;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class LongArticleDeeplinkServiceImpl implements ILongArticleDeeplinkService {
    public static volatile LongArticleDeeplinkServiceImpl LIZ;

    public static LongArticleDeeplinkServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (LongArticleDeeplinkServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LongArticleDeeplinkServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            if (new JSONObject(new JSONObject(str).optString("extra_str", "")).optInt("media_type", 0) == 43) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.searcharticle.de.se.LongArticleDeeplinkServiceImpl", "pushBodyHasArticleFlag", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    @Override // com.ss.android.ugc.aweme.article.ILongArticleDeeplinkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent LIZ(android.content.Context r10, android.net.Uri r11, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "c.s.a.u.aw.searcharticle.de.se.LongArticleDeeplinkServiceImpl"
            r8 = 1
            r2 = 0
            r7 = 0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = r11.getHost()     // Catch: java.lang.Exception -> L64
            r1.append(r0)     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = r11.getPath()     // Catch: java.lang.Exception -> L64
            r1.append(r0)     // Catch: java.lang.Exception -> L64
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L64
            java.lang.String r1 = "aweme/detail"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r6, r1, r7, r0, r2)     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L6d
            java.lang.String r0 = "push_extra"
            java.lang.String r0 = r11.getQueryParameter(r0)     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L59
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L50
            r1.<init>(r0)     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = "media_type"
            int r1 = r1.optInt(r0)     // Catch: java.lang.Exception -> L50
            r0 = 43
            if (r1 != r0) goto L59
            r1 = 1
            goto L5a
        L50:
            r1 = move-exception
            java.lang.String r0 = "uriHasArticleFlag"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)     // Catch: java.lang.Exception -> L64
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Exception -> L64
        L59:
            r1 = 0
        L5a:
            boolean r0 = LIZJ(r13)     // Catch: java.lang.Exception -> L64
            if (r1 != 0) goto L62
            if (r0 == 0) goto L6d
        L62:
            r0 = 1
            goto L6e
        L64:
            r1 = move-exception
            java.lang.String r0 = "isLongArticle"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L6d:
            r0 = 0
        L6e:
            if (r0 == 0) goto La9
            java.lang.String r3 = r11.getLastPathSegment()
            java.lang.String r0 = "commentId"
            java.lang.String r2 = r11.getQueryParameter(r0)
            if (r2 == 0) goto L83
            int r0 = r2.length()
            if (r0 == 0) goto L83
            r8 = 0
        L83:
            if (r8 == 0) goto L8b
            java.lang.String r0 = "cid"
            java.lang.String r2 = r11.getQueryParameter(r0)
        L8b:
            X.0drM r1 = X.C1070840drb.LIZ(r10)
            X.0drK r0 = new X.0drK
            r0.<init>()
            r0.LIZJ = r2
            com.ss.android.ugc.aweme.article.ArticleDetailParams r0 = r0.LIZ(r3)
            r1.LIZ(r0)
            com.bytedance.router.SmartRoute r0 = r1.LIZ
            android.content.Intent r1 = r0.buildIntent()
            java.lang.String r0 = "buildIntent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        La9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.service.LongArticleDeeplinkServiceImpl.LIZ(android.content.Context, android.net.Uri, java.lang.String, java.lang.String):android.content.Intent");
    }
}
