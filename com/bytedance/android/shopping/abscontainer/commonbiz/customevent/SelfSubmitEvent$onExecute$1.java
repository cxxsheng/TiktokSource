package com.bytedance.android.shopping.abscontainer.commonbiz.customevent;

import X.C355400Dpn;
import X.C355810DqS;
import X.InterfaceC355460Dpt;
import X.InterfaceC355780DqP;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfSubmitEvent$onExecute$1", f = "SelfSubmitEvent.kt", i = {0}, l = {81}, m = "invokeSuspend", n = {"linkageDataCache"}, s = {"L$0"})
/* loaded from: classes53.dex */
public final class SelfSubmitEvent$onExecute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC355780DqP $eventData;
    public Object L$0;
    public int label;
    public final /* synthetic */ C355400Dpn<InterfaceC355460Dpt, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfSubmitEvent$onExecute$1(C355400Dpn<InterfaceC355460Dpt, C355810DqS> c355400Dpn, InterfaceC355780DqP interfaceC355780DqP, Continuation<? super SelfSubmitEvent$onExecute$1> continuation) {
        super(2, continuation);
        this.this$0 = c355400Dpn;
        this.$eventData = interfaceC355780DqP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfSubmitEvent$onExecute$1(this.this$0, this.$eventData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0276  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfSubmitEvent$onExecute$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
