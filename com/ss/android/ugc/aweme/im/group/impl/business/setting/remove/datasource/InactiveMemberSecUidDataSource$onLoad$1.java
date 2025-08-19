package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource;

import X.C375610EhI;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.datasource.InactiveMemberSecUidDataSource", f = "InactiveMemberSecUidDataSource.kt", i = {0}, l = {32}, m = "onLoad", n = {"cursor"}, s = {"J$0"})
/* loaded from: classes54.dex */
public final class InactiveMemberSecUidDataSource$onLoad$1 extends ContinuationImpl {
    public long J$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C375610EhI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InactiveMemberSecUidDataSource$onLoad$1(C375610EhI c375610EhI, Continuation<? super InactiveMemberSecUidDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = c375610EhI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(0, 0L, this);
    }
}
