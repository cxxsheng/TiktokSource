package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.ServiceUtilsKt", f = "ServiceUtils.kt", i = {}, l = {76}, m = "asyncAVService", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ServiceUtilsKt$asyncAVService$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;

    public ServiceUtilsKt$asyncAVService$1(Continuation<? super ServiceUtilsKt$asyncAVService$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ServiceUtilsKt.LIZ(null, null, this);
    }
}
