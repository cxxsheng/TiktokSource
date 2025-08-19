package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GK4;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationNewComponent$startGenerating$2$requestBlock$1", f = "InfiniAICreationNewComponent.kt", i = {}, l = {621}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniAICreationNewComponent$startGenerating$2$requestBlock$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0GK4>, Object> {
    public final /* synthetic */ boolean $shouldUpdatePacksAfterRequest;
    public int label;
    public final /* synthetic */ InfiniAICreationNewComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniAICreationNewComponent$startGenerating$2$requestBlock$1(InfiniAICreationNewComponent infiniAICreationNewComponent, boolean z, Continuation<? super InfiniAICreationNewComponent$startGenerating$2$requestBlock$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniAICreationNewComponent;
        this.$shouldUpdatePacksAfterRequest = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniAICreationNewComponent$startGenerating$2$requestBlock$1(this.this$0, this.$shouldUpdatePacksAfterRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0GK4> continuation) {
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
            InfiniAICreationNewComponent infiniAICreationNewComponent = this.this$0;
            boolean z = this.$shouldUpdatePacksAfterRequest;
            this.label = 1;
            obj = infiniAICreationNewComponent.X0(z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
