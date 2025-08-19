package com.ss.android.ugc.aweme.social.infini;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser", f = "InfiniEditComposerIntentParser.kt", i = {0, 0, 1, 1}, l = {72, 75}, m = "doParse", n = {"this", "$this$doParse_u24lambda_u240", "this", "$this$doParse_u24lambda_u240"}, s = {"L$0", "L$2", "L$0", "L$2"})
/* loaded from: classes5.dex */
public final class InfiniEditComposerIntentParser$doParse$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniEditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniEditComposerIntentParser$doParse$1(InfiniEditComposerIntentParser infiniEditComposerIntentParser, Continuation<? super InfiniEditComposerIntentParser$doParse$1> continuation) {
        super(continuation);
        this.this$0 = infiniEditComposerIntentParser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
