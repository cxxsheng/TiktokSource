package com.ss.android.ugc.aweme.feed.visual_speech.repo;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository", f = "VisualSpeechRepository.kt", i = {0, 0, 1, 2}, l = {85, 94, 94, BalanceExecutionNormalHighType0.ID}, m = "paragraphsInternal", n = {"params", "consumer", "consumer", "consumer"}, s = {"L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes5.dex */
public final class VisualSpeechRepository$paragraphsInternal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VisualSpeechRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechRepository$paragraphsInternal$1(VisualSpeechRepository visualSpeechRepository, Continuation<? super VisualSpeechRepository$paragraphsInternal$1> continuation) {
        super(continuation);
        this.this$0 = visualSpeechRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
