package com.ss.android.ugc.aweme.feed.danmaku.utils;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils$tryRefreshPlatformConfig$1", f = "ActivityDanmakuUtils.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ActivityDanmakuUtils$tryRefreshPlatformConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ActivityDanmakuUtils$tryRefreshPlatformConfig$1(Continuation<? super ActivityDanmakuUtils$tryRefreshPlatformConfig$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivityDanmakuUtils$tryRefreshPlatformConfig$1(continuation);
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
            ActivityDanmakuUtils activityDanmakuUtils = ActivityDanmakuUtils.LIZ;
            this.label = 1;
            if (activityDanmakuUtils.LIZ(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ActivityDanmakuUtils activityDanmakuUtils2 = ActivityDanmakuUtils.LIZ;
        ActivityDanmakuUtils.LJI = null;
        return Unit.INSTANCE;
    }
}
