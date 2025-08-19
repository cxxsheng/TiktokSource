package com.ss.android.ugc.aweme.im.picker.business.migrate.datasource;

import X.C0MRR;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class DoubaoDataSource extends C0MRR<IMContact> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(402));

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    @Override // X.C0MRR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(kotlin.coroutines.Continuation<? super kotlin.Result<? extends java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource$onLoad$1
            if (r0 == 0) goto L3a
            r4 = r6
            com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource$onLoad$1 r4 = (com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource$onLoad$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L3a
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L26
            if (r0 != r1) goto L40
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            kotlin.Result.m1866constructorimpl(r3)
            return r3
        L26:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlin.Lazy r0 = r5.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource r0 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource) r0
            r4.label = r1
            java.lang.Object r3 = r0.LJIIJJI(r4)
            if (r3 != r2) goto L22
            return r2
        L3a:
            com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource$onLoad$1 r4 = new com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource$onLoad$1
            r4.<init>(r5, r6)
            goto L12
        L40:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.DoubaoDataSource.LJI(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
