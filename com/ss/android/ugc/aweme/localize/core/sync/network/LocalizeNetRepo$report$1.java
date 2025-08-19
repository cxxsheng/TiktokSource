package com.ss.android.ugc.aweme.localize.core.sync.network;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.network.LocalizeNetRepo", f = "LocalizeNetRepo.kt", i = {0}, l = {105}, m = "report", n = {"table"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LocalizeNetRepo$report$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LocalizeNetRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeNetRepo$report$1(LocalizeNetRepo localizeNetRepo, Continuation<? super LocalizeNetRepo$report$1> continuation) {
        super(continuation);
        this.this$0 = localizeNetRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, this);
    }
}
