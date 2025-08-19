package com.ss.android.ugc.aweme.tools.infini.recommend;

import X.C1875430ynK;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.recommend.InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$1", f = "InfiniRecommendFrameComponent.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Job $job;
    public int label;
    public final /* synthetic */ InfiniRecommendFrameComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$1(Job job, InfiniRecommendFrameComponent infiniRecommendFrameComponent, Continuation<? super InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$1> continuation) {
        super(2, continuation);
        this.$job = job;
        this.this$0 = infiniRecommendFrameComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniRecommendFrameComponent$buildStringFromMaterialFeatureBeanList$1(this.$job, this.this$0, continuation);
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
            long longValue = ABManager.getInstance().getLongValue(true, "local_tarot_extract_feature_timeout", 31744, 30000L);
            this.label = 1;
            if (DelayKt.delay(longValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.$job.isActive()) {
            Job.DefaultImpls.cancel$default(this.$job, (CancellationException) null, 1, (Object) null);
            ToolsLogUtil.e(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "buildStringFromMaterialFeatureBeanList timeout or failed");
            this.this$0.j.postValue(null);
            this.this$0.s0().getData().addOrReplaceLocalFeature(null);
            this.this$0.l.postValue(new C1875430ynK(false, new ArrayList(), ""));
        }
        return Unit.INSTANCE;
    }
}
