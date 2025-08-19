package com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.logic.EcAlbumModelFetcher", f = "EcAlbumModelFetcher.kt", i = {0, 0}, l = {119, 120}, m = "fetchDataInner", n = {"onSuccess", "onFailure"}, s = {"L$0", "L$1"})
/* loaded from: classes17.dex */
public final class EcAlbumModelFetcher$fetchDataInner$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EcAlbumModelFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcAlbumModelFetcher$fetchDataInner$1(EcAlbumModelFetcher ecAlbumModelFetcher, Continuation<? super EcAlbumModelFetcher$fetchDataInner$1> continuation) {
        super(continuation);
        this.this$0 = ecAlbumModelFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
