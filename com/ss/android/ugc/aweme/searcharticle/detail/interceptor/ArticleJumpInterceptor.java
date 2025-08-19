package com.ss.android.ugc.aweme.searcharticle.detail.interceptor;

import X.C1069050doi;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ArticleJumpInterceptor implements IInterceptor {
    public static final C1069050doi Companion = new Object() { // from class: X.0doi
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getHost());
            sb.append(uri.getPath());
            return Intrinsics.areEqual(StringBuilderCache.release(sb), "article/detail");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptRoute(android.content.Context r8, com.bytedance.router.RouteIntent r9) {
        /*
            r7 = this;
            java.lang.String r6 = "ARTICLE_DETAIL_PARAMS"
            r4 = 0
            if (r9 == 0) goto L6
            goto L8
        L6:
            r1 = r4
            goto L12
        L8:
            android.content.Intent r0 = r9.getExtra()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L6
            java.io.Serializable r1 = r0.getSerializableExtra(r6)     // Catch: java.lang.Throwable -> L2d
        L12:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.article.ArticleDetailParams     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.article.ArticleDetailParams r1 = (com.ss.android.ugc.aweme.article.ArticleDetailParams) r1     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L29
        L1a:
            if (r9 == 0) goto L1d
            goto L1f
        L1d:
            r1 = r4
            goto L29
        L1f:
            android.net.Uri r0 = r9.getUri()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.article.ArticleDetailParams r1 = com.ss.android.ugc.aweme.article.ArticleDetailParamsKt.LIZIZ(r0)     // Catch: java.lang.Throwable -> L2d
        L29:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L2d
            goto L40
        L2d:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.searcharticle.de.int2.ArticleJumpInterceptor"
            java.lang.String r0 = "ointrou"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r1)
        L40:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L47
            r4 = r1
        L47:
            com.ss.android.ugc.aweme.article.ArticleDetailParams r4 = (com.ss.android.ugc.aweme.article.ArticleDetailParams) r4
            r3 = 0
            if (r4 != 0) goto L4d
            return r3
        L4d:
            if (r9 == 0) goto L5c
            android.content.Intent r0 = r9.getExtra()
            if (r0 == 0) goto L64
            boolean r1 = r0.hasExtra(r6)
            r0 = 1
            if (r1 != r0) goto L64
        L5c:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r4.setPageStartTime(r0)
            return r3
        L64:
            android.content.Intent r0 = r9.getExtra()
            if (r0 == 0) goto L6d
            r0.putExtra(r6, r4)
        L6d:
            android.content.Intent r2 = r9.getExtra()
            if (r2 == 0) goto L5c
            java.lang.String r1 = "search_params"
            java.lang.String r0 = r4.getSearchParams()
            r2.putExtra(r1, r0)
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.searcharticle.detail.interceptor.ArticleJumpInterceptor.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
