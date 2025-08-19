package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService", f = "CloudAlbumInnerService.kt", i = {0, 0, 0, 0, 0, 2, 2, 3, 3, 4}, l = {352, 356, 359, 359, 361}, m = "deleteAssets", n = {"this", "albumId", "assetsIdList", "onSuccess", "onFailure", "onSuccess", "onFailure", "onFailure", "$this$onSuccess$iv", "$this$onFailure$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes49.dex */
public final class CloudAlbumInnerService$deleteAssets$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumInnerService$deleteAssets$1(CloudAlbumInnerService cloudAlbumInnerService, Continuation<? super CloudAlbumInnerService$deleteAssets$1> continuation) {
        super(continuation);
        this.this$0 = cloudAlbumInnerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILLIIL(null, null, null, null, this);
    }
}
