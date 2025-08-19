package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import cn.ever.cloud.sdk.EverCloudSdk;
import cn.ever.cloud.sdk.api.UserApi;
import cn.ever.cloud.sdk.entity.EpUser;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$registerAlbumChanges$1;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$registerAssetUpload$1;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.CloudAlbumUploadStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$registerUserInconsistent$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {483}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumServiceImpl$registerUserInconsistent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ CloudAlbumServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumServiceImpl$registerUserInconsistent$1(CloudAlbumServiceImpl cloudAlbumServiceImpl, Continuation<? super CloudAlbumServiceImpl$registerUserInconsistent$1> continuation) {
        super(2, continuation);
        this.this$0 = cloudAlbumServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumServiceImpl$registerUserInconsistent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserApi userApi;
        Flow<Pair<EpUser, EpUser>> flowUserInconsistent;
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
            EverCloudSdk everCloudSdk = CloudAlbumServiceImpl.LJI;
            if (everCloudSdk != null && (userApi = everCloudSdk.getUserApi()) != null && (flowUserInconsistent = userApi.userInconsistent()) != null && (flowFlowOn = FlowKt.flowOn(flowUserInconsistent, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO())) != null) {
                final CloudAlbumServiceImpl cloudAlbumServiceImpl = this.this$0;
                C501180JeL.LIZ("register userInconsistent");
                FlowCollector flowCollector = new FlowCollector() { // from class: X.091E
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        C501180JeL.LIZ("userInconsistent onNext");
                        EventBusWrapper.post(new C091D(true));
                        cloudAlbumServiceImpl.getClass();
                        GlobalScope globalScope = GlobalScope.INSTANCE;
                        BuildersKt__Builders_commonKt.launch$default(globalScope, null, null, new CloudAlbumServiceImpl$registerAlbumChanges$1(null), 3, null);
                        CloudAlbumServiceImpl cloudAlbumServiceImpl2 = cloudAlbumServiceImpl;
                        cloudAlbumServiceImpl2.getClass();
                        BuildersKt__Builders_commonKt.launch$default(globalScope, null, null, new CloudAlbumServiceImpl$registerAssetUpload$1(cloudAlbumServiceImpl2, null), 3, null);
                        cloudAlbumServiceImpl.storeUploadSucceed(CloudAlbumUploadStatus.Never.INSTANCE.getValue());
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
