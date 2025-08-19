package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C756080TeV;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$5", f = "ImCompileFlowControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ImCompileFlowControl$saveToLocalUseTask$5 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public ImCompileFlowControl$saveToLocalUseTask$5(Continuation<? super ImCompileFlowControl$saveToLocalUseTask$5> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        ImCompileFlowControl$saveToLocalUseTask$5 imCompileFlowControl$saveToLocalUseTask$5 = new ImCompileFlowControl$saveToLocalUseTask$5(continuation);
        imCompileFlowControl$saveToLocalUseTask$5.L$0 = th;
        return imCompileFlowControl$saveToLocalUseTask$5.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            C756080TeV c756080TeV = C756080TeV.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("infini ---> saveToLocalUseTask unexpected exception happend! msg: ");
            sb.append(th.getMessage());
            c756080TeV.LJ(StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
