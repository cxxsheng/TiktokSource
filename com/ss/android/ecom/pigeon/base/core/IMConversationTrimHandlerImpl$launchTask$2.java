package com.ss.android.ecom.pigeon.base.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.base.core.IMConversationTrimHandlerImpl$launchTask$2", f = "IMConversationTrimHandlerImpl.kt", i = {0}, l = {71}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class IMConversationTrimHandlerImpl$launchTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delaySeconds;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ IMConversationTrimHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationTrimHandlerImpl$launchTask$2(long j, IMConversationTrimHandlerImpl iMConversationTrimHandlerImpl, Continuation<? super IMConversationTrimHandlerImpl$launchTask$2> continuation) {
        super(2, continuation);
        this.$delaySeconds = j;
        this.this$0 = iMConversationTrimHandlerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IMConversationTrimHandlerImpl$launchTask$2 iMConversationTrimHandlerImpl$launchTask$2 = new IMConversationTrimHandlerImpl$launchTask$2(this.$delaySeconds, this.this$0, continuation);
        iMConversationTrimHandlerImpl$launchTask$2.L$0 = obj;
        return iMConversationTrimHandlerImpl$launchTask$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.base.core.IMConversationTrimHandlerImpl$launchTask$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
