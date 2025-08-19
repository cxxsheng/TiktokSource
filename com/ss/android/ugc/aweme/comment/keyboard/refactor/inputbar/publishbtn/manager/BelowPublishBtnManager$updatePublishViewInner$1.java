package com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager;

import X.C1055690dTA;
import X.C1060470das;
import X.InterfaceC1060480dat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.publishbtn.manager.BelowPublishBtnManager$updatePublishViewInner$1", f = "BelowPublishBtnManager.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes18.dex */
public final class BelowPublishBtnManager$updatePublishViewInner$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BelowPublishBtnManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BelowPublishBtnManager$updatePublishViewInner$1(BelowPublishBtnManager belowPublishBtnManager, Continuation<? super BelowPublishBtnManager$updatePublishViewInner$1> continuation) {
        super(2, continuation);
        this.this$0 = belowPublishBtnManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BelowPublishBtnManager$updatePublishViewInner$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1060470das c1060470das = InterfaceC1060480dat.i0;
        C1055690dTA c1055690dTA = this.this$0.LIZ;
        c1060470das.getClass();
        InterfaceC1060480dat interfaceC1060480datLIZ = C1060470das.LIZ(c1055690dTA);
        if (interfaceC1060480datLIZ != null) {
            interfaceC1060480datLIZ.Vu(true);
        }
        return Unit.INSTANCE;
    }
}
