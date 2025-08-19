package com.ss.android.ugc.aweme.social.annualmemory;

import X.C0LCM;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.annualmemory.AnnualMemorySchemaParser", f = "AnnualMemorySchemaParser.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3}, l = {117, 124, 125, 201}, m = "parseMemory", n = {"this", "editor", "bizData", "fmActivity", "this", "editor", "bizData", "fmActivity", "canShow", "pathList", "startTime", "editor", "bizData", "fmActivity", "canShow", "pathList", "startTime", "bizData", "fmActivity"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class AnnualMemorySchemaParser$parseMemory$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0LCM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnualMemorySchemaParser$parseMemory$1(C0LCM c0lcm, Continuation<? super AnnualMemorySchemaParser$parseMemory$1> continuation) {
        super(continuation);
        this.this$0 = c0lcm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, null, this);
    }
}
