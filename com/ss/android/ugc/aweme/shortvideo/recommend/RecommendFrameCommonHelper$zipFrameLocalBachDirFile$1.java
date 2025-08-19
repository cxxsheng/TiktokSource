package com.ss.android.ugc.aweme.shortvideo.recommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper", f = "RecommendFrameCommonHelper.kt", i = {}, l = {194}, m = "zipFrameLocalBachDirFile", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RecommendFrameCommonHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1(RecommendFrameCommonHelper recommendFrameCommonHelper, Continuation<? super RecommendFrameCommonHelper$zipFrameLocalBachDirFile$1> continuation) {
        super(continuation);
        this.this$0 = recommendFrameCommonHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
