package com.bytedance.dux.compose.capability;

import X.C2318361FiB;
import X.C385240Ewp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.dux.compose.capability.DuxLottieKt$ResourceString$2", f = "DuxLottie.kt", i = {}, l = {GsonReflectExperiment.GSON_REDEX_CACHE_NEED}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DuxLottieKt$ResourceString$2 extends SuspendLambda implements Function2<String, Continuation<? super byte[]>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public DuxLottieKt$ResourceString$2(Continuation<? super DuxLottieKt$ResourceString$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DuxLottieKt$ResourceString$2 duxLottieKt$ResourceString$2 = new DuxLottieKt$ResourceString$2(continuation);
        duxLottieKt$ResourceString$2.L$0 = obj;
        return duxLottieKt$ResourceString$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super byte[]> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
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
            String str = (String) this.L$0;
            C385240Ewp c385240Ewp = C385240Ewp.LIZ;
            this.label = 1;
            c385240Ewp.getClass();
            obj = C2318361FiB.LIZ(str);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
