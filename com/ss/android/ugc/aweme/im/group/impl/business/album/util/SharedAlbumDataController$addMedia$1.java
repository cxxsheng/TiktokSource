package com.ss.android.ugc.aweme.im.group.impl.business.album.util;

import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.model.Message;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController$addMedia$1", f = "SharedAlbumDataController.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SharedAlbumDataController$addMedia$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumDataController$addMedia$1(Message message, Continuation<? super SharedAlbumDataController$addMedia$1> continuation) {
        super(2, continuation);
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumDataController$addMedia$1(this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r4 = 1
            if (r0 == 0) goto L60
            if (r0 != r4) goto L73
            kotlin.ResultKt.throwOnFailure(r6)
        Le:
            X.0FOh r6 = (X.C393520FOh) r6
            r3 = 0
            if (r6 == 0) goto L30
            boolean r0 = r6.LIZLLL()
            if (r0 != r4) goto L27
            android.content.Context r2 = X.C1740710vI2.LIZJ()
            r1 = 2131839644(0x7f114a9c, float:1.9312545E38)
            r0 = 12
            X.C1745020vOz.LJII(r2, r1, r3, r0)
            if (r6 == 0) goto L30
        L27:
            boolean r0 = r6.LIZLLL()
            if (r0 != r4) goto L30
        L2d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController r0 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZ
            r0.getClass()
            r0 = 2131839643(0x7f114a9b, float:1.9312543E38)
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LJIIIZ(r6, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "addMedia error code: "
            r2.append(r0)
            r1 = 0
            if (r6 == 0) goto L5e
            int r0 = r6.LIZ()
            java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
        L4f:
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            if (r6 == 0) goto L5a
            java.lang.Throwable r1 = r6.LIZJ
        L5a:
            X.C556850Llw.LIZ(r0, r1)
            goto L2d
        L5e:
            r0 = r1
            goto L4f
        L60:
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController r1 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZ
            com.bytedance.im.core.model.Message r0 = r5.$message
            r5.label = r4
            r1.getClass()
            java.lang.Object r6 = com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController.LIZIZ(r0, r5)
            if (r6 != r2) goto Le
            return r2
        L73:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController$addMedia$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
