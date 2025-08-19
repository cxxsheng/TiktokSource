package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility", f = "PaidOpenSchemaWithDataAbility.kt", i = {0, 0, 0}, l = {212}, m = "processUrl", n = {"this", "sourceTag", "uri"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes19.dex */
public final class PaidOpenSchemaWithDataAbility$processUrl$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PaidOpenSchemaWithDataAbility this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaidOpenSchemaWithDataAbility$processUrl$1(PaidOpenSchemaWithDataAbility paidOpenSchemaWithDataAbility, Continuation<? super PaidOpenSchemaWithDataAbility$processUrl$1> continuation) {
        super(continuation);
        this.this$0 = paidOpenSchemaWithDataAbility;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
