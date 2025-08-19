package com.ss.android.ugc.aweme.groot.legacy;

import com.ss.android.ugc.aweme.groot.model.QuestionCache;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.groot.legacy.GrootFeedService$fetchQuestionnaire$1", f = "GrootFeedService.kt", i = {0}, l = {123, 125}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class GrootFeedService$fetchQuestionnaire$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends QuestionCache>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $scene;
    public final /* synthetic */ Integer $subScene;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GrootFeedService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrootFeedService$fetchQuestionnaire$1(GrootFeedService grootFeedService, int i, Integer num, Continuation<? super GrootFeedService$fetchQuestionnaire$1> continuation) {
        super(2, continuation);
        this.this$0 = grootFeedService;
        this.$scene = i;
        this.$subScene = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GrootFeedService$fetchQuestionnaire$1 grootFeedService$fetchQuestionnaire$1 = new GrootFeedService$fetchQuestionnaire$1(this.this$0, this.$scene, this.$subScene, continuation);
        grootFeedService$fetchQuestionnaire$1.L$0 = obj;
        return grootFeedService$fetchQuestionnaire$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends QuestionCache>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<QuestionCache>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<QuestionCache>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objLJIIIIZZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
            objLJIIIIZZ = ((Result) obj).m1875unboximpl();
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            GrootFeedService grootFeedService = this.this$0;
            int i2 = this.$scene;
            Integer num = this.$subScene;
            this.L$0 = flowCollector;
            this.label = 1;
            objLJIIIIZZ = grootFeedService.LJIIIIZZ(i2, num, this);
            if (objLJIIIIZZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result resultM1865boximpl = Result.m1865boximpl(objLJIIIIZZ);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
