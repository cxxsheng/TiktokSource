package com.ss.android.ugc.aweme.social;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerServiceImpl", f = "ComposerServiceImpl.kt", i = {}, l = {1891}, m = "parseBindResource", n = {}, s = {})
/* loaded from: classes5.dex */
public final class ComposerServiceImpl$parseBindResource$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ComposerServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerServiceImpl$parseBindResource$1(ComposerServiceImpl composerServiceImpl, Continuation<? super ComposerServiceImpl$parseBindResource$1> continuation) {
        super(continuation);
        this.this$0 = composerServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIL(null, null, null, this);
    }
}
