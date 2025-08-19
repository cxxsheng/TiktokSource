package com.ss.android.ugc.aweme.lvideo.videotask.flower;

import X.C1032550crq;
import X.C832390WeI;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.flower.VideoTaskFlowerImpl$countDownCallback$1$onClick$2$1", f = "VideoTaskFlowerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class VideoTaskFlowerImpl$countDownCallback$1$onClick$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public VideoTaskFlowerImpl$countDownCallback$1$onClick$2$1(Continuation<? super VideoTaskFlowerImpl$countDownCallback$1$onClick$2$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoTaskFlowerImpl$countDownCallback$1$onClick$2$1(continuation);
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
            C832390WeI c832390WeI = VideoTaskFlowerImpl.LIZIZ.LIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("横屏打开弹窗 ");
            sb.append(VideoTaskFlowerImpl.LJ);
            c832390WeI.log(StringBuilderCache.release(sb), null);
            C1032550crq.LIZ(VideoTaskFlowerImpl.LJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
