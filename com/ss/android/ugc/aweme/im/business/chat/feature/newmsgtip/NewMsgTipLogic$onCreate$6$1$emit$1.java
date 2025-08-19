package com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip;

import com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1", f = "NewMsgTipLogic.kt", i = {0}, l = {244}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class NewMsgTipLogic$onCreate$6$1$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NewMsgTipLogic.AnonymousClass6.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewMsgTipLogic$onCreate$6$1$emit$1(NewMsgTipLogic.AnonymousClass6.AnonymousClass1<? super T> anonymousClass1, Continuation<? super NewMsgTipLogic$onCreate$6$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
