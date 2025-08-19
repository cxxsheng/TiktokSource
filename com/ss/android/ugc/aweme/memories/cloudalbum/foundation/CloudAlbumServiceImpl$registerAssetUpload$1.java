package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$registerAssetUpload$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumServiceImpl$registerAssetUpload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ CloudAlbumServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumServiceImpl$registerAssetUpload$1(CloudAlbumServiceImpl cloudAlbumServiceImpl, Continuation<? super CloudAlbumServiceImpl$registerAssetUpload$1> continuation) {
        super(2, continuation);
        this.this$0 = cloudAlbumServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumServiceImpl$registerAssetUpload$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOn;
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
            Flow<EcTaskItem> flowLJ = CloudAlbumInnerService.LJII.LJ();
            if (flowLJ != null && (flowFlowOn = FlowKt.flowOn(flowLJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO())) != null) {
                final CloudAlbumServiceImpl cloudAlbumServiceImpl = this.this$0;
                C501180JeL.LIZ("register registerAssetUpload");
                FlowCollector flowCollector = new FlowCollector() { // from class: X.08zV
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        EcTaskItem ecTaskItem = (EcTaskItem) obj2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("registerAssetUpload onNext ");
                        sb.append(ecTaskItem.getState());
                        C501180JeL.LIZ(StringBuilderCache.release(sb));
                        if (ecTaskItem.getState() == 5) {
                            cloudAlbumServiceImpl.storeJustUploadSucceedIfNeeded();
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.L$0 = flowFlowOn;
                this.label = 1;
                if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
