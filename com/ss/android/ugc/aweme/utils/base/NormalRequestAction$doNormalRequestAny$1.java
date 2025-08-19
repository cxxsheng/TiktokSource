package com.ss.android.ugc.aweme.utils.base;

import com.ss.android.ugc.aweme.utils.base.NormalRequestAction;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.utils.base.NormalRequestAction$DefaultImpls", f = "Action.kt", i = {}, l = {112, 115}, m = "doNormalRequestAny", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NormalRequestAction$doNormalRequestAny$1<T> extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public NormalRequestAction$doNormalRequestAny$1(Continuation<? super NormalRequestAction$doNormalRequestAny$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return NormalRequestAction.DefaultImpls.LIZ(null, null, this);
    }
}
