package com.ss.android.ugc.aweme.feed.search_picture.util;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureHelper$saveBitmap$2", f = "FeedSearchPictureHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FeedSearchPictureHelper$saveBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedSearchPictureHelper$saveBitmap$2(Context context, Bitmap bitmap, Continuation<? super FeedSearchPictureHelper$saveBitmap$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedSearchPictureHelper$saveBitmap$2(this.$context, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8 A[Catch: Exception -> 0x00ac, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ac, blocks: (B:50:0x00a3, B:52:0x00a8), top: B:63:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "invokeSuspend"
            java.lang.String r4 = "c.s.a.u.aw.f.sea296.uti.FeedSearchPictureHelper$saveBitmap$2"
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r11.label
            if (r0 != 0) goto Lbb
            kotlin.ResultKt.throwOnFailure(r12)
            java.io.File r2 = new java.io.File
            android.content.Context r0 = r11.$context
            r10 = 0
            if (r0 == 0) goto L3c
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
        L1d:
            java.lang.String r0 = "main_architecture/search_picture"
            r2.<init>(r1, r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto L2b
            r2.mkdirs()
        L2b:
            java.io.File r8 = new java.io.File
            java.lang.String r0 = "to_be_searched_picture.jpg"
            r8.<init>(r2, r0)
            boolean r0 = r8.exists()
            if (r0 == 0) goto L3e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r8)
            goto L3e
        L3c:
            r1 = r10
            goto L1d
        L3e:
            r8.createNewFile()     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            r3.<init>(r8)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9e
            java.io.BufferedOutputStream r9 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            r9.<init>(r3)     // Catch: java.lang.Throwable -> L68 java.lang.Exception -> L6b
            android.graphics.Bitmap r2 = r11.$bitmap     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L9c
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L9c
            r0 = 95
            r2.compress(r1, r0, r9)     // Catch: java.lang.Exception -> L66 java.lang.Throwable -> L9c
            r9.flush()     // Catch: java.lang.Exception -> L5c
            r9.close()     // Catch: java.lang.Exception -> L5c
            r0 = r10
            goto L60
        L5c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
        L60:
            r3.close()
            if (r0 == 0) goto L97
            return r10
        L66:
            r0 = move-exception
            goto L71
        L68:
            r1 = move-exception
            r9 = r10
            goto La1
        L6b:
            r0 = move-exception
            r9 = r10
            goto L71
        L6e:
            r0 = move-exception
            r3 = r10
            r9 = r10
        L71:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r2 = "saveBitmap"
            java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L9c
            r0 = 6
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)     // Catch: java.lang.Throwable -> L9c
            if (r9 == 0) goto L83
            r9.flush()     // Catch: java.lang.Exception -> L89
        L83:
            if (r9 == 0) goto L8e
            r9.close()     // Catch: java.lang.Exception -> L89
            goto L8e
        L89:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            goto L8f
        L8e:
            r0 = r10
        L8f:
            if (r3 == 0) goto L94
            r3.close()
        L94:
            if (r0 == 0) goto L97
            return r10
        L97:
            java.lang.String r0 = r8.getAbsolutePath()
            return r0
        L9c:
            r1 = move-exception
            goto La1
        L9e:
            r1 = move-exception
            r3 = r10
            r9 = r10
        La1:
            if (r9 == 0) goto La6
            r9.flush()     // Catch: java.lang.Exception -> Lac
        La6:
            if (r9 == 0) goto Lb1
            r9.close()     // Catch: java.lang.Exception -> Lac
            goto Lb1
        Lac:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            goto Lb2
        Lb1:
            r0 = r10
        Lb2:
            if (r3 == 0) goto Lb7
            r3.close()
        Lb7:
            if (r0 == 0) goto Lba
            return r10
        Lba:
            throw r1
        Lbb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.search_picture.util.FeedSearchPictureHelper$saveBitmap$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
