package com.bytedance.ies.ugc.aweme.category.utils;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.category.utils.PitayaUtils", f = "PitayaUtils.kt", i = {}, l = {28}, m = "runTask-0E7RQCE", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PitayaUtils$runTask$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PitayaUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PitayaUtils$runTask$1(PitayaUtils pitayaUtils, Continuation<? super PitayaUtils$runTask$1> continuation) {
        super(continuation);
        this.this$0 = pitayaUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZ = this.this$0.LIZ(null, null, this);
        return objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZ : Result.m1865boximpl(objLIZ);
    }
}
