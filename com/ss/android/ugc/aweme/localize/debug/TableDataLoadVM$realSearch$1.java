package com.ss.android.ugc.aweme.localize.debug;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM", f = "OneTableDebugVM.kt", i = {0}, l = {156, 165}, m = "realSearch", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class TableDataLoadVM$realSearch$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TableDataLoadVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TableDataLoadVM$realSearch$1(TableDataLoadVM tableDataLoadVM, Continuation<? super TableDataLoadVM$realSearch$1> continuation) {
        super(continuation);
        this.this$0 = tableDataLoadVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, this);
    }
}
