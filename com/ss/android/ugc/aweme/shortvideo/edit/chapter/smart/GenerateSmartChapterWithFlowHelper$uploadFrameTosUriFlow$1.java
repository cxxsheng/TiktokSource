package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 1}, l = {145, 148, 151}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super C407880FsF>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1 generateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1 = new GenerateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1(this.this$0, continuation);
        generateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$uploadFrameTosUriFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            flowCollector = (FlowCollector) this.L$0;
            if (SmartChapterOptExperiment.LIZ()) {
                SmartChapterApi.Companion companion = SmartChapterApi.LIZ;
                GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
                String str = generateSmartChapterWithFlowHelper.LJII;
                long j = generateSmartChapterWithFlowHelper.LJIJJ;
                this.L$0 = flowCollector;
                this.label = 1;
                objLIZLLL = companion.LIZLLL(str, null, j, true, this);
                if (objLIZLLL == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                SmartChapterApi.Companion companion2 = SmartChapterApi.LIZ;
                GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper2 = this.this$0;
                String str2 = generateSmartChapterWithFlowHelper2.LJII;
                List<String> list = generateSmartChapterWithFlowHelper2.LJIIIZ;
                long j2 = generateSmartChapterWithFlowHelper2.LJIJJ;
                this.L$0 = flowCollector;
                this.label = 2;
                objLIZLLL = companion2.LIZLLL(str2, list, j2, false, this);
                if (objLIZLLL == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        this.L$0 = null;
        this.label = 3;
        if (flowCollector.emit(objLIZLLL, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
