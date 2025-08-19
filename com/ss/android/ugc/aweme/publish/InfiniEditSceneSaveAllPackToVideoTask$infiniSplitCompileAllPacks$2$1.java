package com.ss.android.ugc.aweme.publish;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1", f = "InfiniEditSceneSaveAllPackToVideoTask.kt", i = {}, l = {311, 313}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Boolean> $cont;
    public final /* synthetic */ CreationData $creationData;
    public final /* synthetic */ Ref.IntRef $taskSize;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ InfiniEditSceneSaveAllPackToVideoTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1(CreationData creationData, CancellableContinuation<? super Boolean> cancellableContinuation, Ref.IntRef intRef, InfiniEditSceneSaveAllPackToVideoTask infiniEditSceneSaveAllPackToVideoTask, Continuation<? super InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1> continuation) {
        super(2, continuation);
        this.$creationData = creationData;
        this.$cont = cancellableContinuation;
        this.$taskSize = intRef;
        this.this$0 = infiniEditSceneSaveAllPackToVideoTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1(this.$creationData, this.$cont, this.$taskSize, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00e5 -> B:7:0x0026). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniEditSceneSaveAllPackToVideoTask$infiniSplitCompileAllPacks$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
