package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.C1841380xuP;

/* loaded from: classes31.dex */
public final class TopDoubaoDataSource extends C1841380xuP {
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    @Override // X.C1841380xuP, com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource$getOriginList$1
            if (r0 == 0) goto L72
            r3 = r9
            com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource$getOriginList$1 r3 = (com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource$getOriginList$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L72
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r0 = 1
            if (r1 == 0) goto L66
            if (r1 != r0) goto L7d
            kotlin.ResultKt.throwOnFailure(r4)
        L22:
            java.util.List r4 = (java.util.List) r4
            r0 = 0
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r4, r0)
            com.ss.android.ugc.aweme.im.service.model.IMContact r1 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r1
            if (r1 == 0) goto L78
            boolean r7 = r1.isStickTop()
            long r5 = java.lang.System.currentTimeMillis()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vaq r0 = r0.getFlowBiz()
            java.lang.String r0 = r0.LJIIIZ()
            java.lang.Object r0 = r1.getExtra(r0)
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L64
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto L64
            long r2 = r0.longValue()
        L55:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
            long r5 = r5 - r2
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L63
            if (r7 == 0) goto L78
        L63:
            return r4
        L64:
            r2 = r5
            goto L55
        L66:
            kotlin.ResultKt.throwOnFailure(r4)
            r3.label = r0
            java.lang.Object r4 = super.LJIIJJI(r3)
            if (r4 != r2) goto L22
            return r2
        L72:
            com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource$getOriginList$1 r3 = new com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource$getOriginList$1
            r3.<init>(r8, r9)
            goto L12
        L78:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.TopDoubaoDataSource.LJIIJJI(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
