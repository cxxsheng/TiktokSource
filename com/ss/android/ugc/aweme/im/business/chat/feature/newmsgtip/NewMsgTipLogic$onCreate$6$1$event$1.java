package com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip;

import X.C1716060ueH;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipLogic$onCreate$6$1$event$1", f = "NewMsgTipLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NewMsgTipLogic$onCreate$6$1$event$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1716060ueH>, Object> {
    public final /* synthetic */ C1716060ueH $it;
    public int label;
    public final /* synthetic */ NewMsgTipLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMsgTipLogic$onCreate$6$1$event$1(NewMsgTipLogic newMsgTipLogic, C1716060ueH c1716060ueH, Continuation<? super NewMsgTipLogic$onCreate$6$1$event$1> continuation) {
        super(2, continuation);
        this.this$0 = newMsgTipLogic;
        this.$it = c1716060ueH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMsgTipLogic$onCreate$6$1$event$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1716060ueH> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.filterUpdateEvent(this.$it);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
