package com.bytedance.locallife.aweme.groupon.guesslike.contain.play;

import X.C991040bmt;
import X.InterfaceC991150bn4;
import android.util.Range;
import java.util.PriorityQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy$onFailed$1$1", f = "GuessLikeFeedPlayStrategy.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GuessLikeFeedPlayStrategy$onFailed$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC991150bn4 $player;
    public int label;
    public final /* synthetic */ GuessLikeFeedPlayStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeFeedPlayStrategy$onFailed$1$1(GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy, InterfaceC991150bn4 interfaceC991150bn4, Continuation<? super GuessLikeFeedPlayStrategy$onFailed$1$1> continuation) {
        super(2, continuation);
        this.this$0 = guessLikeFeedPlayStrategy;
        this.$player = interfaceC991150bn4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GuessLikeFeedPlayStrategy$onFailed$1$1(this.this$0, this.$player, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC991150bn4 interfaceC991150bn4;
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
            if (DelayKt.delay(300L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GuessLikeFeedPlayStrategy guessLikeFeedPlayStrategy = this.this$0;
        int i2 = guessLikeFeedPlayStrategy.LJFF + 1;
        guessLikeFeedPlayStrategy.LJFF = i2;
        if (i2 >= 3) {
            while (true) {
                C991040bmt c991040bmt = (C991040bmt) ((PriorityQueue) this.this$0.LIZ).peek();
                if (c991040bmt == null || (interfaceC991150bn4 = c991040bmt.a) == null || interfaceC991150bn4.LJIL()) {
                    break;
                }
                this.this$0.LIZ.remove();
            }
            this.this$0.LJIIIZ(this.$player, new Range<>(Boxing.boxFloat(0.0f), Boxing.boxFloat(0.0f)));
            this.this$0.LJFF = 0;
        }
        this.this$0.LIZLLL(false);
        this.this$0.LIZLLL = null;
        return Unit.INSTANCE;
    }
}
