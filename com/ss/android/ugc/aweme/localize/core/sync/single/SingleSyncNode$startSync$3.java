package com.ss.android.ugc.aweme.localize.core.sync.single;

import X.C376740Ej7;
import X.C376820EjF;
import X.C377040Ejb;
import androidx.core.view.MotionEventCompat;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$startSync$3", f = "SingleSyncNode.kt", i = {0, 0}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {"$this$coroutineScope", "table"}, s = {"L$0", "L$2"})
/* loaded from: classes54.dex */
public final class SingleSyncNode$startSync$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $failTables;
    public final /* synthetic */ Ref.IntRef $fullSyncCount;
    public final /* synthetic */ Ref.IntRef $netCount;
    public final /* synthetic */ C376820EjF $planNodeResp;
    public final /* synthetic */ C377040Ejb $successSyncNodeResp;
    public final /* synthetic */ List<String> $successTables;
    public final /* synthetic */ C376740Ej7 $syncContext;
    public final /* synthetic */ List<String> $tables;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ SingleSyncNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncNode$startSync$3(List<String> list, Ref.IntRef intRef, Ref.IntRef intRef2, C377040Ejb c377040Ejb, List<String> list2, List<String> list3, C376740Ej7 c376740Ej7, SingleSyncNode singleSyncNode, C376820EjF c376820EjF, Continuation<? super SingleSyncNode$startSync$3> continuation) {
        super(2, continuation);
        this.$tables = list;
        this.$netCount = intRef;
        this.$fullSyncCount = intRef2;
        this.$successSyncNodeResp = c377040Ejb;
        this.$successTables = list2;
        this.$failTables = list3;
        this.$syncContext = c376740Ej7;
        this.this$0 = singleSyncNode;
        this.$planNodeResp = c376820EjF;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SingleSyncNode$startSync$3 singleSyncNode$startSync$3 = new SingleSyncNode$startSync$3(this.$tables, this.$netCount, this.$fullSyncCount, this.$successSyncNodeResp, this.$successTables, this.$failTables, this.$syncContext, this.this$0, this.$planNodeResp, continuation);
        singleSyncNode$startSync$3.L$0 = obj;
        return singleSyncNode$startSync$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e A[PHI: r4 r13
      0x008e: PHI (r4v1 java.util.Iterator<java.lang.String>) = (r4v0 java.util.Iterator<java.lang.String>), (r4v2 java.util.Iterator<java.lang.String>) binds: [B:20:0x0081, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r13v2 kotlinx.coroutines.CoroutineScope) = (r13v1 kotlinx.coroutines.CoroutineScope), (r13v3 kotlinx.coroutines.CoroutineScope) binds: [B:20:0x0081, B:15:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00c1 -> B:6:0x001e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r8 = r20
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r3 = r19
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L81
            if (r0 != r1) goto Lc4
            java.lang.Object r9 = r3.L$2
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r4 = r3.L$1
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r13 = r3.L$0
            kotlinx.coroutines.CoroutineScope r13 = (kotlinx.coroutines.CoroutineScope) r13
            kotlin.ResultKt.throwOnFailure(r8)
        L1e:
            X.0Ejc r8 = (X.C377050Ejc) r8
            kotlin.jvm.internal.Ref$IntRef r6 = r3.$netCount
            int r5 = r6.element
            int r0 = r8.LIZJ
            int r5 = r5 + r0
            r6.element = r5
            X.0Ej8 r6 = r8.LIZIZ
            r7 = 0
            if (r6 == 0) goto L3a
            boolean r0 = r6.LJFF
            if (r0 != r1) goto L3a
            kotlin.jvm.internal.Ref$IntRef r5 = r3.$fullSyncCount
            int r0 = r5.element
            int r0 = r0 + 1
            r5.element = r0
        L3a:
            boolean r0 = r8.LIZ
            if (r0 == 0) goto L6a
            X.0Ejb r0 = r3.$successSyncNodeResp
            X.0Ejc r5 = new X.0Ejc
            r5.<init>(r1, r9, r6)
            r0.getClass()
            java.util.List<X.0Ejc> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r5)
            java.util.List<java.lang.String> r0 = r3.$successTables
            r0.add(r9)
        L54:
            X.0Ej7 r0 = r3.$syncContext
            boolean r0 = X.C376720Ej5.LIZ(r0)
            if (r0 == 0) goto L8e
            X.0EjS r2 = com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog.LIZ()
            X.0EjL r1 = X.C376880EjL.LIZIZ
            java.lang.String r0 = "stage:uid change, stop sync"
            r2.LIZ(r1, r0)
        L67:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6a:
            X.0Ejb r0 = r3.$successSyncNodeResp
            X.0Ejc r5 = new X.0Ejc
            r5.<init>(r7, r9, r6)
            r0.getClass()
            java.util.List<X.0Ejc> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r5)
            java.util.List<java.lang.String> r0 = r3.$failTables
            r0.add(r9)
            goto L54
        L81:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r13 = r3.L$0
            kotlinx.coroutines.CoroutineScope r13 = (kotlinx.coroutines.CoroutineScope) r13
            java.util.List<java.lang.String> r0 = r3.$tables
            java.util.Iterator r4 = r0.iterator()
        L8e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r9 = r4.next()
            java.lang.String r9 = (java.lang.String) r9
            kotlinx.coroutines.CoroutineDispatcher r14 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            r12 = 0
            com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$startSync$3$ret$1 r7 = new com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$startSync$3$ret$1
            com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode r8 = r3.this$0
            X.0Ej7 r10 = r3.$syncContext
            X.0EjF r11 = r3.$planNodeResp
            r7.<init>(r8, r9, r10, r11, r12)
            r17 = 2
            r15 = r12
            r16 = r7
            r18 = r12
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r13, r14, r15, r16, r17, r18)
            r3.L$0 = r13
            r3.L$1 = r4
            r3.L$2 = r9
            r3.label = r1
            java.lang.Object r8 = r0.await(r3)
            if (r8 != r2) goto L1e
            return r2
        Lc4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncNode$startSync$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
