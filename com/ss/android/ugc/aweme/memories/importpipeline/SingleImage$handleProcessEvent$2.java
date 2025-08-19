package com.ss.android.ugc.aweme.memories.importpipeline;

import X.AbstractC1387760m6l;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.importpipeline.SingleImage$handleProcessEvent$2", f = "MediaProcessState.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class SingleImage$handleProcessEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC1387760m6l $event;
    public Object L$0;
    public int label;
    public final /* synthetic */ SingleImage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleImage$handleProcessEvent$2(SingleImage singleImage, AbstractC1387760m6l abstractC1387760m6l, Continuation<? super SingleImage$handleProcessEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = singleImage;
        this.$event = abstractC1387760m6l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleImage$handleProcessEvent$2(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MaterialProcessPipeline materialProcessPipeline;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                materialProcessPipeline = (MaterialProcessPipeline) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            materialProcessPipeline = this.this$0.LIZIZ;
            Memento memento = this.$event.LIZ;
            this.L$0 = materialProcessPipeline;
            this.label = 1;
            obj = MementoExtKt.LIZLLL(memento, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        materialProcessPipeline.LIZLLL((String) obj);
        return Unit.INSTANCE;
    }
}
