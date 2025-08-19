package com.ss.android.ugc.aweme.payment.adcharge.bottomaction;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.bottomaction.NewIAAClickFreeUtil", f = "NewIAAClickFreeUtil.kt", i = {0}, l = {137, 146}, m = "onStrategyResult", n = {"aweme"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class NewIAAClickFreeUtil$onStrategyResult$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NewIAAClickFreeUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewIAAClickFreeUtil$onStrategyResult$1(NewIAAClickFreeUtil newIAAClickFreeUtil, Continuation<? super NewIAAClickFreeUtil$onStrategyResult$1> continuation) {
        super(continuation);
        this.this$0 = newIAAClickFreeUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, null, 0, this);
    }
}
