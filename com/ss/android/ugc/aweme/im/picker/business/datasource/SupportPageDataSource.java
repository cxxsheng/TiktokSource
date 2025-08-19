package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.AbstractC1840950xti;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes31.dex */
public abstract class SupportPageDataSource<T> extends AbstractC1840950xti<T> {
    @Override // X.AbstractC1836530xma
    public Object LIZLLL(int i, Continuation<? super List<? extends IMContact>> continuation) {
        return LJIIJ(this, i, continuation);
    }

    public abstract Object LJIIJJI(int i, int i2, Continuation<? super List<? extends T>> continuation);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> java.lang.Object LJIIJ(com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource<T> r5, int r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r7) {
        /*
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource$getData$1
            if (r0 == 0) goto L57
            r4 = r7
            com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource$getData$1 r4 = (com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource$getData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L43
            if (r0 != r1) goto L5d
            int r6 = r4.I$0
            java.lang.Object r5 = r4.L$0
            X.0xti r5 = (X.AbstractC1840950xti) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            java.util.List r3 = (java.util.List) r3
            r0 = 0
            kotlin.Pair r1 = r5.LJIIIZ(r6, r0, r3)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            java.lang.Object r1 = r1.getSecond()
            int r0 = r5.LIZJ
            int r0 = r0 + r2
            r5.LIZJ = r0
            return r1
        L43:
            kotlin.ResultKt.throwOnFailure(r3)
            int r0 = r5.LIZJ
            int r0 = r0 + 1
            r4.L$0 = r5
            r4.I$0 = r6
            r4.label = r1
            java.lang.Object r3 = r5.LJIIJJI(r6, r0, r4)
            if (r3 != r2) goto L28
            return r2
        L57:
            com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource$getData$1 r4 = new com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource$getData$1
            r4.<init>(r5, r7)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource.LJIIJ(com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
