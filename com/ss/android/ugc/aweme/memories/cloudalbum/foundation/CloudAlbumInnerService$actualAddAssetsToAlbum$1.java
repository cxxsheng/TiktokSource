package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumInnerService", f = "CloudAlbumInnerService.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 3}, l = {812, 817, 819, 822}, m = "actualAddAssetsToAlbum", n = {"this", "ecMedias", "onSuccess", "onFailure", "albumId", "this", "onSuccess", "onFailure", "albumId", "onFailure", "$this$onSuccess$iv", "$this$onFailure$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$0"})
/* loaded from: classes49.dex */
public final class CloudAlbumInnerService$actualAddAssetsToAlbum$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CloudAlbumInnerService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumInnerService$actualAddAssetsToAlbum$1(CloudAlbumInnerService cloudAlbumInnerService, Continuation<? super CloudAlbumInnerService$actualAddAssetsToAlbum$1> continuation) {
        super(continuation);
        this.this$0 = cloudAlbumInnerService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0L, null, null, null, this);
    }
}
