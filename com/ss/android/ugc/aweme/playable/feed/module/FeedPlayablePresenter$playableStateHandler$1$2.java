package com.ss.android.ugc.aweme.playable.feed.module;

import X.C19IA;
import X.InterfaceC21407218jL;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$playableStateHandler$1$2", f = "FeedPlayablePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class FeedPlayablePresenter$playableStateHandler$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedPlayablePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPlayablePresenter$playableStateHandler$1$2(FeedPlayablePresenter feedPlayablePresenter, Continuation<? super FeedPlayablePresenter$playableStateHandler$1$2> continuation) {
        super(2, continuation);
        this.this$0 = feedPlayablePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPlayablePresenter$playableStateHandler$1$2(this.this$0, continuation);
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
            InterfaceC21407218jL interfaceC21407218jL = this.this$0.x;
            if (interfaceC21407218jL != null) {
                interfaceC21407218jL.stop();
            }
            this.this$0.o0();
            boolean z = C19IA.LIZ;
            C19IA.LJ = 2;
            this.this$0.U(false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
