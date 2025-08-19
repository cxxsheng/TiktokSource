package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$unCollectPhotoOrVideo$1", f = "CollectServiceImpl.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CollectServiceImpl$unCollectPhotoOrVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $conShortId;
    public final /* synthetic */ String $mediaId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectServiceImpl$unCollectPhotoOrVideo$1(long j, String str, Continuation<? super CollectServiceImpl$unCollectPhotoOrVideo$1> continuation) {
        super(2, continuation);
        this.$conShortId = j;
        this.$mediaId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectServiceImpl$unCollectPhotoOrVideo$1(this.$conShortId, this.$mediaId, continuation);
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
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r5 = 1
            if (r0 == 0) goto L9f
            if (r0 != r5) goto Lbb
            kotlin.ResultKt.throwOnFailure(r13)
        Le:
            X.0FOh r13 = (X.C393520FOh) r13
            java.lang.String r8 = r12.$mediaId
            long r2 = r12.$conShortId
            r7 = 0
            if (r13 == 0) goto L9d
            boolean r0 = r13.LIZLLL()
            if (r0 != r5) goto L9d
            r0 = 1
        L1e:
            r6 = 12
            r4 = 0
            if (r0 == 0) goto L3e
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131840076(0x7f114c4c, float:1.9313422E38)
            X.C1745020vOz.LJII(r1, r0, r7, r6)
            X.0Lf1 r0 = X.C552560Lf1.LIZ
            r0.LIZIZ(r8, r4)
            X.0LSy r1 = new X.0LSy
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r1.<init>(r0, r8)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
        L3e:
            java.lang.String r3 = r12.$mediaId
            if (r13 == 0) goto L95
            boolean r0 = r13.LIZLLL()
            if (r0 == r5) goto L90
            java.lang.String r1 = r13.LIZIZ()
            if (r1 == 0) goto L95
            boolean r0 = X.C1748690vUu.LIZ(r1)
            if (r0 == 0) goto L95
        L54:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            X.C1745020vOz.LJIIIIZZ(r0, r1, r7, r6)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_COLLECT
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " mediaId: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " unCollect fail since  msg: "
            r1.append(r0)
            if (r13 == 0) goto L93
            java.lang.String r0 = r13.LIZIZ()
        L74:
            r1.append(r0)
            java.lang.String r0 = " code: "
            r1.append(r0)
            if (r13 == 0) goto L86
            int r0 = r13.LIZ()
            java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L86:
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
        L90:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L93:
            r0 = r4
            goto L74
        L95:
            r0 = 2131839646(0x7f114a9e, float:1.931255E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
            goto L54
        L9d:
            r0 = 0
            goto L1e
        L9f:
            kotlin.ResultKt.throwOnFailure(r13)
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZ
            X.0Llz r6 = new X.0Llz
            r7 = 0
            long r8 = r12.$conShortId
            java.lang.String r10 = r12.$mediaId
            r11 = r7
            r6.<init>(r7, r8, r10, r11)
            r12.label = r5
            r0.getClass()
            java.lang.Object r13 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LJIIIIZZ(r6, r12)
            if (r13 != r1) goto Le
            return r1
        Lbb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$unCollectPhotoOrVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
