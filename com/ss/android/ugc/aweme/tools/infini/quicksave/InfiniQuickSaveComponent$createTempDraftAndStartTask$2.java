package com.ss.android.ugc.aweme.tools.infini.quicksave;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$createTempDraftAndStartTask$2", f = "InfiniQuickSaveComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniQuickSaveComponent$createTempDraftAndStartTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CreationData $newCreationData;
    public int label;
    public final /* synthetic */ InfiniQuickSaveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickSaveComponent$createTempDraftAndStartTask$2(InfiniQuickSaveComponent infiniQuickSaveComponent, CreationData creationData, Continuation<? super InfiniQuickSaveComponent$createTempDraftAndStartTask$2> continuation) {
        super(2, continuation);
        this.this$0 = infiniQuickSaveComponent;
        this.$newCreationData = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniQuickSaveComponent$createTempDraftAndStartTask$2(this.this$0, this.$newCreationData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.x.setValue(this.$newCreationData);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
