package com.ss.android.ugc.aweme.familiar.card;

import X.C1019830cXK;
import X.C1025110cfq;
import X.InterfaceC1024630cf4;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class FamiliarFeedMateInserter {
    public static final FamiliarFeedMateInserter LIZ = new FamiliarFeedMateInserter();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static C1019830cXK LJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(474));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(473));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(475));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.bean.FamiliarFeed> r7, boolean r8, kotlin.coroutines.Continuation<? super X.AbstractC1023740cdd> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1
            if (r0 == 0) goto L8d
            r4 = r9
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1 r4 = (com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8d
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            java.lang.String r1 = "MateInserter"
            if (r0 == 0) goto L44
            if (r0 != r2) goto Lb4
            java.lang.Object r7 = r4.L$1
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r0 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r5)
        L2a:
            r0.getClass()
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter.LIZLLL
            java.lang.Object r2 = r3.getValue()
            X.0cXJ r2 = (X.InterfaceC1019820cXJ) r2
            r0 = 0
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r2.LIZ(r0)
            if (r4 != 0) goto L93
            java.lang.String r0 = "【1. 空态逻辑】推人数据不满足，不插入，跳出"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            X.0cde r0 = X.C1023750cde.LIZ
            return r0
        L44:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.String r0 = "【1. 空态逻辑】开始"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            if (r8 == 0) goto L56
            java.lang.String r0 = "【1. 空态逻辑】空态不响应补偿插卡，不插入，跳出"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            X.0cde r0 = X.C1023750cde.LIZ
            return r0
        L56:
            X.10iI r0 = X.C19362310iI.LIZIZ
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L66
            java.lang.String r0 = "【1. 空态逻辑】实验总开关不满足，不插入，跳出"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            X.0cde r0 = X.C1023750cde.LIZ
            return r0
        L66:
            boolean r0 = r7.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L76
            java.lang.String r0 = "【1. 空态逻辑】familiar/feed 非空，不插入，跳出"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            X.0cde r0 = X.C1023750cde.LIZ
            return r0
        L76:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.0cXJ r0 = (X.InterfaceC1019820cXJ) r0
            r4.L$0 = r6
            r4.L$1 = r7
            r4.label = r2
            java.lang.Object r0 = r0.LIZJ(r4)
            if (r0 != r3) goto L8b
            return r3
        L8b:
            r0 = r6
            goto L2a
        L8d:
            com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1 r4 = new com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1
            r4.<init>(r6, r9)
            goto L12
        L93:
            java.lang.String r0 = "【1. 空态逻辑】空态插列表"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            java.lang.String r0 = "【1. 空态逻辑】处理完成"
            com.ss.android.ugc.aweme.utils.RelationLog.i(r1, r0)
            java.lang.Object r0 = r3.getValue()
            X.0cXJ r0 = (X.InterfaceC1019820cXJ) r0
            r0.LIZLLL()
            X.0cdc r3 = new X.0cdc
            int r2 = r7.size()
            java.lang.String r1 = "rec_mate_list"
            java.lang.String r0 = "【1. 空态逻辑】"
            r3.<init>(r1, r2, r4, r0)
            return r3
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter.LIZJ(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object LIZIZ(FamiliarFeedMateInserter familiarFeedMateInserter, List list, C1019830cXK c1019830cXK, ContinuationImpl continuationImpl) {
        InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL;
        int currentPos = 0;
        if (!c1019830cXK.LIZIZ && (interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL()) != null) {
            currentPos = interfaceC1024630cf4LIZLLL.getCurrentPos();
        }
        return familiarFeedMateInserter.LIZ(list, c1019830cXK, currentPos, continuationImpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a5 A[PHI: r1 r3 r6
      0x01a5: PHI (r1v5 java.lang.Object) = (r1v3 java.lang.Object), (r1v8 java.lang.Object) binds: [B:74:0x018a, B:12:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r3v5 java.util.Iterator) = (r3v3 java.util.Iterator), (r3v9 java.util.Iterator) binds: [B:74:0x018a, B:12:0x0035] A[DONT_GENERATE, DONT_INLINE]
      0x01a5: PHI (r6v1 java.lang.Object) = (r6v10 java.lang.Object), (r6v11 java.lang.Object) binds: [B:74:0x018a, B:12:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01bb -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.List<? extends com.ss.android.ugc.aweme.feed.bean.FamiliarFeed> r20, X.C1019830cXK r21, int r22, kotlin.coroutines.Continuation<? super X.AbstractC1023740cdd> r23) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter.LIZ(java.util.List, X.0cXK, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
