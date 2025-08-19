package com.ss.android.ugc.aweme.album.infini;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder", f = "InfiniComposerImportBuilder.kt", i = {0, 0, 0}, l = {436}, m = "buildComposerModel", n = {"this", "intent", "creation"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes11.dex */
public final class InfiniComposerImportBuilder$buildComposerModel$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InfiniComposerImportBuilder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniComposerImportBuilder$buildComposerModel$1(InfiniComposerImportBuilder infiniComposerImportBuilder, Continuation<? super InfiniComposerImportBuilder$buildComposerModel$1> continuation) {
        super(continuation);
        this.this$0 = infiniComposerImportBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
