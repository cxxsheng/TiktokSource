package com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend;

import X.C1776250wDM;
import X.C1G59;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.port.in.imagetemplate.ImageTemplateRecommendData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend.InfiniImageTemplateRecommendComponent$tryStartScanImage$1", f = "InfiniImageTemplateRecommendComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InfiniImageTemplateRecommendComponent$tryStartScanImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Long $startTime;
    public int label;
    public final /* synthetic */ InfiniImageTemplateRecommendComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniImageTemplateRecommendComponent$tryStartScanImage$1(InfiniImageTemplateRecommendComponent infiniImageTemplateRecommendComponent, Long l, Continuation<? super InfiniImageTemplateRecommendComponent$tryStartScanImage$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniImageTemplateRecommendComponent;
        this.$startTime = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniImageTemplateRecommendComponent$tryStartScanImage$1(this.this$0, this.$startTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlinx.coroutines.Job] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NoteMobUtils.LJJJJIZL();
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onModelDownloadComplete: ");
            ILASDKInitializer.LIZ.getClass();
            sb.append(ILASDKInitializer.LIZ().getReplayCache().size());
            C1G59.LIZLLL(c1776250wDM, "ImageTemplateRecommend", StringBuilderCache.release(sb));
            if (!ILASDKInitializer.LIZ().getReplayCache().isEmpty()) {
                InfiniImageTemplateRecommendComponent infiniImageTemplateRecommendComponent = this.this$0;
                Long l = this.$startTime;
                infiniImageTemplateRecommendComponent.getClass();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(infiniImageTemplateRecommendComponent.getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new InfiniImageTemplateRecommendComponent$handleModelReady$1(infiniImageTemplateRecommendComponent, objectRef, l, null), 2, null);
            } else {
                this.this$0.c.postValue(new ImageTemplateRecommendData(false, "bj_recommend", null, 4, null));
                InfiniImageTemplateRecommendMonitor.LIZIZ(false, null, null, null, -10000, "ILASDKInit error, model not download", 14);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
