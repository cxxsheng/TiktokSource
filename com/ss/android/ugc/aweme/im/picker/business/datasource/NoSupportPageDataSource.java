package com.ss.android.ugc.aweme.im.picker.business.datasource;

import X.AbstractC1840950xti;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes31.dex */
public abstract class NoSupportPageDataSource<T> extends AbstractC1840950xti<T> {
    public List<? extends T> LJ;

    @Override // X.AbstractC1836530xma
    public Object LIZLLL(int i, Continuation<? super List<? extends IMContact>> continuation) {
        return LJIIJ(this, i, continuation);
    }

    public abstract Object LJIIJJI(Continuation<? super List<? extends T>> continuation);

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIL(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$initFinalData$1
            if (r0 == 0) goto L4f
            r4 = r6
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$initFinalData$1 r4 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$initFinalData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L38
            if (r0 != r1) goto L55
            java.lang.Object r2 = r4.L$1
            X.0xti r2 = (X.AbstractC1840950xti) r2
            java.lang.Object r1 = r4.L$0
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource r1 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource) r1
            kotlin.ResultKt.throwOnFailure(r3)
        L2a:
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r3)
            r2.LJIIIIZZ(r0)
            r1.LJ = r0
        L35:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            kotlin.ResultKt.throwOnFailure(r3)
            java.util.List<? extends T> r0 = r5.LJ
            if (r0 != 0) goto L35
            r4.L$0 = r5
            r4.L$1 = r5
            r4.label = r1
            java.lang.Object r3 = r5.LJIIJJI(r4)
            if (r3 != r2) goto L4c
            return r2
        L4c:
            r1 = r5
            r2 = r5
            goto L2a
        L4f:
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$initFinalData$1 r4 = new com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$initFinalData$1
            r4.<init>(r5, r6)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource.LJIIL(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> java.lang.Object LJIIJ(com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource<T> r5, int r6, kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.im.service.model.IMContact>> r7) {
        /*
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$getData$1
            if (r0 == 0) goto L41
            r4 = r7
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$getData$1 r4 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$getData$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L41
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L31
            if (r1 != r0) goto L63
            int r6 = r4.I$0
            java.lang.Object r5 = r4.L$0
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource r5 = (com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource) r5
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            java.util.List<? extends T> r1 = r5.LJ
            if (r1 != 0) goto L47
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L31:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r5
            r4.I$0 = r6
            r4.label = r0
            java.lang.Object r0 = r5.LJIIL(r4)
            if (r0 != r2) goto L28
            return r2
        L41:
            com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$getData$1 r4 = new com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource$getData$1
            r4.<init>(r5, r7)
            goto L12
        L47:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r5.LIZJ
            int r0 = r0 + 1
            kotlin.Pair r2 = r5.LJIIIZ(r6, r0, r1)
            java.lang.Object r0 = r2.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            java.lang.Object r0 = r2.getSecond()
            r5.LIZJ = r1
            return r0
        L63:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource.LJIIJ(com.ss.android.ugc.aweme.im.picker.business.datasource.NoSupportPageDataSource, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
