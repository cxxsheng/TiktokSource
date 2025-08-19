package com.ss.android.ugc.aweme.topic.search.inflow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel$buildMobEventParam$2$2", f = "GeneralSearchTopicFragmentPanel.kt", i = {}, l = {531}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GeneralSearchTopicFragmentPanel$buildMobEventParam$2$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GeneralSearchTopicFragmentPanel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralSearchTopicFragmentPanel$buildMobEventParam$2$2(GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel, Continuation<? super GeneralSearchTopicFragmentPanel$buildMobEventParam$2$2> continuation) {
        super(1, continuation);
        this.this$0 = generalSearchTopicFragmentPanel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new GeneralSearchTopicFragmentPanel$buildMobEventParam$2$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = this.this$0;
            this.label = 1;
            if (generalSearchTopicFragmentPanel.A(true, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
