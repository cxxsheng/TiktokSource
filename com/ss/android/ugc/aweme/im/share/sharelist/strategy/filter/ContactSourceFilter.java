package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import X.C1856560yIt;
import X.InterfaceC394340FRl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ContactSourceFilter implements InterfaceC394340FRl {
    public final String LIZ;
    public final C1856560yIt LIZIZ;

    public ContactSourceFilter(String sourceKey) {
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        this.LIZ = sourceKey;
        this.LIZIZ = new C1856560yIt();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    @Override // X.InterfaceC394340FRl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter$filterOut$1
            if (r0 == 0) goto L77
            r9 = r12
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter$filterOut$1 r9 = (com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter$filterOut$1) r9
            int r2 = r9.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L77
            int r2 = r2 - r1
            r9.label = r2
        L12:
            java.lang.Object r2 = r9.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r3 = 1
            if (r0 == 0) goto L5a
            if (r0 != r3) goto L7d
            java.lang.Object r11 = r9.L$0
            com.ss.android.ugc.aweme.im.service.model.IMContact r11 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r11
            kotlin.ResultKt.throwOnFailure(r2)
        L26:
            java.util.List r2 = (java.util.List) r2
            boolean r0 = r2 instanceof java.util.Collection
            if (r0 == 0) goto L3b
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3b
        L35:
            r3 = 0
        L36:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r0
        L3b:
            java.util.Iterator r2 = r2.iterator()
        L3f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            java.lang.String r1 = r0.getSingleId()
            java.lang.String r0 = r11.getSingleId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3f
            goto L36
        L5a:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0yIt r4 = r10.LIZIZ
            java.lang.String r5 = r10.LIZ
            r9.L$0 = r11
            r9.label = r3
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            r7 = 2147483647(0x7fffffff, float:NaN)
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            java.lang.Object r2 = r4.LIZ(r5, r6, r7, r8, r9)
            if (r2 != r1) goto L26
            return r1
        L77:
            com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter$filterOut$1 r9 = new com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter$filterOut$1
            r9.<init>(r10, r12)
            goto L12
        L7d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.ContactSourceFilter.LIZ(com.ss.android.ugc.aweme.im.service.model.IMContact, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
