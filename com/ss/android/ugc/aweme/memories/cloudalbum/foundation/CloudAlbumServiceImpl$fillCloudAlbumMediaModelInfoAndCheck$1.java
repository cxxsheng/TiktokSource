package com.ss.android.ugc.aweme.memories.cloudalbum.foundation;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl", f = "CloudAlbumServiceImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {659, 717}, m = "fillCloudAlbumMediaModelInfoAndCheck", n = {"mediaModels", "ecMedias", "checker", "id", "checkPatchSize", "ecMedias", "checker", "checked", "id", "checkPatchSize"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes5.dex */
public final class CloudAlbumServiceImpl$fillCloudAlbumMediaModelInfoAndCheck$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CloudAlbumServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumServiceImpl$fillCloudAlbumMediaModelInfoAndCheck$1(CloudAlbumServiceImpl cloudAlbumServiceImpl, Continuation<? super CloudAlbumServiceImpl$fillCloudAlbumMediaModelInfoAndCheck$1> continuation) {
        super(continuation);
        this.this$0 = cloudAlbumServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, 0, null, null, this);
    }
}
