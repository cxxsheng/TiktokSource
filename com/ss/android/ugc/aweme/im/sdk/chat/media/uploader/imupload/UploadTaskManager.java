package com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload;

import com.ss.android.ugc.aweme.im.sdk.abtest.SettingsImageUploadConfig;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* loaded from: classes6.dex */
public final class UploadTaskManager {
    public static final UploadTaskManager LIZ = new UploadTaskManager();
    public static final ConcurrentHashMap<String, Job> LIZIZ = new ConcurrentHashMap<>();
    public static final Semaphore LIZJ = SemaphoreKt.Semaphore$default(SettingsImageUploadConfig.LIZ().LIZLLL(), 0, 2, null);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$1
            if (r0 == 0) goto L74
            r5 = r8
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$1 r5 = (com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L48
            if (r0 == r1) goto L60
            if (r0 != r2) goto L7a
            java.lang.Object r7 = r5.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r4)
        L29:
            androidx.lifecycle.ProcessLifecycleOwner$Companion r0 = androidx.lifecycle.ProcessLifecycleOwner.Companion
            androidx.lifecycle.LifecycleOwner r0 = r0.get()
            androidx.lifecycle.LifecycleCoroutineScope r0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(r0)
            r1 = 0
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$timeoutJob$1 r3 = new com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$timeoutJob$1
            r3.<init>(r7, r1)
            r4 = 3
            r2 = r1
            r5 = r1
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Job> r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZIZ
            r0.put(r7, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            kotlin.ResultKt.throwOnFailure(r4)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlinx.coroutines.Job> r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZIZ
            java.lang.Object r0 = r0.get(r7)
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            if (r0 == 0) goto L67
            r5.L$0 = r7
            r5.label = r1
            java.lang.Object r0 = r0.join(r5)
            if (r0 != r3) goto L67
            return r3
        L60:
            java.lang.Object r7 = r5.L$0
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r4)
        L67:
            kotlinx.coroutines.sync.Semaphore r0 = com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZJ
            r5.L$0 = r7
            r5.label = r2
            java.lang.Object r0 = r0.acquire(r5)
            if (r0 != r3) goto L29
            return r3
        L74:
            com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$1 r5 = new com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager$waitForSlot$1
            r5.<init>(r6, r8)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.media.uploader.imupload.UploadTaskManager.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
