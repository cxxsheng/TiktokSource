package com.bytedance.locallife.aweme.groupon.guesslike.contain.play;

import X.InterfaceC972570bJ6;
import androidx.core.view.MotionEventCompat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy$onResume$1$1", f = "GuessLikeFeedPlayStrategy.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GuessLikeFeedPlayStrategy$onResume$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GuessLikeFeedPlayStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeFeedPlayStrategy$onResume$1$1(GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy, Continuation<? super GuessLikeFeedPlayStrategy$onResume$1$1> continuation) {
        super(2, continuation);
        this.this$0 = guessLikeFeedPlayStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GuessLikeFeedPlayStrategy$onResume$1$1(this.this$0, continuation);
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.getClass();
        Iterator it = ((ArrayList) this.this$0.LIZJ).iterator();
        while (it.hasNext()) {
            if (!((InterfaceC972570bJ6) it.next()).LIZIZ()) {
                return Unit.INSTANCE;
            }
        }
        Iterator it2 = ((ArrayList) this.this$0.LIZJ).iterator();
        while (it2.hasNext()) {
            ((InterfaceC972570bJ6) it2.next()).LIZ();
        }
        this.this$0.LIZLLL(true);
        this.this$0.LIZLLL = null;
        return Unit.INSTANCE;
    }
}
