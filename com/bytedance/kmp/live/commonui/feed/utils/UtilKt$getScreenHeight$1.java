package com.bytedance.kmp.live.commonui.feed.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.utils.UtilKt", f = "Util.kt", i = {0}, l = {9}, m = "getScreenHeight", n = {"height"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class UtilKt$getScreenHeight$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public UtilKt$getScreenHeight$1(Continuation<? super UtilKt$getScreenHeight$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return UtilKt.LIZ(this);
    }
}
