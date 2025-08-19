package com.ss.android.ugc.aweme.commerce.sdk.assistant.input;

import X.C1478905js;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SendImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController$initController$2", f = "InputController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InputController$initController$2 extends SuspendLambda implements Function2<C1478905js, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InputController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputController$initController$2(InputController inputController, Continuation<? super InputController$initController$2> continuation) {
        super(2, continuation);
        this.this$0 = inputController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InputController$initController$2 inputController$initController$2 = new InputController$initController$2(this.this$0, continuation);
        inputController$initController$2.L$0 = obj;
        return inputController$initController$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1478905js c1478905js, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1478905js, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1478905js c1478905js = (C1478905js) this.L$0;
            SendImageView sendImageView = this.this$0.e;
            if (sendImageView != null) {
                sendImageView.LJI(c1478905js);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
