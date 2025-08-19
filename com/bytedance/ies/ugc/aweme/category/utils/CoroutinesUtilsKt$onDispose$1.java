package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt", f = "CoroutinesUtils.kt", i = {0}, l = {352}, m = "onDispose", n = {"block"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class CoroutinesUtilsKt$onDispose$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;

    public CoroutinesUtilsKt$onDispose$1(Continuation<? super CoroutinesUtilsKt$onDispose$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CoroutinesUtilsKt.LJII(null, this);
    }
}
