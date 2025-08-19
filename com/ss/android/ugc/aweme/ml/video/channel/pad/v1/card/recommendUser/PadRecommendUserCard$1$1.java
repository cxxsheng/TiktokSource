package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser;

import X.C1700560uFH;
import androidx.core.view.MotionEventCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser.PadRecommendUserCard$1$1", f = "PadRecommendUserCard.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PadRecommendUserCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1700560uFH $event;
    public int label;
    public final /* synthetic */ PadRecommendUserCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRecommendUserCard$1$1(PadRecommendUserCard padRecommendUserCard, C1700560uFH c1700560uFH, Continuation<? super PadRecommendUserCard$1$1> continuation) {
        super(2, continuation);
        this.this$0 = padRecommendUserCard;
        this.$event = c1700560uFH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadRecommendUserCard$1$1(this.this$0, this.$event, continuation);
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
            MutableStateFlow<C1700560uFH> mutableStateFlow = this.this$0.g;
            C1700560uFH c1700560uFH = this.$event;
            this.label = 1;
            if (mutableStateFlow.emit(c1700560uFH, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
