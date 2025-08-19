package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEFilePostProcessorExtKt", f = "NLEFilePostProcessorExt.kt", i = {0, 0, 0}, l = {348}, m = "fillTextStickerInfo", n = {"$this$fillTextStickerInfo", "it", "textData"}, s = {"L$0", "L$2", "L$3"})
/* loaded from: classes11.dex */
public final class NLEFilePostProcessorExtKt$fillTextStickerInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;

    public NLEFilePostProcessorExtKt$fillTextStickerInfo$1(Continuation<? super NLEFilePostProcessorExtKt$fillTextStickerInfo$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NLEFilePostProcessorExtKt.LIZIZ(null, this);
    }
}
