package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.C08D0;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$mobVideoSafetyCheckResultAsync$$inlined$async$default$1", f = "LandscapeCacheMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeCacheMonitorKt$mobVideoSafetyCheckResultAsync$$inlined$async$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List $list$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeCacheMonitorKt$mobVideoSafetyCheckResultAsync$$inlined$async$default$1(Continuation continuation, List list) {
        super(2, continuation);
        this.$list$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeCacheMonitorKt$mobVideoSafetyCheckResultAsync$$inlined$async$default$1(continuation, this.$list$inlined);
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
            for (C08D0 c08d0 : this.$list$inlined) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("group_id", c08d0.LIZJ());
                eventMapBuilderNewBuilder.appendParam("enter_from", "landscape_feed_cache");
                eventMapBuilderNewBuilder.appendParam("type", "cache_delete");
                eventMapBuilderNewBuilder.appendParam("delete_msg", c08d0.LJ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("safety_check_recall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt", "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$mobVideoSafetyCheckResultAsync$$inlined$async$default$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "0");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
