package com.ss.android.ugc.aweme.topic.util;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.topic.util.ShootUtils", f = "ShootUtils.kt", i = {}, l = {21, 16}, m = "callbackService", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ShootUtils$callbackService$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShootUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShootUtils$callbackService$1(ShootUtils shootUtils, Continuation<? super ShootUtils$callbackService$1> continuation) {
        super(continuation);
        this.this$0 = shootUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
