package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository", f = "VisualSpeechRepository.kt", i = {0, 0, 0, 0, 1, 1}, l = {114, 79}, m = "paragraphsWithLock", n = {"params", "consumer", "$this$withLock$iv", "owner$iv", "$this$withLock$iv", "owner$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class VisualSpeechRepository$paragraphsWithLock$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VisualSpeechRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechRepository$paragraphsWithLock$1(VisualSpeechRepository visualSpeechRepository, Continuation<? super VisualSpeechRepository$paragraphsWithLock$1> continuation) {
        super(continuation);
        this.this$0 = visualSpeechRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
