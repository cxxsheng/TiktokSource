package com.ss.android.ugc.aweme.localize.service.storage.read.query;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.service.storage.read.query.MultiTableJoinQueryTask", f = "MultiTableJoinQueryTask.kt", i = {0, 0, 0, 0}, l = {28}, m = "queryAsync", n = {"this", "resultUnionRows", "primaryIds", "tableInfo"}, s = {"L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes54.dex */
public final class MultiTableJoinQueryTask$queryAsync$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MultiTableJoinQueryTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTableJoinQueryTask$queryAsync$1(MultiTableJoinQueryTask multiTableJoinQueryTask, Continuation<? super MultiTableJoinQueryTask$queryAsync$1> continuation) {
        super(continuation);
        this.this$0 = multiTableJoinQueryTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
