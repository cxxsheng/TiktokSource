package com.bytedance.dux.compose.capability;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.dux.compose.capability.DuxLottieKt", f = "DuxLottie.kt", i = {}, l = {28}, m = "ResourceString", n = {}, s = {})
/* loaded from: classes54.dex */
public final class DuxLottieKt$ResourceString$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public DuxLottieKt$ResourceString$1(Continuation<? super DuxLottieKt$ResourceString$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DuxLottieKt.LIZIZ(null, null, null, null, this);
    }
}
