package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$unCollectFile$1", f = "CollectServiceImpl.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CollectServiceImpl$unCollectFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $conShortId;
    public final /* synthetic */ String $fileId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectServiceImpl$unCollectFile$1(long j, String str, Continuation<? super CollectServiceImpl$unCollectFile$1> continuation) {
        super(2, continuation);
        this.$conShortId = j;
        this.$fileId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectServiceImpl$unCollectFile$1(this.$conShortId, this.$fileId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r8 = 0
            r4 = 1
            if (r0 == 0) goto L9f
            if (r0 != r4) goto Lbe
            kotlin.ResultKt.throwOnFailure(r14)
        Lf:
            X.0FOh r14 = (X.C393520FOh) r14
            java.lang.String r7 = r13.$fileId
            long r2 = r13.$conShortId
            r6 = 0
            if (r14 == 0) goto L9d
            boolean r0 = r14.LIZLLL()
            if (r0 != r4) goto L9d
            r0 = 1
        L1f:
            r5 = 12
            if (r0 == 0) goto L3e
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131840076(0x7f114c4c, float:1.9313422E38)
            X.C1745020vOz.LJII(r1, r0, r6, r5)
            X.0Lf1 r0 = X.C552560Lf1.LIZ
            r0.LIZIZ(r7, r8)
            X.07yz r1 = new X.07yz
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r2)
            r1.<init>(r0, r7)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
        L3e:
            java.lang.String r3 = r13.$fileId
            if (r14 == 0) goto L95
            boolean r0 = r14.LIZLLL()
            if (r0 == r4) goto L90
            java.lang.String r1 = r14.LIZIZ()
            if (r1 == 0) goto L95
            boolean r0 = X.C1748690vUu.LIZ(r1)
            if (r0 == 0) goto L95
        L54:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            X.C1745020vOz.LJIIIIZZ(r0, r1, r6, r5)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_COLLECT
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " fileId: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " unCollect fail since msg: "
            r1.append(r0)
            if (r14 == 0) goto L93
            java.lang.String r0 = r14.LIZIZ()
        L74:
            r1.append(r0)
            java.lang.String r0 = " code: "
            r1.append(r0)
            if (r14 == 0) goto L86
            int r0 = r14.LIZ()
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L86:
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
        L90:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L93:
            r0 = r8
            goto L74
        L95:
            r0 = 2131839646(0x7f114a9e, float:1.931255E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
            goto L54
        L9d:
            r0 = 0
            goto L1f
        L9f:
            kotlin.ResultKt.throwOnFailure(r14)
            X.0Llz r7 = new X.0Llz
            long r9 = r13.$conShortId
            java.lang.String r12 = r13.$fileId
            r11 = r8
            r7.<init>(r8, r9, r11, r12)
            r13.label = r4
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendUnCollectMediaRequest$2 r0 = new com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendUnCollectMediaRequest$2
            r0.<init>(r7, r8)
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r13)
            if (r14 != r2) goto Lf
            return r2
        Lbe:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$unCollectFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
