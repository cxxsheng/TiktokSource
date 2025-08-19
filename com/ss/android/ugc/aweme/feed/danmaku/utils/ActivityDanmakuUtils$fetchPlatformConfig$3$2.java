package com.ss.android.ugc.aweme.feed.danmaku.utils;

import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPlatformConfig;
import com.ss.android.ugc.aweme.feed.danmaku.pendant.ResourceManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils$fetchPlatformConfig$3$2", f = "ActivityDanmakuUtils.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ActivityDanmakuUtils$fetchPlatformConfig$3$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DanmakuPlatformConfig $it;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityDanmakuUtils$fetchPlatformConfig$3$2(DanmakuPlatformConfig danmakuPlatformConfig, Continuation<? super ActivityDanmakuUtils$fetchPlatformConfig$3$2> continuation) {
        super(2, continuation);
        this.$it = danmakuPlatformConfig;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivityDanmakuUtils$fetchPlatformConfig$3$2(this.$it, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            ResourceManager resourceManager = ResourceManager.LIZIZ;
            DanmakuPlatformConfig danmakuPlatformConfig = this.$it;
            this.label = 1;
            resourceManager.getClass();
            if (ResourceManager.LIZIZ(danmakuPlatformConfig, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
