package com.ss.android.ugc.aweme.longvideo.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longvideo.utils.LongVideoNetUtils", f = "LongVideoNetUtils.kt", i = {0}, l = {73}, m = "queryNextEpisode", n = {"currentEpisodeId"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LongVideoNetUtils$queryNextEpisode$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LongVideoNetUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoNetUtils$queryNextEpisode$1(LongVideoNetUtils longVideoNetUtils, Continuation<? super LongVideoNetUtils$queryNextEpisode$1> continuation) {
        super(continuation);
        this.this$0 = longVideoNetUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
