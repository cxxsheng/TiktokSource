package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEDraftTransfer", f = "NLEDraftTransfer.kt", i = {0, 0, 0, 0}, l = {130}, m = "transferByAwemeDraft", n = {"this", "draft", "nEditor", "nModel"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes11.dex */
public final class NLEDraftTransfer$transferByAwemeDraft$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NLEDraftTransfer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEDraftTransfer$transferByAwemeDraft$1(NLEDraftTransfer nLEDraftTransfer, Continuation<? super NLEDraftTransfer$transferByAwemeDraft$1> continuation) {
        super(continuation);
        this.this$0 = nLEDraftTransfer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, false, this);
    }
}
