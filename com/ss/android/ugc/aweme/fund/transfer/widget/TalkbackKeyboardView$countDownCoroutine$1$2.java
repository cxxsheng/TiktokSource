package com.ss.android.ugc.aweme.fund.transfer.widget;

import X.InterfaceC1390905Ps;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView$countDownCoroutine$1$2", f = "TalkbackKeyboardView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TalkbackKeyboardView$countDownCoroutine$1$2 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ TalkbackKeyboardView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TalkbackKeyboardView$countDownCoroutine$1$2(TalkbackKeyboardView talkbackKeyboardView, Continuation<? super TalkbackKeyboardView$countDownCoroutine$1$2> continuation) {
        super(2, continuation);
        this.this$0 = talkbackKeyboardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TalkbackKeyboardView$countDownCoroutine$1$2(this.this$0, continuation);
    }

    public final Object invoke(int i, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return invoke(num.intValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC1390905Ps interfaceC1390905Ps = this.this$0.b;
            if (interfaceC1390905Ps != null) {
                interfaceC1390905Ps.onDelete();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
