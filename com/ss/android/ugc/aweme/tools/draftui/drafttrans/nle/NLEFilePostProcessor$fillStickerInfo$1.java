package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEFilePostProcessor", f = "NLEFilePostProcessor.kt", i = {0}, l = {48}, m = "fillStickerInfo", n = {"draft"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class NLEFilePostProcessor$fillStickerInfo$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NLEFilePostProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEFilePostProcessor$fillStickerInfo$1(NLEFilePostProcessor nLEFilePostProcessor, Continuation<? super NLEFilePostProcessor$fillStickerInfo$1> continuation) {
        super(continuation);
        this.this$0 = nLEFilePostProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
