package com.ss.android.ugc.aweme.feed.danmaku.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils", f = "ActivityDanmakuUtils.kt", i = {}, l = {177}, m = "fetchPlatformConfig", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ActivityDanmakuUtils$fetchPlatformConfig$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ActivityDanmakuUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityDanmakuUtils$fetchPlatformConfig$1(ActivityDanmakuUtils activityDanmakuUtils, Continuation<? super ActivityDanmakuUtils$fetchPlatformConfig$1> continuation) {
        super(continuation);
        this.this$0 = activityDanmakuUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
