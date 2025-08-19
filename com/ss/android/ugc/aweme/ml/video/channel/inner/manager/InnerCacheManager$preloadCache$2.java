package com.ss.android.ugc.aweme.ml.video.channel.inner.manager;

import X.C1B3Z;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadSetting;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.InnerFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.inner.manager.InnerCacheManager$preloadCache$2", f = "InnerCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class InnerCacheManager$preloadCache$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerCacheManager$preloadCache$2(Aweme aweme, Continuation<? super InnerCacheManager$preloadCache$2> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InnerCacheManager$preloadCache$2 innerCacheManager$preloadCache$2 = new InnerCacheManager$preloadCache$2(this.$aweme, continuation);
        innerCacheManager$preloadCache$2.L$0 = obj;
        return innerCacheManager$preloadCache$2;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!InnerCacheManager.LIZJ && this.$aweme != null) {
                InnerCacheManager.LIZJ = true;
                if (PreloadSetting.LIZ().LJFF()) {
                    C1B3Z c1b3z = new C1B3Z();
                    InnerFlowParams innerFlowParams = new InnerFlowParams(this.$aweme, true);
                    innerFlowParams.LIZ = true;
                    innerFlowParams.LJ(PullType.PRELOAD_LANDSCAPE);
                    FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(c1b3z.LIZIZ(innerFlowParams.LIZIZ()), AFLambdaS405S0000000_46.get$arr$(219)), coroutineScope);
                }
                C1B3Z c1b3z2 = new C1B3Z();
                InnerFlowParams innerFlowParams2 = new InnerFlowParams(this.$aweme, false);
                innerFlowParams2.LIZ = true;
                innerFlowParams2.LJ(PullType.PRELOAD_INNER);
                FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(c1b3z2.LIZIZ(innerFlowParams2.LIZIZ()), AFLambdaS405S0000000_46.get$arr$(220)), coroutineScope);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
