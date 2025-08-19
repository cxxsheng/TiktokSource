package com.ss.android.ugc.aweme.ml.video.channel.event;

import X.C1701930uHU;
import X.C1B0L;
import X.C1B5B;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.event.SaveCacheComponent$onViewCreated$1$1", f = "SaveCacheEvent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class SaveCacheComponent$onViewCreated$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SaveCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveCacheComponent$onViewCreated$1$1(SaveCacheComponent saveCacheComponent, Continuation<? super SaveCacheComponent$onViewCreated$1$1> continuation) {
        super(2, continuation);
        this.this$0 = saveCacheComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SaveCacheComponent$onViewCreated$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SaveCacheComponent saveCacheComponent = this.this$0;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (!MLChannelCacheCategoryOpt.LIZ().LIZLLL()) {
                    MLVideoChannelCacheManager mLVideoChannelCacheManager = MLVideoChannelCacheManager.LIZ;
                    mLVideoChannelCacheManager.getClass();
                    if (!MLVideoChannelCacheManager.LIZIZ) {
                        List<C2Model> list = ((C1701930uHU) C1B5B.LIZ(saveCacheComponent.LJIIIIZZ())).LIZJ;
                        mLVideoChannelCacheManager.getClass();
                        MLVideoChannelCacheManager.LJI("", true, false, list);
                    }
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            RecommendByPlayProgressStrategy.LJ();
            C1B0L.LIZJ();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
