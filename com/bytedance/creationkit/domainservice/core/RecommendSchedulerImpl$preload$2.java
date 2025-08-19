package com.bytedance.creationkit.domainservice.core;

import X.C1758280vkN;
import X.C1874860ymP;
import X.C1875090ymm;
import X.C1875110ymo;
import X.C1875260yn3;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorImpl;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creationkit.domainservice.core.RecommendSchedulerImpl$preload$2", f = "RecommendSchedulerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class RecommendSchedulerImpl$preload$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Asset $asset;
    public final /* synthetic */ C1875110ymo $recommendTemplateTask;
    public final /* synthetic */ C1875260yn3 $requestModel;
    public int label;
    public final /* synthetic */ C1875090ymm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendSchedulerImpl$preload$2(C1875090ymm c1875090ymm, C1875260yn3 c1875260yn3, Asset asset, C1875110ymo c1875110ymo, Continuation<? super RecommendSchedulerImpl$preload$2> continuation) {
        super(2, continuation);
        this.this$0 = c1875090ymm;
        this.$requestModel = c1875260yn3;
        this.$asset = asset;
        this.$recommendTemplateTask = c1875110ymo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendSchedulerImpl$preload$2(this.this$0, this.$requestModel, this.$asset, this.$recommendTemplateTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1875090ymm c1875090ymm = this.this$0;
            List<C1875110ymo> list = c1875090ymm.LIZIZ;
            C1875260yn3 c1875260yn3 = this.$requestModel;
            Asset asset = this.$asset;
            C1875110ymo c1875110ymo = this.$recommendTemplateTask;
            synchronized (list) {
                FeatureExtractorImpl featureExtractorImpl = new FeatureExtractorImpl(c1875090ymm.LIZ, c1875260yn3.LIZ);
                MaterialFeatureBean materialFeatureBeanLIZIZ = featureExtractorImpl.LIZIZ(asset);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("task:");
                if (c1875110ymo == null) {
                    numBoxInt = null;
                } else {
                    numBoxInt = Boxing.boxInt(c1875110ymo.hashCode());
                }
                sb.append(numBoxInt);
                sb.append(",preload featureFromDB true, ");
                sb.append(asset);
                C1874860ymP.LIZJ("recommend_scheduler ", StringBuilderCache.release(sb));
                if (featureExtractorImpl.LIZJ(materialFeatureBeanLIZIZ)) {
                    C1874860ymP.LIZLLL("recommend_scheduler ", Intrinsics.stringPlus("forceReExtract, ", asset));
                    c1875090ymm.LIZLLL(asset, c1875110ymo, featureExtractorImpl);
                } else if (c1875110ymo != null) {
                    C1758280vkN c1758280vkN = (C1758280vkN) ((ConcurrentHashMap) c1875090ymm.LJ).get(c1875110ymo);
                    if (c1758280vkN != null) {
                        c1758280vkN.LIZIZ++;
                        c1758280vkN.LIZ++;
                    }
                    C1874860ymP.LIZ("recommend_scheduler ", "finish from cache,task:" + c1875110ymo.hashCode() + ", " + asset + ".resourcePath");
                    c1875110ymo.LJ(asset, materialFeatureBeanLIZIZ, true);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
