package com.ss.android.ugc.aweme.tools.infini.music;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent", f = "InfiniMusicPreloadComponent.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {1311, 1316, 1705}, m = "getCloudFeature", n = {"creationIdKey", "startTime", "creationIdKey", "resultFileList", "startTime", "creationIdKey", "resultFileList", "requestParams", "startTime"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes10.dex */
public final class InfiniMusicPreloadComponent$getCloudFeature$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniMusicPreloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicPreloadComponent$getCloudFeature$1(InfiniMusicPreloadComponent infiniMusicPreloadComponent, Continuation<? super InfiniMusicPreloadComponent$getCloudFeature$1> continuation) {
        super(continuation);
        this.this$0 = infiniMusicPreloadComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.z0(this);
    }
}
