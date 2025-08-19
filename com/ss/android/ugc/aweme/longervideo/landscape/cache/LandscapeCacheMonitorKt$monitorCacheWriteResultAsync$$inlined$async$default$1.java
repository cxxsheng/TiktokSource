package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import X.AbstractC2342608zt;
import X.C2343108zy;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeCacheMonitorKt$monitorCacheWriteResultAsync$$inlined$async$default$1", f = "LandscapeCacheMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeCacheMonitorKt$monitorCacheWriteResultAsync$$inlined$async$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $from$inlined;
    public final /* synthetic */ AbstractC2342608zt $result$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeCacheMonitorKt$monitorCacheWriteResultAsync$$inlined$async$default$1(Continuation continuation, AbstractC2342608zt abstractC2342608zt, String str) {
        super(2, continuation);
        this.$result$inlined = abstractC2342608zt;
        this.$from$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LandscapeCacheMonitorKt$monitorCacheWriteResultAsync$$inlined$async$default$1(continuation, this.$result$inlined, this.$from$inlined);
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
            C2343108zy.LIZ("landscape_feed_cache_write_result", new ALambdaS130S1100000_4(this.$result$inlined, this.$from$inlined, 22));
            MobDSLKt.LIZ("landscape_feed_cache_write_result", new ALambdaS130S1100000_4(this.$result$inlined, this.$from$inlined, 23));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
