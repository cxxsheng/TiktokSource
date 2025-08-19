package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 3, 3}, l = {611, 621, 630, 635}, m = "startExtractFrame", n = {"this", "lifecycleScope", "extractFrameSize", "this", "lifecycleScope", "extractFrameSize", "startExtractFrameTime", "this", "startExtractFrameTime", "this", "responses"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0", "L$0", "J$0", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$startExtractFrame$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$startExtractFrame$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$startExtractFrame$1> continuation) {
        super(continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(null, 0L, 0, 0, 0, this);
    }
}
