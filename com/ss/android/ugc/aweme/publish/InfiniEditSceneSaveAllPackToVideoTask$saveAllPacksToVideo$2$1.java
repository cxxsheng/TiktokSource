package com.ss.android.ugc.aweme.publish;

import X.AbstractC752550TXe;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {267, 271, 277, 289}, m = "invokeSuspend", n = {"$this$launch", "downloadEffectJob", "compileJob", "start", "$this$launch", "downloadEffectJob", "compileJob", "start", "$this$launch", "downloadEffectJob", "start"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
public final class InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<AbstractC752550TXe> $cont;
    public final /* synthetic */ CreationData $creationData;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1(CancellableContinuation<? super AbstractC752550TXe> cancellableContinuation, InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, CreationData creationData, Continuation<? super InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1> continuation) {
        super(2, continuation);
        this.$cont = cancellableContinuation;
        this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
        this.$creationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1 infiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1 = new InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1(this.$cont, this.this$0, this.$creationData, continuation);
        infiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1.L$0 = obj;
        return infiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0178  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$saveAllPacksToVideo$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
