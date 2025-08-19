package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate;

import X.C2325131Ft6;
import X.C504560Jjn;
import X.InterfaceC1101290eei;
import X.InterfaceC2325401FtX;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SendMsgUIDelegate$2", f = "SendMsgUIDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class SendMsgUIDelegate$2 extends SuspendLambda implements Function2<C504560Jjn, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC2325401FtX $listOperator;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C2325131Ft6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendMsgUIDelegate$2(C2325131Ft6 c2325131Ft6, InterfaceC2325401FtX interfaceC2325401FtX, Continuation<? super SendMsgUIDelegate$2> continuation) {
        super(2, continuation);
        this.this$0 = c2325131Ft6;
        this.$listOperator = interfaceC2325401FtX;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SendMsgUIDelegate$2 sendMsgUIDelegate$2 = new SendMsgUIDelegate$2(this.this$0, this.$listOperator, continuation);
        sendMsgUIDelegate$2.L$0 = obj;
        return sendMsgUIDelegate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C504560Jjn c504560Jjn, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c504560Jjn, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZ = (C504560Jjn) this.L$0;
            List<InterfaceC1101290eei> listLIZLLL = this.$listOperator.LIZLLL(AFLambdaS383S0000000_25.get$arr$(283));
            InterfaceC2325401FtX interfaceC2325401FtX = this.$listOperator;
            Iterator<T> it = listLIZLLL.iterator();
            while (it.hasNext()) {
                interfaceC2325401FtX.LJ((InterfaceC1101290eei) it.next());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
