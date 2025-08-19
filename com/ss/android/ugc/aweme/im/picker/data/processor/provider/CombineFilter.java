package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import X.C0LU9;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CombineFilter<DataType> implements C0LU9<DataType> {
    public final List<C0LU9<DataType>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public CombineFilter(List<? extends C0LU9<? super DataType>> filters) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.LIZ = filters;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // X.C0LU9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0LUJ r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterBefore$1
            if (r0 == 0) goto L4d
            r4 = r7
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterBefore$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterBefore$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L43
            if (r0 != r2) goto L56
            java.lang.Object r0 = r4.L$1
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r6 = r4.L$0
            X.0LUJ r6 = (X.C0LUJ) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r0.next()
            X.0LU9 r1 = (X.C0LU9) r1
            r4.L$0 = r6
            r4.L$1 = r0
            r4.label = r2
            java.lang.Object r1 = r1.LIZIZ(r6, r4)
            if (r1 != r3) goto L2a
            return r3
        L43:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List<X.0LU9<DataType>> r0 = r5.LIZ
            java.util.Iterator r0 = r0.iterator()
            goto L2a
        L4d:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterBefore$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterBefore$1
            r4.<init>(r5, r7)
            goto L12
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter.LIZIZ(X.0LUJ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    @Override // X.C0LU9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C0LUJ r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterAfter$1
            if (r0 == 0) goto L4d
            r4 = r7
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterAfter$1 r4 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterAfter$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L43
            if (r0 != r2) goto L56
            java.lang.Object r0 = r4.L$1
            java.util.Iterator r0 = (java.util.Iterator) r0
            java.lang.Object r6 = r4.L$0
            X.0LUJ r6 = (X.C0LUJ) r6
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r0.next()
            X.0LU9 r1 = (X.C0LU9) r1
            r4.L$0 = r6
            r4.L$1 = r0
            r4.label = r2
            java.lang.Object r1 = r1.LIZLLL(r6, r4)
            if (r1 != r3) goto L2a
            return r3
        L43:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.List<X.0LU9<DataType>> r0 = r5.LIZ
            java.util.Iterator r0 = r0.iterator()
            goto L2a
        L4d:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterAfter$1 r4 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filterAfter$1
            r4.<init>(r5, r7)
            goto L12
        L53:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter.LIZLLL(X.0LUJ, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[PHI: r1 r7 r8
      0x0051: PHI (r1v2 java.util.Iterator) = (r1v1 java.util.Iterator), (r1v3 java.util.Iterator) binds: [B:21:0x004d, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r7v1 X.0LUJ) = (r7v0 X.0LUJ), (r7v2 X.0LUJ) binds: [B:21:0x004d, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r8v1 DataType) = (r8v0 DataType), (r8v2 DataType) binds: [B:21:0x004d, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0069 -> B:11:0x002c). Please report as a decompilation issue!!! */
    @Override // X.C0LU9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C0LUJ r7, DataType r8, kotlin.coroutines.Continuation<? super java.lang.Boolean> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filter$1
            if (r0 == 0) goto L6c
            r5 = r9
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filter$1 r5 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filter$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6c
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L3a
            if (r0 != r2) goto L72
            java.lang.Object r1 = r5.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r8 = r5.L$1
            java.lang.Object r7 = r5.L$0
            X.0LUJ r7 = (X.C0LUJ) r7
            kotlin.ResultKt.throwOnFailure(r4)
        L2c:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 != 0) goto L51
            r2 = 0
        L35:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            return r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.List<X.0LU9<DataType>> r1 = r6.LIZ
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L4d
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4d
            goto L35
        L4d:
            java.util.Iterator r1 = r1.iterator()
        L51:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r1.next()
            X.0LU9 r0 = (X.C0LU9) r0
            r5.L$0 = r7
            r5.L$1 = r8
            r5.L$2 = r1
            r5.label = r2
            java.lang.Object r4 = r0.LIZ(r7, r8, r5)
            if (r4 != r3) goto L2c
            return r3
        L6c:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filter$1 r5 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$filter$1
            r5.<init>(r6, r9)
            goto L12
        L72:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter.LIZ(X.0LUJ, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    @Override // X.C0LU9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C0LUJ r7, java.util.List<? extends DataType> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$onDataAccepted$1
            if (r0 == 0) goto L53
            r5 = r9
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$onDataAccepted$1 r5 = (com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$onDataAccepted$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L53
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L49
            if (r0 != r2) goto L5c
            java.lang.Object r1 = r5.L$2
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r8 = r5.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r7 = r5.L$0
            X.0LUJ r7 = (X.C0LUJ) r7
            kotlin.ResultKt.throwOnFailure(r4)
        L2e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r0 = r1.next()
            X.0LU9 r0 = (X.C0LU9) r0
            r5.L$0 = r7
            r5.L$1 = r8
            r5.L$2 = r1
            r5.label = r2
            java.lang.Object r0 = r0.LIZJ(r7, r8, r5)
            if (r0 != r3) goto L2e
            return r3
        L49:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.List<X.0LU9<DataType>> r0 = r6.LIZ
            java.util.Iterator r1 = r0.iterator()
            goto L2e
        L53:
            com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$onDataAccepted$1 r5 = new com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter$onDataAccepted$1
            r5.<init>(r6, r9)
            goto L12
        L59:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter.LIZJ(X.0LUJ, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
