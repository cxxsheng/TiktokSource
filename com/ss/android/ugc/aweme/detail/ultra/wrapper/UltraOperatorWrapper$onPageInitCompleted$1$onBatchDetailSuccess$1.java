package com.ss.android.ugc.aweme.detail.ultra.wrapper;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.wrapper.UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailSuccess$1", f = "UltraOperatorWrapper.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Aweme> $list;
    public int label;
    public final /* synthetic */ UltraOperatorWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailSuccess$1(List<? extends Aweme> list, UltraOperatorWrapper ultraOperatorWrapper, Continuation<? super UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailSuccess$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = ultraOperatorWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UltraOperatorWrapper$onPageInitCompleted$1$onBatchDetailSuccess$1(this.$list, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<Aweme> list = this.$list;
            if (list != null) {
                MutableSharedFlow<List<Aweme>> mutableSharedFlow = this.this$0.d;
                this.label = 1;
                if (mutableSharedFlow.emit(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
