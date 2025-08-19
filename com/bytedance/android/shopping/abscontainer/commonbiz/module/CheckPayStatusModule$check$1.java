package com.bytedance.android.shopping.abscontainer.commonbiz.module;

import X.C355020DpB;
import X.C355810DqS;
import X.InterfaceC355460Dpt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.module.CheckPayStatusModule$check$1", f = "CheckPayStatusModule.kt", i = {0, 0}, l = {133, 150}, m = "invokeSuspend", n = {"checkPayStatusParams", "checkTimes"}, s = {"L$0", "I$0"})
/* loaded from: classes53.dex */
public final class CheckPayStatusModule$check$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int I$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ C355020DpB<InterfaceC355460Dpt, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPayStatusModule$check$1(C355020DpB<InterfaceC355460Dpt, C355810DqS> c355020DpB, Continuation<? super CheckPayStatusModule$check$1> continuation) {
        super(2, continuation);
        this.this$0 = c355020DpB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckPayStatusModule$check$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.module.CheckPayStatusModule$check$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
