package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import X.C468370IIe;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadDataFromLocalCache$1", f = "UploadThirdAppInfoManager.kt", i = {0, 1}, l = {207, 69}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes3.dex */
public final class UploadThirdAppInfoManager$uploadDataFromLocalCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C468370IIe $dbHelper;
    public final /* synthetic */ CompletableJob $job;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadThirdAppInfoManager$uploadDataFromLocalCache$1(C468370IIe c468370IIe, CompletableJob completableJob, Continuation<? super UploadThirdAppInfoManager$uploadDataFromLocalCache$1> continuation) {
        super(2, continuation);
        this.$dbHelper = c468370IIe;
        this.$job = completableJob;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadThirdAppInfoManager$uploadDataFromLocalCache$1(this.$dbHelper, this.$job, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:15:0x005d, B:17:0x0063, B:19:0x006f), top: B:29:0x005d }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) throws java.lang.Throwable {
        /*
            r15 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r15.label
            r5 = 2
            r0 = 1
            r4 = 0
            if (r1 == 0) goto L3b
            if (r1 == r0) goto L2b
            if (r1 != r5) goto L23
            java.lang.Object r3 = r15.L$3
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r10 = r15.L$2
            kotlinx.coroutines.CompletableJob r10 = (kotlinx.coroutines.CompletableJob) r10
            java.lang.Object r11 = r15.L$1
            X.0IIe r11 = (X.C468370IIe) r11
            java.lang.Object r2 = r15.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r16)     // Catch: java.lang.Throwable -> L9f
            goto L5d
        L23:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L2b:
            java.lang.Object r10 = r15.L$2
            kotlinx.coroutines.CompletableJob r10 = (kotlinx.coroutines.CompletableJob) r10
            java.lang.Object r11 = r15.L$1
            X.0IIe r11 = (X.C468370IIe) r11
            java.lang.Object r2 = r15.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r16)
            goto L53
        L3b:
            kotlin.ResultKt.throwOnFailure(r16)
            kotlinx.coroutines.sync.Mutex r2 = com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager.LIZIZ
            X.0IIe r11 = r15.$dbHelper
            kotlinx.coroutines.CompletableJob r10 = r15.$job
            r15.L$0 = r2
            r15.L$1 = r11
            r15.L$2 = r10
            r15.label = r0
            java.lang.Object r0 = r2.lock(r4, r15)
            if (r0 != r6) goto L53
            return r6
        L53:
            java.util.List r0 = r11.LIZLLL()     // Catch: java.lang.Throwable -> L9f
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L5d:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L99
            java.lang.Object r8 = r3.next()     // Catch: java.lang.Throwable -> La1
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AppInfoDto r8 = (com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AppInfoDto) r8     // Catch: java.lang.Throwable -> La1
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r0 = r8.getData()     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L5d
            java.lang.String r7 = "load_cache_data"
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r0 = r8.getData()     // Catch: java.lang.Throwable -> La1
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.AdInfo r1 = r0.getAdInfo()     // Catch: java.lang.Throwable -> La1
            r0 = 0
            X.C1552200qNz.LIZ(r7, r1, r0, r0, r0)     // Catch: java.lang.Throwable -> La1
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager r9 = com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager.LIZ     // Catch: java.lang.Throwable -> La1
            com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoRequestBody r12 = r8.getData()     // Catch: java.lang.Throwable -> La1
            int r13 = r8.getLocalRetryTimes()     // Catch: java.lang.Throwable -> La1
            r14 = 1
            r15.L$0 = r2     // Catch: java.lang.Throwable -> La1
            r15.L$1 = r11     // Catch: java.lang.Throwable -> La1
            r15.L$2 = r10     // Catch: java.lang.Throwable -> La1
            r15.L$3 = r3     // Catch: java.lang.Throwable -> La1
            r15.label = r5     // Catch: java.lang.Throwable -> La1
            java.lang.Object r0 = r9.LJFF(r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Throwable -> La1
            if (r0 != r6) goto L5d
            return r6
        L99:
            r2.unlock(r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9f:
            r0 = move-exception
            goto La2
        La1:
            r0 = move-exception
        La2:
            r2.unlock(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager$uploadDataFromLocalCache$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
