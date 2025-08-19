package com.ss.android.ugc.gamora.editor.image.adapter;

import X.C548980LYf;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$doImageCompileCache$2$1$previewJob$1", f = "ImageEditHelper.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImageEditHelper$doImageCompileCache$2$1$previewJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $start;
    public final /* synthetic */ C548980LYf $this_run;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$doImageCompileCache$2$1$previewJob$1(ImageEditHelper imageEditHelper, C548980LYf c548980LYf, long j, Continuation<? super ImageEditHelper$doImageCompileCache$2$1$previewJob$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditHelper;
        this.$this_run = c548980LYf;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$doImageCompileCache$2$1$previewJob$1(this.this$0, this.$this_run, this.$start, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
    
        if (com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.LJ(r0) != false) goto L19;
     */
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
            r6 = 1
            if (r0 == 0) goto L6b
            if (r0 != r6) goto La7
            kotlin.ResultKt.throwOnFailure(r8)
        Le:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 == 0) goto L47
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r7.this$0
            X.0LYf r0 = r7.$this_run
            long r2 = r7.$start
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews r5 = r1.j
            com.ss.android.ugc.aweme.images.ImageEditBean r4 = r0.LIZIZ
            r5.getClass()
            java.lang.String r0 = "imageBean"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Map<java.lang.String, com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$Preview> r1 = r5.LIZ
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r0 = com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.this
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.LJIIIIZZ(r4)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$Preview r0 = (com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.Previews.Preview) r0
            if (r0 == 0) goto L66
            r0.postValue(r8)
        L3c:
            r5.LIZIZ(r0, r8)
            kotlin.jvm.internal.ALambdaS74S0100100_12 r1 = new kotlin.jvm.internal.ALambdaS74S0100100_12
            r0 = 1
            r1.<init>(r2, r8, r0)
            int r0 = X.C721710SCo.LIZJ
        L47:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r5 = r7.this$0
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "end previewJob, cost = "
            r4.append(r0)
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r7.$start
            long r2 = r2 - r0
            r4.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r5.LJIIJ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$Preview r0 = r5.LIZ(r4, r8)
            goto L3c
        L6b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r7.this$0
            java.lang.String r0 = "start previewJob"
            r1.LJIIJ(r0)
            X.0LYf r2 = r7.$this_run
            boolean r0 = r2.LIZLLL
            if (r0 != 0) goto L88
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r7.this$0
            com.ss.android.ugc.aweme.images.ImageEditBean r0 = r2.LIZIZ
            r1.getClass()
            boolean r0 = com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper.LJ(r0)
            if (r0 == 0) goto L47
        L88:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r0 = r7.this$0
            X.0SDA r4 = r0.LJFF()
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r0 = r7.this$0
            int r3 = r0.LJII()
            r7.label = r6
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$exportCurrentBitmap$2 r1 = new com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$exportCurrentBitmap$2
            r0 = 0
            r1.<init>(r4, r3, r0)
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)
            if (r8 != r5) goto Le
            return r5
        La7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$doImageCompileCache$2$1$previewJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
