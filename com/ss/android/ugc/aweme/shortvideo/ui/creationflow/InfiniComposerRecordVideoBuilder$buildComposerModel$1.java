package com.ss.android.ugc.aweme.shortvideo.ui.creationflow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.creationflow.InfiniComposerRecordVideoBuilder", f = "InfiniComposerRecordVideoBuilder.kt", i = {0, 0}, l = {270}, m = "buildComposerModel", n = {"intent", "creation"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class InfiniComposerRecordVideoBuilder$buildComposerModel$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniComposerRecordVideoBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerRecordVideoBuilder$buildComposerModel$1(InfiniComposerRecordVideoBuilder infiniComposerRecordVideoBuilder, Continuation<? super InfiniComposerRecordVideoBuilder$buildComposerModel$1> continuation) {
        super(continuation);
        this.this$0 = infiniComposerRecordVideoBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, null, null, this);
    }
}
