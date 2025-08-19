package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.NLEAVTransfer", f = "NLEAVTransfer.kt", i = {0}, l = {49}, m = "convertAVInfo", n = {"avTracks"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class NLEAVTransfer$convertAVInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NLEAVTransfer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NLEAVTransfer$convertAVInfo$1(NLEAVTransfer nLEAVTransfer, Continuation<? super NLEAVTransfer$convertAVInfo$1> continuation) {
        super(continuation);
        this.this$0 = nLEAVTransfer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
