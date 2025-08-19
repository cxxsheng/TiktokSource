package com.ss.android.ugc.aweme.social;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl", f = "ComposerServiceImpl.kt", i = {0}, l = {1833}, m = "parseEditorResource", n = {"creation"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$parseEditorResource$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$parseEditorResource$1(ComposerServiceImpl composerServiceImpl, Continuation<? super ComposerServiceImpl$parseEditorResource$1> continuation) {
        super(continuation);
        this.this$0 = composerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILJJIL(null, null, false, this);
    }
}
