package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate;

import X.C1101460eez;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$2", f = "AutoEnterFeedPlayletEntranceButtonDelegate.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $currentCountDownInMs;
    public final /* synthetic */ long $totalCountDownInMs;
    public int label;
    public final /* synthetic */ AutoEnterFeedPlayletEntranceButtonDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$2(AutoEnterFeedPlayletEntranceButtonDelegate autoEnterFeedPlayletEntranceButtonDelegate, long j, long j2, Continuation<? super AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$2> continuation) {
        super(2, continuation);
        this.this$0 = autoEnterFeedPlayletEntranceButtonDelegate;
        this.$currentCountDownInMs = j;
        this.$totalCountDownInMs = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoEnterFeedPlayletEntranceButtonDelegate$onAutoEnterProgressChange$2(this.this$0, this.$currentCountDownInMs, this.$totalCountDownInMs, continuation);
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
            MutableSharedFlow<C1101460eez> mutableSharedFlow = this.this$0.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) Math.ceil(this.$currentCountDownInMs / 1000));
            sb.append((String) this.this$0.LJIILJJIL.getValue());
            sb.append(' ');
            C1101460eez c1101460eez = new C1101460eez(StringBuilderCache.release(sb), (String) this.this$0.LJIILL.getValue(), new ALambdaS856S0100000_25(this.this$0, 274), 1 - (this.$currentCountDownInMs / this.$totalCountDownInMs));
            this.label = 1;
            if (mutableSharedFlow.emit(c1101460eez, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
