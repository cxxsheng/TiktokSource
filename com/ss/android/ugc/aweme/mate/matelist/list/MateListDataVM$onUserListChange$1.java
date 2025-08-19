package com.ss.android.ugc.aweme.mate.matelist.list;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM", f = "MateListDataVM.kt", i = {0, 0, 1}, l = {188, 196}, m = "onUserListChange", n = {"this", "method", "resp"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes54.dex */
public final class MateListDataVM$onUserListChange$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataVM$onUserListChange$1(MateListDataVM mateListDataVM, Continuation<? super MateListDataVM$onUserListChange$1> continuation) {
        super(continuation);
        this.this$0 = mateListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.dl1(null, null, this);
    }
}
