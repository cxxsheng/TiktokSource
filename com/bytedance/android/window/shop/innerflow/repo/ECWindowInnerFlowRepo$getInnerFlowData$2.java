package com.bytedance.android.window.shop.innerflow.repo;

import X.AbstractC547270LRq;
import X.AbstractC608220Nmb;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowData$2", f = "ECWindowInnerFlowRepo.kt", i = {0, 1}, l = {100, 49}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class ECWindowInnerFlowRepo$getInnerFlowData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AbstractC547270LRq<List<? extends AbstractC608220Nmb>>>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ECWindowInnerFlowRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowRepo$getInnerFlowData$2(ECWindowInnerFlowRepo eCWindowInnerFlowRepo, Continuation<? super ECWindowInnerFlowRepo$getInnerFlowData$2> continuation) {
        super(2, continuation);
        this.this$0 = eCWindowInnerFlowRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECWindowInnerFlowRepo$getInnerFlowData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super AbstractC547270LRq<List<? extends AbstractC608220Nmb>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super AbstractC547270LRq<List<AbstractC608220Nmb>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super AbstractC547270LRq<List<AbstractC608220Nmb>>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00e1: INVOKE (r4 I:kotlinx.coroutines.sync.Mutex), (r5 I:java.lang.Object) INTERFACE call: kotlinx.coroutines.sync.Mutex.unlock(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:17170657), block:B:51:0x00e1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079 A[Catch: all -> 0x00e0, TRY_LEAVE, TryCatch #0 {all -> 0x00e0, blocks: (B:26:0x006d, B:27:0x0070, B:29:0x0079, B:32:0x0082, B:34:0x009b, B:38:0x00a4, B:41:0x00ad, B:42:0x00ba, B:44:0x00c0, B:46:0x00d0, B:47:0x00d4, B:13:0x0040, B:15:0x0046, B:18:0x004f, B:20:0x0053, B:23:0x005c), top: B:53:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082 A[Catch: all -> 0x00e0, TRY_ENTER, TryCatch #0 {all -> 0x00e0, blocks: (B:26:0x006d, B:27:0x0070, B:29:0x0079, B:32:0x0082, B:34:0x009b, B:38:0x00a4, B:41:0x00ad, B:42:0x00ba, B:44:0x00c0, B:46:0x00d0, B:47:0x00d4, B:13:0x0040, B:15:0x0046, B:18:0x004f, B:20:0x0053, B:23:0x005c), top: B:53:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.innerflow.repo.ECWindowInnerFlowRepo$getInnerFlowData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
