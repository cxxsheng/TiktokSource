package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge;

import com.bytedance.im.core.model.Message;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.merge.NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1", f = "NewMergeSendMsgPipeline.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1 extends SuspendLambda implements Function2<List<? extends Message>, Continuation<? super Boolean>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1(Continuation<? super NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1 newMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1 = new NewMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1(continuation);
        newMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1.L$0 = obj;
        return newMergeSendMsgPipeline$procedureInMonitor$1$1$messages$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends Message> list, Continuation<? super Boolean> continuation) {
        return invoke2((List<Message>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<Message> list, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.L$0 != null) {
                z = true;
            } else {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
