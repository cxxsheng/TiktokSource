package com.ss.android.ugc.aweme.search.performance.async.business;

import com.ss.ugc.android.cachalot.common.async.core.AsyncGlobalConfigProvider;

/* loaded from: classes15.dex */
public final class AsyncGlobalConfigImpl implements AsyncGlobalConfigProvider {
    public static volatile AsyncGlobalConfigImpl LIZ;

    public static AsyncGlobalConfigImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AsyncGlobalConfigImpl.class) {
                if (LIZ == null) {
                    LIZ = new AsyncGlobalConfigImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (((java.lang.Boolean) r1.invoke(r0)).booleanValue() != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    @Override // com.ss.ugc.android.cachalot.common.async.core.AsyncGlobalConfigProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.Object r6, X.C892570YtA r7) {
        /*
            r5 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 0
            if (r7 == 0) goto L14
            com.ss.ugc.android.cachalot.core.async.Mode r1 = r7.LIZIZ
        La:
            com.ss.ugc.android.cachalot.core.async.Mode r0 = com.ss.ugc.android.cachalot.core.async.Mode.ON_ASYNC_THREAD
            r4 = 1
            if (r1 != r0) goto L85
            java.util.List<java.lang.String> r0 = X.AnonymousClass0104.LIZIZ
            if (r0 != 0) goto L16
            return r4
        L14:
            r1 = r3
            goto La
        L16:
            com.ss.android.ugc.aweme.search.performance.async.business.AsyncGlobalConfigImpl$allowPreload$forbiddenSchema$1 r1 = new com.ss.android.ugc.aweme.search.performance.async.business.AsyncGlobalConfigImpl$allowPreload$forbiddenSchema$1
            r1.<init>()
            com.ss.android.ugc.aweme.search.performance.async.business.AsyncGlobalConfigImpl$allowPreload$forbiddenSchema$1 r1 = (com.ss.android.ugc.aweme.search.performance.async.business.AsyncGlobalConfigImpl$allowPreload$forbiddenSchema$1) r1
            boolean r0 = r6 instanceof com.ss.ugc.android.cachalot.core.model.FeedStructModel
            if (r0 == 0) goto L85
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r6 = (com.ss.ugc.android.cachalot.core.model.FeedStructModel) r6
            com.ss.ugc.android.cachalot.core.model.BusinessDataItem r0 = r6.getBusinessDataItem()
            if (r0 == 0) goto L83
            java.lang.Object r2 = r0.getData()
        L2d:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData
            if (r0 == 0) goto L80
            com.ss.android.ugc.aweme.search.model.SearchDynamicPatch r2 = (com.ss.android.ugc.aweme.search.model.SearchDynamicPatch) r2
            if (r2 == 0) goto L81
            java.lang.String r0 = r2.getSchema()
        L39:
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L57
            if (r2 == 0) goto L7e
            java.lang.String r0 = r2.getWaterfallLayoutSchema()
        L4b:
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L85
        L57:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "allowPreload: disable preload! schema1="
            r1.append(r0)
            if (r2 == 0) goto L7c
            java.lang.String r0 = r2.getSchema()
        L66:
            r1.append(r0)
            java.lang.String r0 = ", schema2="
            r1.append(r0)
            if (r2 == 0) goto L74
            java.lang.String r3 = r2.getWaterfallLayoutSchema()
        L74:
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            return r0
        L7c:
            r0 = r3
            goto L66
        L7e:
            r0 = r3
            goto L4b
        L80:
            r2 = r3
        L81:
            r0 = r3
            goto L39
        L83:
            r2 = r3
            goto L2d
        L85:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.performance.async.business.AsyncGlobalConfigImpl.LIZ(java.lang.Object, X.0YtA):boolean");
    }
}
