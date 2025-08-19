package com.ss.android.ugc.aweme.im.business.chat.root.preload;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper$registryHandler$1", f = "ConversationCellSmartPredictHelper.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ConversationCellSmartPredictHelper$registryHandler$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public ConversationCellSmartPredictHelper$registryHandler$1(Continuation<? super ConversationCellSmartPredictHelper$registryHandler$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConversationCellSmartPredictHelper$registryHandler$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0084 -> B:6:0x000e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 1
            if (r0 == 0) goto L6f
            if (r0 != r3) goto L87
            kotlin.ResultKt.throwOnFailure(r11)
        Le:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SMART_CLIENT
            java.lang.String r0 = "start judge data expire"
            r6 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r0 = com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper.LIZJ
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r9 = r0.iterator()
        L20:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r9.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r5 = r0.getKey()
            java.lang.String r5 = (java.lang.String) r5
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r7 = r7 - r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14PT r0 = (X.C14PT) r0
            long r1 = r0.LIZJ()
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto L20
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SMART_CLIENT
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "data expire clean cid:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r6)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r0 = com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper.LIZ
            com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper.LIZ(r5)
            r9.remove()
            goto L20
        L6f:
            kotlin.ResultKt.throwOnFailure(r11)
        L72:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.14PT r0 = (X.C14PT) r0
            long r0 = r0.LIZJ()
            r10.label = r3
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r10)
            if (r0 != r4) goto Le
            return r4
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.preload.ConversationCellSmartPredictHelper$registryHandler$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
