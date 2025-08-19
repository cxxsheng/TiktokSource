package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService", f = "CloudAlbumInnerService.kt", i = {0, 0, 0, 1, 1, 2, 2, 3}, l = {414, 417, 417, 419}, m = "resumeAllUploadTasks", n = {"this", "onSuccess", "onFailure", "onSuccess", "onFailure", "onFailure", "$this$onSuccess$iv", "$this$onFailure$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes49.dex */
public final class CloudAlbumInnerService$resumeAllUploadTasks$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumInnerService$resumeAllUploadTasks$1(CloudAlbumInnerService cloudAlbumInnerService, Continuation<? super CloudAlbumInnerService$resumeAllUploadTasks$1> continuation) {
        super(continuation);
        this.this$0 = cloudAlbumInnerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIJIIJIL(null, null, this);
    }
}
