package com.ss.android.ugc.aweme.profile.ui;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity$doUploadOpt$2", f = "ProfileCoverCropActivity.kt", i = {0, 1}, l = {610, 403}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes5.dex */
public final class ProfileCoverCropActivity$doUploadOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ ProfileCoverCropActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCoverCropActivity$doUploadOpt$2(ProfileCoverCropActivity profileCoverCropActivity, Continuation<? super ProfileCoverCropActivity$doUploadOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = profileCoverCropActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileCoverCropActivity$doUploadOpt$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #0 {all -> 0x0084, blocks: (B:16:0x0056, B:17:0x0059, B:19:0x005d, B:22:0x0063, B:24:0x006a, B:25:0x006f, B:27:0x0073), top: B:35:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063 A[Catch: all -> 0x0084, TRY_ENTER, TryCatch #0 {all -> 0x0084, blocks: (B:16:0x0056, B:17:0x0059, B:19:0x005d, B:22:0x0063, B:24:0x006a, B:25:0x006f, B:27:0x0073), top: B:35:0x0056 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r5 = 2
            r0 = 1
            r4 = 0
            if (r1 == 0) goto L2c
            if (r1 == r0) goto L20
            if (r1 != r5) goto L18
            java.lang.Object r3 = r7.L$1
            com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity r3 = (com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity) r3
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            goto L56
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L20:
            java.lang.Object r3 = r7.L$1
            com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity r3 = (com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity) r3
            java.lang.Object r2 = r7.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L40
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.sync.Mutex r2 = com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity.x
            com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity r3 = r7.this$0
            r7.L$0 = r2
            r7.L$1 = r3
            r7.label = r0
            java.lang.Object r0 = r2.lock(r4, r7)
            if (r0 != r6) goto L40
            return r6
        L40:
            kotlinx.coroutines.CoroutineDispatcher r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()     // Catch: java.lang.Throwable -> L86
            com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity$doUploadOpt$2$1$path$1 r0 = new com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity$doUploadOpt$2$1$path$1     // Catch: java.lang.Throwable -> L86
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L86
            r7.L$0 = r2     // Catch: java.lang.Throwable -> L86
            r7.L$1 = r3     // Catch: java.lang.Throwable -> L86
            r7.label = r5     // Catch: java.lang.Throwable -> L86
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r7)     // Catch: java.lang.Throwable -> L86
            if (r8 != r6) goto L59
            return r6
        L56:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L84
        L59:
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Throwable -> L84
            if (r8 != 0) goto L63
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L84
            r2.unlock(r4)
            return r0
        L63:
            r3.getClass()     // Catch: java.lang.Throwable -> L84
            X.029J r1 = r3.w     // Catch: java.lang.Throwable -> L84
            if (r1 == 0) goto L6f
            java.lang.String r0 = "upload_image"
            r1.LIZJ(r0)     // Catch: java.lang.Throwable -> L84
        L6f:
            X.0KvS r0 = r3.o     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L7e
            r0.d = r8     // Catch: java.lang.Throwable -> L84
            X.0KvR r1 = new X.0KvR     // Catch: java.lang.Throwable -> L84
            r1.<init>(r0, r8)     // Catch: java.lang.Throwable -> L84
            r0 = 0
            com.ss.android.cloudcontrol.library.utils.Worker.postMain(r1, r0)     // Catch: java.lang.Throwable -> L84
        L7e:
            r2.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L84:
            r0 = move-exception
            goto L87
        L86:
            r0 = move-exception
        L87:
            r2.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity$doUploadOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
