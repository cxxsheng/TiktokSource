package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter;

import X.C1101600efD;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.filter.NotInAllMemberListFilter", f = "NotInAllMemberListFilter.kt", i = {0}, l = {16}, m = "filter", n = {"data"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class NotInAllMemberListFilter$filter$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1101600efD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotInAllMemberListFilter$filter$1(C1101600efD c1101600efD, Continuation<? super NotInAllMemberListFilter$filter$1> continuation) {
        super(continuation);
        this.this$0 = c1101600efD;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJ(null, this);
    }
}
