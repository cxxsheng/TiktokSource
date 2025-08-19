package com.bytedance.creationkit.domainservice.core;

import X.C1758280vkN;
import X.C1874860ymP;
import X.C1875090ymm;
import X.C1875110ymo;
import X.C1875260yn3;
import X.InterfaceC1875050ymi;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractResult;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.creationkit.domainservice.core.RecommendSchedulerImpl$extractAssetFeature$2", f = "RecommendSchedulerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class RecommendSchedulerImpl$extractAssetFeature$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Asset $asset;
    public final /* synthetic */ InterfaceC1875050ymi $extraction;
    public final /* synthetic */ String $path;
    public final /* synthetic */ C1875110ymo $recommendTemplateTask;
    public int label;
    public final /* synthetic */ C1875090ymm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendSchedulerImpl$extractAssetFeature$2(Asset asset, C1875090ymm c1875090ymm, String str, InterfaceC1875050ymi interfaceC1875050ymi, C1875110ymo c1875110ymo, Continuation<? super RecommendSchedulerImpl$extractAssetFeature$2> continuation) {
        super(2, continuation);
        this.$asset = asset;
        this.this$0 = c1875090ymm;
        this.$path = str;
        this.$extraction = interfaceC1875050ymi;
        this.$recommendTemplateTask = c1875110ymo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendSchedulerImpl$extractAssetFeature$2(this.$asset, this.this$0, this.$path, this.$extraction, this.$recommendTemplateTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        C1875260yn3 c1875260yn3;
        FeatureExtractorConfig featureExtractorConfig;
        C1758280vkN c1758280vkN;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("extractAssetFeature[] start path:", this.$asset.getResourcePath()));
            Map<String, InterfaceC1875050ymi> map = this.this$0.LIZLLL;
            String path = this.$path;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            ((ConcurrentHashMap) map).put(path, this.$extraction);
            FeatureExtractResult featureExtractResultLIZ = this.$extraction.LIZ(this.$asset);
            if (!((ConcurrentHashMap) this.this$0.LIZJ).containsKey(this.$path)) {
                C1874860ymP.LIZIZ("recommend_scheduler ", "bimTasks no exist, maybe cancel");
                return Unit.INSTANCE;
            }
            if (featureExtractResultLIZ.isSuccess()) {
                C1874860ymP.LIZJ("recommend_scheduler ", Intrinsics.stringPlus("extract featureInfo success | Asset path: ", this.$path));
                C1875110ymo c1875110ymo = this.$recommendTemplateTask;
                if (c1875110ymo != null && (c1758280vkN = (C1758280vkN) ((ConcurrentHashMap) this.this$0.LJ).get(c1875110ymo)) != null) {
                    c1758280vkN.LIZIZ++;
                }
            } else {
                C1874860ymP.LIZIZ("recommend_scheduler ", Intrinsics.stringPlus("extract featureInfo fail | Asset path: ", this.$path));
                C1875110ymo c1875110ymo2 = this.$recommendTemplateTask;
                if (c1875110ymo2 != null && (c1875260yn3 = c1875110ymo2.LIZIZ) != null && (featureExtractorConfig = c1875260yn3.LIZ) != null && featureExtractorConfig.getIgnoreExtractError()) {
                    C1874860ymP.LIZJ("recommend_scheduler ", "extract featureInfo fail but ignore");
                } else {
                    C1875110ymo c1875110ymo3 = this.$recommendTemplateTask;
                    if (c1875110ymo3 != null && c1875110ymo3.LIZ.size() > 1) {
                        throw new Throwable(Intrinsics.stringPlus("asset > 1, extract featureInfo fail,throw Throwable ", this.$asset.getLocalId()));
                    }
                }
            }
            this.$extraction.release();
            ((ConcurrentHashMap) this.this$0.LIZJ).remove(this.$path);
            ((ConcurrentHashMap) this.this$0.LIZLLL).remove(this.$path);
            List<C1875110ymo> list = this.this$0.LIZIZ;
            String str = this.$path;
            for (C1875110ymo c1875110ymo4 : list) {
                for (Asset asset : c1875110ymo4.LIZ) {
                    if (Intrinsics.areEqual(asset, featureExtractResultLIZ.getMaterialFeatureBean().getAsset())) {
                        C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("finish bim ", str));
                        MaterialFeatureBean materialFeatureBean = featureExtractResultLIZ.getMaterialFeatureBean();
                        c1875110ymo4.LJ(asset, materialFeatureBean.copy(asset, materialFeatureBean.veFeatureInfoWrapper, materialFeatureBean.ilaFeatureInfoWrapper, materialFeatureBean.totalDuration), false);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
