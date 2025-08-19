package com.ss.android.ugc.aweme.memories.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.MusicDownloadHelperImpl", f = "MusicDownloadHelperImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {194, 53}, m = "downloadMusic", n = {"this", "musicID", "$this$withLock_u24default$iv", "this", "musicID", "$this$withLock_u24default$iv", "start"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes24.dex */
public final class MusicDownloadHelperImpl$downloadMusic$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MusicDownloadHelperImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicDownloadHelperImpl$downloadMusic$1(MusicDownloadHelperImpl musicDownloadHelperImpl, Continuation<? super MusicDownloadHelperImpl$downloadMusic$1> continuation) {
        super(continuation);
        this.this$0 = musicDownloadHelperImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
