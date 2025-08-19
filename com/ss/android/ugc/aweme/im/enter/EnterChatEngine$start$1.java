package com.ss.android.ugc.aweme.im.enter;

import X.C1727620uwv;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.enter.EnterChatEngine$start$1", f = "EnterChatInterceptors.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"interceptor"}, s = {"L$1"})
/* loaded from: classes6.dex */
public final class EnterChatEngine$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C1727620uwv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterChatEngine$start$1(C1727620uwv c1727620uwv, Continuation<? super EnterChatEngine$start$1> continuation) {
        super(2, continuation);
        this.this$0 = c1727620uwv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterChatEngine$start$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:6:0x0015). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L48
            if (r0 != r4) goto L6e
            java.lang.Object r1 = r6.L$1
            java.lang.Object r2 = r6.L$0
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L15:
            if (r7 == 0) goto L53
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.ENTER_CHAT_ACTION
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start error interceptor "
            r2.append(r0)
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r2.append(r0)
            r0 = 32
            r2.append(r0)
            r2.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r4, r0, r3)
            X.0uwv r0 = r6.this$0
            kotlin.jvm.functions.Function1<X.0xlQ, kotlin.Unit> r0 = r0.LIZIZ
            if (r0 == 0) goto L45
            r0.invoke(r7)
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0uwv r0 = r6.this$0
            java.util.List<X.0uww> r0 = r0.LIZ
            java.util.Iterator r2 = r0.iterator()
        L53:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r1 = r2.next()
            X.0uww r1 = (X.AbstractC1727630uww) r1
            X.0uwv r0 = r6.this$0
            r6.L$0 = r2
            r6.L$1 = r1
            r6.label = r4
            java.lang.Object r7 = r1.LIZ(r0, r6)
            if (r7 != r5) goto L15
            return r5
        L6e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L76:
            X.0uwv r0 = r6.this$0
            kotlin.jvm.functions.Function1<X.0xlQ, kotlin.Unit> r0 = r0.LIZIZ
            if (r0 == 0) goto L7f
            r0.invoke(r3)
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.enter.EnterChatEngine$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
