package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import X.C379350EnK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SingleTableQueryRemoteTask {
    public final UCTable LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public SingleTableQueryRemoteTask(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = table;
        this.LIZIZ = String.valueOf(hashCode());
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 407));
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleTableQueryRemote:");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(str);
        C379350EnK.LIZLLL(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable r8, java.util.List<java.lang.String> r9, kotlin.coroutines.Continuation<? super java.util.List<X.C379360EnL>> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1
            if (r0 == 0) goto L86
            r4 = r10
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1 r4 = (com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L86
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r6 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L40
            if (r0 != r3) goto L8c
            java.lang.Object r2 = r4.L$0
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask r2 = (com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask) r2
            kotlin.ResultKt.throwOnFailure(r6)
        L26:
            java.util.List r6 = (java.util.List) r6
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "queryWithIds, result:"
            r1.append(r0)
            int r0 = r6.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZ(r0)
            return r6
        L40:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "queryWithIds, "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", ids count:"
            r1.append(r0)
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            int r0 = r9.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.LIZ(r0)
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L6f
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L6f:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1 r1 = new com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$result$1
            r0 = 0
            r1.<init>(r7, r9, r8, r0)
            r4.L$0 = r7
            r4.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r4)
            if (r6 != r5) goto L84
            return r5
        L84:
            r2 = r7
            goto L26
        L86:
            com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1 r4 = new com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask$queryAndCacheFromRemoteWithIds$1
            r4.<init>(r7, r10)
            goto L12
        L8c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.usercenter.internal.logic.query.SingleTableQueryRemoteTask.LIZIZ(com.ss.android.ugc.aweme.usercenter.internal.model.UCTable, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
