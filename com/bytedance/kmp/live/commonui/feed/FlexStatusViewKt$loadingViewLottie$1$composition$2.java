package com.bytedance.kmp.live.commonui.feed;

import X.C0F2T;
import X.C2318361FiB;
import X.C373070EdC;
import X.InterfaceC373060EdB;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsJVMKt;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.FlexStatusViewKt$loadingViewLottie$1$composition$2", f = "FlexStatusView.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlexStatusViewKt$loadingViewLottie$1$composition$2 extends SuspendLambda implements Function1<Continuation<? super InterfaceC373060EdB>, Object> {
    public Object L$0;
    public int label;

    public FlexStatusViewKt$loadingViewLottie$1$composition$2(Continuation<? super FlexStatusViewKt$loadingViewLottie$1$composition$2> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FlexStatusViewKt$loadingViewLottie$1$composition$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super InterfaceC373060EdB> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = InterfaceC373060EdB.LIZ;
            C0F2T c0f2t = C0F2T.LIZ;
            this.L$0 = obj2;
            this.label = 1;
            c0f2t.getClass();
            obj = C2318361FiB.LIZ("files/operation_double_color_ball_animation.json");
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String strDecodeToString = StringsKt__StringsJVMKt.decodeToString((byte[]) obj);
        obj2.getClass();
        return C373070EdC.LIZ(strDecodeToString);
    }
}
