package com.bytedance.dux.compose.capability;

import X.C2318361FiB;
import X.C385240Ewp;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes54.dex */
public /* synthetic */ class DuxLottieKt$DuxLottieAnimation$2$1 extends FunctionReferenceImpl implements Function2<String, Continuation<? super byte[]>, Object>, SuspendFunction {
    public DuxLottieKt$DuxLottieAnimation$2$1(Object obj) {
        super(2, obj, C385240Ewp.class, "readBytes", "readBytes(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super byte[]> continuation) {
        this.receiver.getClass();
        return C2318361FiB.LIZ(str);
    }
}
