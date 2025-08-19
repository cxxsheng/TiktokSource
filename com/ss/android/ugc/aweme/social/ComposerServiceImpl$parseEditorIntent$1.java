package com.ss.android.ugc.aweme.social;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl", f = "ComposerServiceImpl.kt", i = {0}, l = {1816}, m = "parseEditorIntent", n = {"creation"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$parseEditorIntent$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$parseEditorIntent$1(ComposerServiceImpl composerServiceImpl, Continuation<? super ComposerServiceImpl$parseEditorIntent$1> continuation) {
        super(continuation);
        this.this$0 = composerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILIIL(null, null, false, false, this);
    }
}
