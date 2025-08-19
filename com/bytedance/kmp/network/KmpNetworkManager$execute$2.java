package com.bytedance.kmp.network;

import X.C2321721Fnb;
import X.C2321751Fne;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.network.KmpNetworkManager$execute$2", f = "KmpNetworkManager.kt", i = {}, l = {187, 188, 189}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class KmpNetworkManager$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C2321751Fne>, Object> {
    public final /* synthetic */ C2321721Fnb $request;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KmpNetworkManager$execute$2(C2321721Fnb c2321721Fnb, Continuation<? super KmpNetworkManager$execute$2> continuation) {
        super(2, continuation);
        this.$request = c2321721Fnb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KmpNetworkManager$execute$2(this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C2321751Fne> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014 A[PHI: r7
      0x0014: PHI (r7v8 java.lang.Object) = (r7v7 java.lang.Object), (r7v0 java.lang.Object) binds: [B:18:0x0042, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE], RETURN] */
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
            r4 = 3
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L25
            if (r0 == r3) goto L35
            if (r0 != r4) goto L45
            kotlin.ResultKt.throwOnFailure(r7)
        L14:
            return r7
        L15:
            kotlin.ResultKt.throwOnFailure(r7)
            com.bytedance.kmp.network.KmpNetworkManager r1 = com.bytedance.kmp.network.KmpNetworkManager.LIZ
            X.1Fnb r0 = r6.$request
            r6.label = r2
            java.lang.Object r7 = r1.LIZJ(r0, r6)
            if (r7 != r5) goto L28
            return r5
        L25:
            kotlin.ResultKt.throwOnFailure(r7)
        L28:
            X.1Fnb r7 = (X.C2321721Fnb) r7
            com.bytedance.kmp.network.IKmpNetworkService r0 = com.bytedance.kmp.network.KmpNetworkManager.LIZIZ
            r6.label = r3
            X.1Fne r7 = r0.LJIILLIIL(r7)
            if (r7 != r5) goto L38
            return r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
        L38:
            X.1Fne r7 = (X.C2321751Fne) r7
            com.bytedance.kmp.network.KmpNetworkManager r0 = com.bytedance.kmp.network.KmpNetworkManager.LIZ
            r6.label = r4
            java.lang.Object r7 = r0.LIZIZ(r7, r6)
            if (r7 != r5) goto L14
            return r5
        L45:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.network.KmpNetworkManager$execute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
