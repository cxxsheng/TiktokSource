package com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover;

import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.utils.cover.InfiniPublishVideoCoverProducer$requestRecommendCover$invokeCallback$1", f = "InfiniPublishVideoCoverProducer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class InfiniPublishVideoCoverProducer$requestRecommendCover$invokeCallback$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<RecommendCoverBean, Unit> $coverCallback;
    public final /* synthetic */ RecommendCoverBean $recommendCoverBean;
    public int label;
    public final /* synthetic */ InfiniPublishVideoCoverProducer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniPublishVideoCoverProducer$requestRecommendCover$invokeCallback$1(Function1<? super RecommendCoverBean, Unit> function1, RecommendCoverBean recommendCoverBean, InfiniPublishVideoCoverProducer infiniPublishVideoCoverProducer, Continuation<? super InfiniPublishVideoCoverProducer$requestRecommendCover$invokeCallback$1> continuation) {
        super(2, continuation);
        this.$coverCallback = function1;
        this.$recommendCoverBean = recommendCoverBean;
        this.this$0 = infiniPublishVideoCoverProducer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniPublishVideoCoverProducer$requestRecommendCover$invokeCallback$1(this.$coverCallback, this.$recommendCoverBean, this.this$0, continuation);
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
            this.$coverCallback.invoke(this.$recommendCoverBean);
            InfiniCoverCompiler infiniCoverCompiler = this.this$0.LJIJ;
            if (infiniCoverCompiler != null) {
                infiniCoverCompiler.destroy();
            }
            this.this$0.LJIJ = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
