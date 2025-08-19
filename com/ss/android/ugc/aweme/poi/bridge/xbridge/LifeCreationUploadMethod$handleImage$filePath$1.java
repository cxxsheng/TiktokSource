package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.InterfaceC520680KNj;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleImage$filePath$1", f = "LifeCreationUploadMethod.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LifeCreationUploadMethod$handleImage$filePath$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ String $destinationPath;
    public final /* synthetic */ InterfaceC520680KNj $instance;
    public final /* synthetic */ int $quality;
    public int label;
    public final /* synthetic */ LifeCreationUploadMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCreationUploadMethod$handleImage$filePath$1(LifeCreationUploadMethod lifeCreationUploadMethod, InterfaceC520680KNj interfaceC520680KNj, String str, int i, Continuation<? super LifeCreationUploadMethod$handleImage$filePath$1> continuation) {
        super(2, continuation);
        this.this$0 = lifeCreationUploadMethod;
        this.$instance = interfaceC520680KNj;
        this.$destinationPath = str;
        this.$quality = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeCreationUploadMethod$handleImage$filePath$1(this.this$0, this.$instance, this.$destinationPath, this.$quality, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r4 = r20
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r3 = r19
            int r1 = r3.label
            r0 = 1
            if (r1 == 0) goto L13
            if (r1 != r0) goto Lc4
            kotlin.ResultKt.throwOnFailure(r4)
        L12:
            return r4
        L13:
            kotlin.ResultKt.throwOnFailure(r4)
            com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod r4 = r3.this$0
            X.0KNj r1 = r3.$instance
            java.lang.String r12 = r1.getUrl()
            r4.getClass()
            java.lang.String r5 = "file://"
            r15 = 0
            r1 = 2
            r4 = 0
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r12, r5, r15, r1, r4)
            if (r1 == 0) goto L38
            java.lang.String r13 = "file://"
            java.lang.String r14 = ""
            r16 = 4
            r17 = r4
            java.lang.String r12 = kotlin.text.StringsKt.replace$default(r12, r13, r14, r15, r16, r17)
        L38:
            java.lang.String r10 = r3.$destinationPath
            int r1 = r3.$quality
            r3.label = r0
            r14 = 216(0xd8, float:3.03E-43)
            r15 = 384(0x180, float:5.38E-43)
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r7 = "compressPic"
            java.lang.String r6 = "c.s.a.u.aw.p.ut.CommentCompileUtils"
            kotlinx.coroutines.CancellableContinuationImpl r5 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r11 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r3)
            r5.<init>(r11, r0)
            r5.initCancellability()
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L68
            android.content.Context r11 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L68
            android.net.Uri r0 = android.net.Uri.parse(r12)     // Catch: java.lang.Throwable -> L68
            java.io.InputStream r11 = bytedance.io.BdFileSystem.getInputStream(r11, r0)     // Catch: java.lang.Throwable -> L68
            kotlin.Result.m1866constructorimpl(r11)     // Catch: java.lang.Throwable -> L68
            goto L73
        L68:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r11)
        L73:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r11)
            if (r0 == 0) goto L7a
            r11 = r4
        L7a:
            if (r11 != 0) goto L92
            kotlin.Result.m1866constructorimpl(r4)
            r5.resumeWith(r4)
        L82:
            java.lang.Object r4 = r5.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L8f
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r3)
        L8f:
            if (r4 != r2) goto L12
            return r2
        L92:
            java.io.File r13 = new java.io.File     // Catch: java.lang.Throwable -> Lab
            r13.<init>(r12)     // Catch: java.lang.Throwable -> Lab
            android.graphics.Bitmap$CompressFormat r16 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> Lab
            r17 = r1
            r18 = r10
            java.io.File r0 = X.C534830KrW.LIZIZ(r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> La9
            java.lang.String r1 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> La9
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> La9
            goto Lb6
        La9:
            r0 = move-exception
            goto Lac
        Lab:
            r0 = move-exception
        Lac:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r6, r7, r8, r9)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        Lb6:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lbd
            r4 = r1
        Lbd:
            kotlin.Result.m1866constructorimpl(r4)
            r5.resumeWith(r4)
            goto L82
        Lc4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleImage$filePath$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
