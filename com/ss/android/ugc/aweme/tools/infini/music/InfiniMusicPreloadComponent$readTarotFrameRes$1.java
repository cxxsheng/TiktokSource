package com.ss.android.ugc.aweme.tools.infini.music;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent", f = "InfiniMusicPreloadComponent.kt", i = {0}, l = {1297}, m = "readTarotFrameRes", n = {"resultFileList"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class InfiniMusicPreloadComponent$readTarotFrameRes$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniMusicPreloadComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMusicPreloadComponent$readTarotFrameRes$1(InfiniMusicPreloadComponent infiniMusicPreloadComponent, Continuation<? super InfiniMusicPreloadComponent$readTarotFrameRes$1> continuation) {
        super(continuation);
        this.this$0 = infiniMusicPreloadComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.T0(this);
    }
}
