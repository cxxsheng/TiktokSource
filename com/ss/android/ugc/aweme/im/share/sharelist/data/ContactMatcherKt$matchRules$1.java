package com.ss.android.ugc.aweme.im.share.sharelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.ContactMatcherKt", f = "ContactMatcher.kt", i = {}, l = {30}, m = "matchRules", n = {}, s = {})
/* loaded from: classes31.dex */
public final class ContactMatcherKt$matchRules$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public ContactMatcherKt$matchRules$1(Continuation<? super ContactMatcherKt$matchRules$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ContactMatcherKt.LIZ(null, null, null, this);
    }
}
