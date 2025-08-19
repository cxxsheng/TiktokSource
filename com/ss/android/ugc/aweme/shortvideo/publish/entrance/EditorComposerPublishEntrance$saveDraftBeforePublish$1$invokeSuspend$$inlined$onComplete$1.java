package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1", f = "EditorComposerPublishEntrance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Object $it;
    public final /* synthetic */ Runnable $onFinish$inlined;
    public int label;
    public final /* synthetic */ EditorComposerPublishEntrance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1(Object obj, Continuation continuation, EditorComposerPublishEntrance editorComposerPublishEntrance, Runnable runnable) {
        super(2, continuation);
        this.$it = obj;
        this.this$0 = editorComposerPublishEntrance;
        this.$onFinish$inlined = runnable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1(this.$it, continuation, this.this$0, this.$onFinish$inlined);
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
            this.this$0.LIZ();
            this.$onFinish$inlined.run();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
