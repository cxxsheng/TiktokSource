package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper", f = "GenerateSmartChapterWithFlowHelper.kt", i = {0, 1}, l = {561, 590}, m = "startExtractAudio", n = {"audioPath", "outputFile"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$startExtractAudio$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$startExtractAudio$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$startExtractAudio$1> continuation) {
        super(continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(0L, this);
    }
}
