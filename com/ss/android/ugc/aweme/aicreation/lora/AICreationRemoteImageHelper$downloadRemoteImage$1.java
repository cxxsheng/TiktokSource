package com.ss.android.ugc.aweme.aicreation.lora;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper$downloadRemoteImage$1", f = "AICreationRemoteImageHelper.kt", i = {0}, l = {52}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
/* loaded from: classes2.dex */
public final class AICreationRemoteImageHelper$downloadRemoteImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;

    public AICreationRemoteImageHelper$downloadRemoteImage$1(Continuation<? super AICreationRemoteImageHelper$downloadRemoteImage$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AICreationRemoteImageHelper$downloadRemoteImage$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0068 -> B:6:0x0014). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r2 = 1
            if (r0 == 0) goto L6b
            if (r0 != r2) goto L7a
            java.lang.Object r1 = r12.L$1
            java.lang.Object r4 = r12.L$0
            java.util.Iterator r4 = (java.util.Iterator) r4
            kotlin.ResultKt.throwOnFailure(r13)
        L14:
            X.0GLw r13 = (X.C418370GLw) r13
            java.lang.String r7 = r13.LIZ
            X.0GEl r6 = X.C416440GEl.LIZIZ
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "downloadRemoteImage start "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = ", res "
            r5.append(r0)
            r5.append(r7)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            java.lang.String r0 = "AICreationRemoteImageUtils"
            X.C1G59.LJIILJJIL(r6, r0, r5)
            java.util.concurrent.ConcurrentHashMap<com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper$AICreationRemoteImageInfo, java.lang.String> r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper.LIZ
            if (r7 != 0) goto L3d
            java.lang.String r7 = ""
        L3d:
            r0.put(r1, r7)
        L40:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r1 = r4.next()
            com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper$AICreationRemoteImageInfo r1 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper.AICreationRemoteImageInfo) r1
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r5 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            java.lang.String r6 = r1.getUrl()
            r8 = 0
            r0 = 4
            kotlin.jvm.internal.AFLambdaS422S0000000_9 r11 = kotlin.jvm.internal.AFLambdaS422S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS422S0000000_9 r11 = (kotlin.jvm.internal.AFLambdaS422S0000000_9) r11
            r12.L$0 = r4
            r12.L$1 = r1
            r12.label = r2
            r7 = 0
            java.lang.String r9 = "/effect"
            r10 = 0
            java.lang.Object r13 = r5.LJII(r6, r7, r8, r9, r10, r11, r12)
            if (r13 != r3) goto L14
            return r3
        L6b:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.enums.EnumEntries r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper.AICreationRemoteImageInfo.getEntries()
            java.util.Iterator r4 = r0.iterator()
            goto L40
        L77:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationRemoteImageHelper$downloadRemoteImage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
