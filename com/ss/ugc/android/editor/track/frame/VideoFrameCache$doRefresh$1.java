package com.ss.ugc.android.editor.track.frame;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.ugc.android.editor.track.frame.VideoFrameCache", f = "VideoFrameCache.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {153}, m = "doRefresh", n = {"this", "from", "tasksWatcher", "loadCachesDuration", "loadFramesDuration", "requestsDetail", "receiverCommendTime", "onlyRefreshFile", "startTaskTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "Z$0", "J$1"})
/* loaded from: classes6.dex */
public final class VideoFrameCache$doRefresh$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public boolean Z$0;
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
        return this.this$0.LJ(0L, null, false, this);
    }
}
