package com.ss.android.ugc.aweme.serviceimpl;

import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverMobBean;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.serviceimpl.CreativeEditServiceImpl$getRecommendCoverByServer$5$3", f = "CreativeEditServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CreativeEditServiceImpl$getRecommendCoverByServer$5$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, RecommendCoverBean, Unit> $callback;
    public final /* synthetic */ String $createId;
    public final /* synthetic */ RecommendCoverMobBean $mobBean;
    public final /* synthetic */ Ref.IntRef $realDuration;
    public final /* synthetic */ RecommendCoverBean $recommendCoverBean;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreativeEditServiceImpl$getRecommendCoverByServer$5$3(RecommendCoverBean recommendCoverBean, String str, RecommendCoverMobBean recommendCoverMobBean, Function2<? super Boolean, ? super RecommendCoverBean, Unit> function2, Ref.IntRef intRef, Continuation<? super CreativeEditServiceImpl$getRecommendCoverByServer$5$3> continuation) {
        super(2, continuation);
        this.$recommendCoverBean = recommendCoverBean;
        this.$createId = str;
        this.$mobBean = recommendCoverMobBean;
        this.$callback = function2;
        this.$realDuration = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CreativeEditServiceImpl$getRecommendCoverByServer$5$3(this.$recommendCoverBean, this.$createId, this.$mobBean, this.$callback, this.$realDuration, continuation);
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
            this.$recommendCoverBean.setCreateId(this.$createId);
            ArrayList<String> arrayList = AICoverManager.LIZ;
            AICoverManager.LIZIZ.put(this.$createId, this.$recommendCoverBean);
            CreativeEditServiceImpl.LJJLIIIJJI(this.$callback, this.$createId, this.$realDuration, true, this.$recommendCoverBean, this.$mobBean);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
