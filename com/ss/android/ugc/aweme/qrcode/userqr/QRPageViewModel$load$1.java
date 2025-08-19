package com.ss.android.ugc.aweme.qrcode.userqr;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1", f = "QRPageViewModel.kt", i = {}, l = {77, 80, 85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class QRPageViewModel$load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $meta;
    public Object L$0;
    public int label;
    public final /* synthetic */ QRPageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QRPageViewModel$load$1(String str, QRPageViewModel qRPageViewModel, Continuation<? super QRPageViewModel$load$1> continuation) {
        super(2, continuation);
        this.$meta = str;
        this.this$0 = qRPageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QRPageViewModel$load$1(this.$meta, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r7 = 3
            r8 = 2
            r9 = 1
            r5 = 0
            if (r0 == 0) goto L18
            if (r0 == r9) goto L28
            if (r0 == r8) goto L6a
            if (r0 != r7) goto L92
            kotlin.ResultKt.throwOnFailure(r11)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.String r1 = r10.$meta
            com.ss.android.ugc.aweme.qrcode.data.QrNetRepo r0 = com.ss.android.ugc.aweme.qrcode.data.QrNetRepo.LIZ     // Catch: java.lang.Throwable -> L31
            r10.label = r9     // Catch: java.lang.Throwable -> L31
            java.lang.Object r11 = r0.LIZ(r1, r10)     // Catch: java.lang.Throwable -> L31
            if (r11 != r6) goto L2b
            goto L9a
        L28:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L31
        L2b:
            X.0LXS r11 = (X.C0LXS) r11     // Catch: java.lang.Throwable -> L31
            kotlin.Result.m1866constructorimpl(r11)     // Catch: java.lang.Throwable -> L31
            goto L44
        L31:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.qr.userqr.QRPageViewModel$load$1"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r11)
        L44:
            r4 = r11
            com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel r3 = r10.this$0
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r4)
            if (r0 == 0) goto L6f
            r2 = r4
            X.0LXS r2 = (X.C0LXS) r2
            r3.getClass()
            com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel.Zk1(r9, r5, r5)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1$2$1 r0 = new com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1$2$1
            r0.<init>(r3, r2, r5)
            r10.L$0 = r4
            r10.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r10)
            if (r0 != r6) goto L6f
            return r6
        L6a:
            java.lang.Object r4 = r10.L$0
            kotlin.ResultKt.throwOnFailure(r11)
        L6f:
            com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel r3 = r10.this$0
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r2 == 0) goto L15
            r3.getClass()
            r0 = 0
            com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel.Zk1(r0, r5, r2)
            kotlinx.coroutines.MainCoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1$3$1 r0 = new com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1$3$1
            r0.<init>(r3, r2, r5)
            r10.L$0 = r4
            r10.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r10)
            if (r0 != r6) goto L15
            return r6
        L92:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L9a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.qrcode.userqr.QRPageViewModel$load$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
