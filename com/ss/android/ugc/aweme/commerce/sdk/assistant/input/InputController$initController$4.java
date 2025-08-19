package com.ss.android.ugc.aweme.commerce.sdk.assistant.input;

import X.C678480Qcd;
import android.widget.EditText;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.assistant.input.InputController$initController$4", f = "InputController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class InputController$initController$4 extends SuspendLambda implements Function2<C678480Qcd, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InputController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputController$initController$4(InputController inputController, Continuation<? super InputController$initController$4> continuation) {
        super(2, continuation);
        this.this$0 = inputController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InputController$initController$4 inputController$initController$4 = new InputController$initController$4(this.this$0, continuation);
        inputController$initController$4.L$0 = obj;
        return inputController$initController$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C678480Qcd c678480Qcd, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c678480Qcd, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C678480Qcd c678480Qcd = (C678480Qcd) this.L$0;
            EditText editText = this.this$0.c;
            if (editText == null) {
                return Unit.INSTANCE;
            }
            if (c678480Qcd != null && c678480Qcd.LIZ != null && c678480Qcd.LIZ.length() > 0) {
                str = c678480Qcd.LIZ;
            } else {
                str = (String) this.this$0.q.getValue();
            }
            editText.setHint(str);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
