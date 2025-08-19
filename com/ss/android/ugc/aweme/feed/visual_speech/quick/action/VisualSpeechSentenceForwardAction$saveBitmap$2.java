package com.ss.android.ugc.aweme.feed.visual_speech.quick.action;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$saveBitmap$2", f = "VisualSpeechSentenceForwardAction.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VisualSpeechSentenceForwardAction$saveBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSpeechSentenceForwardAction$saveBitmap$2(Context context, Bitmap bitmap, Continuation<? super VisualSpeechSentenceForwardAction$saveBitmap$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VisualSpeechSentenceForwardAction$saveBitmap$2(this.$context, this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto L8d
            kotlin.ResultKt.throwOnFailure(r9)
            java.io.File r2 = new java.io.File
            android.content.Context r0 = r8.$context
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
            java.lang.String r0 = "main_architecture/visual_speech"
            r2.<init>(r1, r0)
            boolean r0 = r2.exists()
            if (r0 != 0) goto L20
            r2.mkdirs()
        L20:
            java.io.File r7 = new java.io.File
            java.lang.String r0 = "ai_sentence_forward.jpg"
            r7.<init>(r2, r0)
            boolean r0 = r7.exists()
            if (r0 == 0) goto L30
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7)
        L30:
            r1 = 0
            r7.createNewFile()     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7a
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7a
            r6.<init>(r7)     // Catch: java.lang.Exception -> L56 java.lang.Throwable -> L7a
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L53
            android.graphics.Bitmap r2 = r8.$bitmap     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L78
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L78
            r0 = 95
            r2.compress(r1, r0, r5)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L78
            r5.flush()
            r5.close()
            goto L70
        L4e:
            r4 = move-exception
            goto L59
        L50:
            r0 = move-exception
            r5 = r1
            goto L7d
        L53:
            r4 = move-exception
            r5 = r1
            goto L59
        L56:
            r4 = move-exception
            r5 = r1
            r6 = r5
        L59:
            java.lang.String r3 = "c.s.a.u.aw.f.vis3.q.act1.VisualSpeechSentenceForwardAction$saveBitmap$2"
            java.lang.String r2 = "invokeSuspend"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L78
            if (r5 == 0) goto L69
            r5.flush()
        L69:
            if (r5 == 0) goto L6e
            r5.close()
        L6e:
            if (r6 == 0) goto L73
        L70:
            r6.close()
        L73:
            java.lang.String r0 = r7.getAbsolutePath()
            return r0
        L78:
            r0 = move-exception
            goto L7d
        L7a:
            r0 = move-exception
            r6 = r1
            r5 = r1
        L7d:
            if (r5 == 0) goto L82
            r5.flush()
        L82:
            if (r5 == 0) goto L87
            r5.close()
        L87:
            if (r6 == 0) goto L8c
            r6.close()
        L8c:
            throw r0
        L8d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.visual_speech.quick.action.VisualSpeechSentenceForwardAction$saveBitmap$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
