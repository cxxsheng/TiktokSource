package com.ss.android.ugc.aweme.tools.infini.quicksave;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent", f = "InfiniQuickSaveComponent.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1128, 1135}, m = "createTempDraftAndStartTask", n = {"this", "bizTag", "creationData", "type", "selectData", "needResetDuration", "start", "this", "bizTag", "creationData", "type", "selectData", "newDraft", "newCreationData", "needResetDuration", "start"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "J$0"})
/* loaded from: classes9.dex */
public final class InfiniQuickSaveComponent$createTempDraftAndStartTask$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniQuickSaveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickSaveComponent$createTempDraftAndStartTask$1(InfiniQuickSaveComponent infiniQuickSaveComponent, Continuation<? super InfiniQuickSaveComponent$createTempDraftAndStartTask$1> continuation) {
        super(continuation);
        this.this$0 = infiniQuickSaveComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t0(null, null, null, null, false, this);
    }
}
