package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C679720Qed;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.flow.EditorCompileFlowControl", f = "EditorCompileFlowControl.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {145, 165}, m = "createTempDraftAndStartTask", n = {"this", "creationData", "actionParams", "callback", "useDraftDirFilePath", "start", "this", "creationData", "actionParams", "callback", "newDraft", "newCreationData"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes9.dex */
public final class EditorCompileFlowControl$createTempDraftAndStartTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C679720Qed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorCompileFlowControl$createTempDraftAndStartTask$1(C679720Qed c679720Qed, Continuation<? super EditorCompileFlowControl$createTempDraftAndStartTask$1> continuation) {
        super(continuation);
        this.this$0 = c679720Qed;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, false, null, null, this);
    }
}
