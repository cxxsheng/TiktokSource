package com.ixigua.create.publish.video.coverpick.other;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.other.VideoFrameCache", f = "VideoFrameCache.kt", i = {0}, l = {98}, m = "doRefresh", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class VideoFrameCache$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VideoFrameCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFrameCache$doRefresh$1(VideoFrameCache videoFrameCache, Continuation<? super VideoFrameCache$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = videoFrameCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
