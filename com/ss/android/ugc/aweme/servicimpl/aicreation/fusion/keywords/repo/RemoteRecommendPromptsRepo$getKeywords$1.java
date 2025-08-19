package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.repo.RemoteRecommendPromptsRepo", f = "RemoteRecommendPromptsRepo.kt", i = {1, 2}, l = {MotionEventCompat.AXIS_GENERIC_5, 48, 57, 60}, m = "getKeywords", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class RemoteRecommendPromptsRepo$getKeywords$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RemoteRecommendPromptsRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteRecommendPromptsRepo$getKeywords$1(RemoteRecommendPromptsRepo remoteRecommendPromptsRepo, Continuation<? super RemoteRecommendPromptsRepo$getKeywords$1> continuation) {
        super(continuation);
        this.this$0 = remoteRecommendPromptsRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
