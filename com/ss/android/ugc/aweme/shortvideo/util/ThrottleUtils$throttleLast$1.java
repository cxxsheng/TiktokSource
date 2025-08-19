package com.ss.android.ugc.aweme.shortvideo.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.util.ThrottleUtils", f = "ThrottleUtils.kt", i = {0}, l = {18, 19}, m = "throttleLast", n = {"block"}, s = {"L$0"})
/* loaded from: classes17.dex */
public final class ThrottleUtils$throttleLast$1<T> extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ThrottleUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThrottleUtils$throttleLast$1(ThrottleUtils throttleUtils, Continuation<? super ThrottleUtils$throttleLast$1> continuation) {
        super(continuation);
        this.this$0 = throttleUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0L, null, this);
    }
}
