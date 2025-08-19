package com.ss.android.ugc.aweme.im.group.impl.service.sub;

import com.bytedance.im.core.model.Message;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$collectMessage$1", f = "CollectServiceImpl.kt", i = {}, l = {155, 157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CollectServiceImpl$collectMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectServiceImpl$collectMessage$1(Message message, Continuation<? super CollectServiceImpl$collectMessage$1> continuation) {
        super(2, continuation);
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectServiceImpl$collectMessage$1(this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 0
            r2 = 2
            r3 = 0
            r6 = 1
            if (r0 == 0) goto L91
            if (r0 == r6) goto Lb2
            if (r0 != r2) goto Lc9
            kotlin.ResultKt.throwOnFailure(r8)
        L13:
            X.0FOh r8 = (X.C393520FOh) r8
        L15:
            if (r8 == 0) goto L8f
            boolean r0 = r8.LIZLLL()
            if (r0 != r6) goto L8f
            r0 = 1
        L1e:
            r2 = 12
            if (r0 == 0) goto L2c
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131836204(0x7f113d2c, float:1.9305568E38)
            X.C1745020vOz.LJII(r1, r0, r4, r2)
        L2c:
            com.bytedance.im.core.model.Message r5 = r7.$message
            if (r8 == 0) goto L87
            boolean r0 = r8.LIZLLL()
            if (r0 == r6) goto L82
            java.lang.String r1 = r8.LIZIZ()
            if (r1 == 0) goto L87
            boolean r0 = X.C1748690vUu.LIZ(r1)
            if (r0 == 0) goto L87
        L42:
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            X.C1745020vOz.LJIIIIZZ(r0, r1, r4, r2)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r4 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_COLLECT
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " msg: "
            r2.append(r0)
            long r0 = r5.getMsgId()
            r2.append(r0)
            java.lang.String r0 = " collect fail since msg: "
            r2.append(r0)
            if (r8 == 0) goto L85
            java.lang.String r0 = r8.LIZIZ()
        L66:
            r2.append(r0)
            java.lang.String r0 = " code: "
            r2.append(r0)
            if (r8 == 0) goto L78
            int r0 = r8.LIZ()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L78:
            r2.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r4, r0)
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L85:
            r0 = r3
            goto L66
        L87:
            r0 = 2131839643(0x7f114a9b, float:1.9312543E38)
            java.lang.String r1 = X.C817760Vvn.LJFF(r0)
            goto L42
        L8f:
            r0 = 0
            goto L1e
        L91:
            kotlin.ResultKt.throwOnFailure(r8)
            com.bytedance.im.core.model.Message r0 = r7.$message
            int r1 = r0.getMsgType()
            r0 = 150(0x96, float:2.1E-43)
            if (r1 != r0) goto Lb9
            com.bytedance.im.core.model.Message r2 = r7.$message
            r7.label = r6
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendCollectFileRequest$2 r0 = new com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$sendCollectFileRequest$2
            r0.<init>(r2, r3)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)
            if (r8 != r5) goto Lb5
            return r5
        Lb2:
            kotlin.ResultKt.throwOnFailure(r8)
        Lb5:
            X.0FOh r8 = (X.C393520FOh) r8
            goto L15
        Lb9:
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController r1 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZ
            com.bytedance.im.core.model.Message r0 = r7.$message
            r7.label = r2
            r1.getClass()
            java.lang.Object r8 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZIZ(r0, r7)
            if (r8 != r5) goto L13
            return r5
        Lc9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.service.sub.CollectServiceImpl$collectMessage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
