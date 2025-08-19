package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C407880FsF;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0}, l = {136, 137}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super C407880FsF>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GenerateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1 generateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1 = new GenerateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1(this.this$0, continuation);
        generateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1.L$0 = obj;
        return generateSmartChapterWithFlowHelper$uploadAudioTosUriFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super C407880FsF> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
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
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
            generateSmartChapterWithFlowHelper.LJJ = 2;
            SmartChapterApi.Companion companion = SmartChapterApi.LIZ;
            String str = generateSmartChapterWithFlowHelper.LJII;
            String str2 = generateSmartChapterWithFlowHelper.LJIIIIZZ;
            long j = generateSmartChapterWithFlowHelper.LJIJJ;
            this.L$0 = flowCollector;
            this.label = 1;
            obj = companion.LIZJ(str, j, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
