package com.ss.android.ugc.aweme.tools.infini.flow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.ImAfterCompile", f = "ImAfterCompile.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {98, 117}, m = "createTempDraftAndStartTask", n = {"this", "creationData", "callback", "page", "actionTag", "start", "this", "creationData", "callback", "page", "actionTag", "newDraft", "newCreationData"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes2.dex */
public final class ImAfterCompile$createTempDraftAndStartTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImAfterCompile this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImAfterCompile$createTempDraftAndStartTask$1(ImAfterCompile imAfterCompile, Continuation<? super ImAfterCompile$createTempDraftAndStartTask$1> continuation) {
        super(continuation);
        this.this$0 = imAfterCompile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, this);
    }
}
