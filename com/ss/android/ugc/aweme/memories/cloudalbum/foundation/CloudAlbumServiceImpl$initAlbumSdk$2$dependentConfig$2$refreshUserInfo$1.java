package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2", f = "CloudAlbumServiceImpl.kt", i = {}, l = {376}, m = "refreshUserInfo", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1(CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2 cloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2, Continuation<? super CloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2$refreshUserInfo$1> continuation) {
        super(continuation);
        this.this$0 = cloudAlbumServiceImpl$initAlbumSdk$2$dependentConfig$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.refreshUserInfo(this);
    }
}
