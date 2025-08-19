package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6}, l = {909, 910, 915, 919, 934, 950, 953, 957}, m = "pollServerRecommendChapter", n = {"this", "startPollTime", "this", "chapterResponse", "startPollTime", "this", "startPollTime", "this", "startPollTime", "this", "startPollTime", "this", "startPollTime", "this"}, s = {"L$0", "J$0", "L$0", "L$1", "J$0", "L$0", "J$0", "L$0", "J$0", "L$0", "J$0", "L$0", "J$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$pollServerRecommendChapter$1> continuation) {
        super(continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(this);
    }
}
