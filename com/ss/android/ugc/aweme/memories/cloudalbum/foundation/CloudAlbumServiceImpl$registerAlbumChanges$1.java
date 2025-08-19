package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import cn.ever.cloud.sdk.entity.EcAlbumChange;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$registerAlbumChanges$1", f = "CloudAlbumServiceImpl.kt", i = {}, l = {452, 454}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CloudAlbumServiceImpl$registerAlbumChanges$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;

    public CloudAlbumServiceImpl$registerAlbumChanges$1(Continuation<? super CloudAlbumServiceImpl$registerAlbumChanges$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumServiceImpl$registerAlbumChanges$1(continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CloudAlbumInnerService cloudAlbumInnerService = CloudAlbumInnerService.LJII;
            this.label = 1;
            obj = cloudAlbumInnerService.LIZJ(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Flow flowFlowOn = FlowKt.flowOn(FlowKt.sample((Flow) obj, 2000L), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        C501180JeL.LIZ("register albumChanges");
        FlowCollector flowCollector = new FlowCollector() { // from class: X.091C
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj2, Continuation continuation) {
                EcAlbumChange ecAlbumChange = (EcAlbumChange) obj2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("albumChanges onNext albumChange: deleted: ");
                sb.append(ecAlbumChange.getDeleted());
                sb.append(" upserted: ");
                sb.append(ecAlbumChange.getUpsert());
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                EventBusWrapper.post(new C091D(true));
                return Unit.INSTANCE;
            }
        };
        this.L$0 = flowFlowOn;
        this.label = 2;
        if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
