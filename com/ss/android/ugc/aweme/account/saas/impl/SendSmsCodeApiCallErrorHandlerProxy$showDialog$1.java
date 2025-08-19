package com.ss.android.ugc.aweme.account.saas.impl;

import X.C0V2I;
import X.C0VP3;
import X.C0VP4;
import X.C0VP5;
import X.C0VP9;
import android.view.View;
import com.bytedance.sdk.account.dialog.AccountButtonStyle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.saas.impl.SendSmsCodeApiCallErrorHandlerProxy$showDialog$1", f = "ApiCallErrorHandleProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class SendSmsCodeApiCallErrorHandlerProxy$showDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C0V2I this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendSmsCodeApiCallErrorHandlerProxy$showDialog$1(C0V2I c0v2i, Continuation<? super SendSmsCodeApiCallErrorHandlerProxy$showDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = c0v2i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SendSmsCodeApiCallErrorHandlerProxy$showDialog$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0VP5 c0vp5LJJIII;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0V2I c0v2i = this.this$0;
            C0VP9 c0vp9 = (C0VP9) c0v2i.h.getValue(c0v2i, C0V2I.i[0]);
            if (c0vp9 != null && (c0vp5LJJIII = c0vp9.LJJIII()) != null) {
                C0VP3 c0vp3 = new C0VP3();
                c0vp3.LIZ = "语音验证码";
                c0vp3.LIZIZ = "我们将以电话的方式告知你验证码，请注意接听";
                c0vp3.LIZLLL = new C0VP4("知道了", (View.OnClickListener) null, AccountButtonStyle.BOLD);
                c0vp3.LJ = false;
                Boxing.boxBoolean(c0vp5LJJIII.LIZ(c0vp3.LIZ()));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
