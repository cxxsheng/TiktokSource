package com.bytedance.locallife.host.poi.view.nearby;

import com.bytedance.locallife.aweme.groupon.guesslike.repository.GuessLikeRepository;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS148S1100000_23;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.host.poi.view.nearby.LifeFeedSaasDitoModel$doPreload$1", f = "LifeFeedSaas.kt", i = {}, l = {320}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class LifeFeedSaasDitoModel$doPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $scene;
    public int label;
    public final /* synthetic */ LifeFeedSaasDitoModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeFeedSaasDitoModel$doPreload$1(LifeFeedSaasDitoModel lifeFeedSaasDitoModel, String str, Continuation<? super LifeFeedSaasDitoModel$doPreload$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeFeedSaasDitoModel;
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeFeedSaasDitoModel$doPreload$1(this.this$0, this.$scene, continuation);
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
            GuessLikeRepository.Companion companion = GuessLikeRepository.LJI;
            LifeFeedSaasDitoModel lifeFeedSaasDitoModel = this.this$0;
            Map<String, Object> mapLJIIJJI = lifeFeedSaasDitoModel.LJIIJJI(lifeFeedSaasDitoModel.LIZ);
            ALambdaS148S1100000_23 aLambdaS148S1100000_23 = new ALambdaS148S1100000_23(this.this$0, this.$scene, 4);
            this.label = 1;
            if (companion.LIZJ(mapLJIIJJI, aLambdaS148S1100000_23, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
