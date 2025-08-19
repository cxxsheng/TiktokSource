package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import X.C501180JeL;
import cn.ever.cloud.sdk.entity.EcTask;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService$uploadMediasForAlbum$uploadTaskExisted$1", f = "CloudAlbumInnerService.kt", i = {0}, l = {920}, m = "invokeSuspend", n = {"taskExisted"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class CloudAlbumInnerService$uploadMediasForAlbum$uploadTaskExisted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Pair<Long, String> $album;
    public Object L$0;
    public int label;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumInnerService$uploadMediasForAlbum$uploadTaskExisted$1(Pair<Long, String> pair, CloudAlbumInnerService cloudAlbumInnerService, Continuation<? super CloudAlbumInnerService$uploadMediasForAlbum$uploadTaskExisted$1> continuation) {
        super(2, continuation);
        this.$album = pair;
        this.this$0 = cloudAlbumInnerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CloudAlbumInnerService$uploadMediasForAlbum$uploadTaskExisted$1(this.$album, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Ref.BooleanRef booleanRef;
        Flow flowFlowOn;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Upload In MediaChoose [uploadMediasForAlbum]: AddTaskStateObserver for albumId: ");
            sb.append(this.$album.getFirst().longValue());
            C501180JeL.LIZ(StringBuilderCache.release(sb));
            booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Flow<EcTask> flowLJFF = this.this$0.LJFF(this.$album.getFirst().longValue());
            if (flowLJFF != null) {
                Pair<Long, String> pair = this.$album;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Upload In MediaChoose [uploadMediasForAlbum]: AddTaskStateObserver getUploadApi()?.getTaskState return for albumId: ");
                sb2.append(pair.getFirst().longValue());
                sb2.append(" apply take 1");
                C501180JeL.LIZ(StringBuilderCache.release(sb2));
                flowFlowOn = FlowKt.flowOn(FlowKt.take(flowLJFF, 1), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
            } else {
                flowFlowOn = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Upload In MediaChoose [uploadMediasForAlbum]: AddTaskStateObserver for albumId: ");
            sb3.append(this.$album.getFirst().longValue());
            sb3.append(" take 1 applied, start collect");
            C501180JeL.LIZ(StringBuilderCache.release(sb3));
            if (flowFlowOn != null) {
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Kam
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        EcTask ecTask = (EcTask) obj2;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Upload In MediaChoose [uploadMediasForAlbum]: collect EcTask, state: ");
                        sb4.append(ecTask.getState());
                        sb4.append(", taskKey: ");
                        sb4.append(ecTask.getTaskKey());
                        C501180JeL.LIZ(StringBuilderCache.release(sb4));
                        C524480Kap c524480Kap = EcTaskStatus.Companion;
                        int state = ecTask.getState();
                        c524480Kap.getClass();
                        if (C524480Kap.LIZ(state) == EcTaskStatus.IDLE) {
                            booleanRef.element = false;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.L$0 = booleanRef;
                this.label = 1;
                if (flowFlowOn.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Upload In MediaChoose [uploadMediasForAlbum]: collect EcTask for ");
        sb4.append(this.$album.getFirst().longValue());
        sb4.append(" taskExisted: ");
        sb4.append(booleanRef.element);
        sb4.append(" to return result");
        C501180JeL.LIZ(StringBuilderCache.release(sb4));
        return Boxing.boxBoolean(booleanRef.element);
    }
}
