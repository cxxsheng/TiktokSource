package com.ss.android.ugc.aweme.challenge.shoot;

import androidx.core.view.MotionEventCompat;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.challenge.shoot.HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1", f = "HashTagSearchShootCameraUIAlbum.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {"bizData"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1 extends SuspendLambda implements Function1<Continuation<? super ShootAlbumCallback>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ HashTagSearchShootCameraUIAlbum this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1(HashTagSearchShootCameraUIAlbum hashTagSearchShootCameraUIAlbum, Continuation<? super HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1> continuation) {
        super(1, continuation);
        this.this$0 = hashTagSearchShootCameraUIAlbum;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ShootAlbumCallback> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[PHI: r3
      0x0028: PHI (r3v1 com.ss.android.ugc.aweme.services.composer.common.Callback) = 
      (r3v0 com.ss.android.ugc.aweme.services.composer.common.Callback)
      (r3v3 com.ss.android.ugc.aweme.services.composer.common.Callback)
     binds: [B:12:0x0023, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L2d
            if (r0 != r4) goto L5b
            java.lang.Object r2 = r6.L$0
            com.ss.android.ugc.aweme.services.composer.common.BizDataCompat r2 = (com.ss.android.ugc.aweme.services.composer.common.BizDataCompat) r2
            kotlin.ResultKt.throwOnFailure(r7)
        L13:
            com.ss.android.ugc.aweme.services.composer.ICallbackService r7 = (com.ss.android.ugc.aweme.services.composer.ICallbackService) r7
            if (r7 == 0) goto L59
            if (r2 == 0) goto L2b
            java.lang.String r0 = r2.getCallbackBusinessId()
        L1d:
            com.ss.android.ugc.aweme.services.composer.common.Callback r1 = r7.getCallback(r0)
        L21:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.challenge.shoot.ShootAlbumCallback
            if (r0 == 0) goto L28
            r3 = r1
            if (r3 != 0) goto L2a
        L28:
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
        L2a:
            return r3
        L2b:
            r0 = r3
            goto L1d
        L2d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.challenge.shoot.HashTagSearchShootCameraUIAlbum r0 = r6.this$0
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.LIZIZ
            com.ss.ugc.aweme.creation.BizData r2 = r0.getBizData()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataCompat
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.services.composer.common.BizDataCompat r2 = (com.ss.android.ugc.aweme.services.composer.common.BizDataCompat) r2
        L3e:
            com.ss.android.ugc.aweme.challenge.shoot.HashTagSearchShootCameraUIAlbum r0 = r6.this$0
            java.lang.ref.Reference<android.app.Activity> r0 = r0.LIZ
            java.lang.Object r1 = r0.get()
            android.content.Context r1 = (android.content.Context) r1
            if (r1 == 0) goto L59
            com.ss.android.ugc.aweme.topic.util.ShootUtils r0 = com.ss.android.ugc.aweme.topic.util.ShootUtils.LIZ
            r6.L$0 = r2
            r6.label = r4
            java.lang.Object r7 = r0.LIZ(r1, r6)
            if (r7 != r5) goto L13
            return r5
        L57:
            r2 = r3
            goto L3e
        L59:
            r1 = r3
            goto L21
        L5b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.challenge.shoot.HashTagSearchShootCameraUIAlbum$shootAlbumCallback$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
