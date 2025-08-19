package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import X.C0LUB;
import X.C1842130xvc;
import X.C1842140xvd;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CombineConverter<StartType, MiddleType, EndType> implements C0LUB<StartType, EndType> {
    public final C0LUB<StartType, MiddleType> LIZ;
    public final C0LUB<MiddleType, EndType> LIZIZ;

    public CombineConverter(C1842140xvd middleConverter, C1842130xvc endConverter) {
        Intrinsics.checkNotNullParameter(middleConverter, "middleConverter");
        Intrinsics.checkNotNullParameter(endConverter, "endConverter");
        this.LIZ = middleConverter;
        this.LIZIZ = endConverter;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // X.C0LUB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0LUJ r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertAfter$1
            if (r0 == 0) goto L57
            r5 = r8
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertAfter$1 r5 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertAfter$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L34
            if (r0 == r1) goto L28
            if (r0 != r2) goto L5d
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r7 = r5.L$1
            X.0LUJ r7 = (X.C0LUJ) r7
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter r0 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L47
        L34:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0LUB<StartType, MiddleType> r0 = r6.LIZ
            r5.L$0 = r6
            r5.L$1 = r7
            r5.label = r1
            java.lang.Object r0 = r0.LIZIZ(r7, r5)
            if (r0 != r3) goto L46
            return r3
        L46:
            r0 = r6
        L47:
            X.0LUB<MiddleType, EndType> r1 = r0.LIZIZ
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.label = r2
            java.lang.Object r0 = r1.LIZIZ(r7, r5)
            if (r0 != r3) goto L25
            return r3
        L57:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertAfter$1 r5 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertAfter$1
            r5.<init>(r6, r8)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter.LIZIZ(X.0LUJ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // X.C0LUB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C0LUJ r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertBefore$1
            if (r0 == 0) goto L57
            r5 = r8
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertBefore$1 r5 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertBefore$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L34
            if (r0 == r1) goto L28
            if (r0 != r2) goto L5d
            kotlin.ResultKt.throwOnFailure(r4)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            java.lang.Object r7 = r5.L$1
            X.0LUJ r7 = (X.C0LUJ) r7
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter r0 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter) r0
            kotlin.ResultKt.throwOnFailure(r4)
            goto L47
        L34:
            kotlin.ResultKt.throwOnFailure(r4)
            X.0LUB<StartType, MiddleType> r0 = r6.LIZ
            r5.L$0 = r6
            r5.L$1 = r7
            r5.label = r1
            java.lang.Object r0 = r0.LIZJ(r7, r5)
            if (r0 != r3) goto L46
            return r3
        L46:
            r0 = r6
        L47:
            X.0LUB<MiddleType, EndType> r1 = r0.LIZIZ
            r0 = 0
            r5.L$0 = r0
            r5.L$1 = r0
            r5.label = r2
            java.lang.Object r0 = r1.LIZJ(r7, r5)
            if (r0 != r3) goto L25
            return r3
        L57:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertBefore$1 r5 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convertBefore$1
            r5.<init>(r6, r8)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter.LIZJ(X.0LUJ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    @Override // X.C0LUB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0LUJ r8, StartType r9, kotlin.coroutines.Continuation<? super EndType> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convert$1
            if (r0 == 0) goto L53
            r6 = r10
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convert$1 r6 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convert$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L53
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L26
            if (r0 == r3) goto L3a
            if (r0 != r4) goto L59
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            return r1
        L26:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0LUB<MiddleType, EndType> r2 = r7.LIZIZ
            X.0LUB<StartType, MiddleType> r0 = r7.LIZ
            r6.L$0 = r2
            r6.L$1 = r8
            r6.label = r3
            java.lang.Object r1 = r0.LIZ(r8, r9, r6)
            if (r1 != r5) goto L45
            return r5
        L3a:
            java.lang.Object r8 = r6.L$1
            X.0LUJ r8 = (X.C0LUJ) r8
            java.lang.Object r2 = r6.L$0
            X.0LUB r2 = (X.C0LUB) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L45:
            r0 = 0
            r6.L$0 = r0
            r6.L$1 = r0
            r6.label = r4
            java.lang.Object r1 = r2.LIZ(r8, r1, r6)
            if (r1 != r5) goto L25
            return r5
        L53:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convert$1 r6 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter$convert$1
            r6.<init>(r7, r10)
            goto L12
        L59:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineConverter.LIZ(X.0LUJ, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
