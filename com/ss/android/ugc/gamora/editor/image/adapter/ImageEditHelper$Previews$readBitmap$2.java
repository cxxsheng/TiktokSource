package com.ss.android.ugc.gamora.editor.image.adapter;

import android.graphics.Bitmap;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$readBitmap$2", f = "ImageEditHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ImageEditHelper$Previews$readBitmap$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ int $maxWidth;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ ImageEditHelper.Previews this$0;
    public final /* synthetic */ ImageEditHelper this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$Previews$readBitmap$2(String str, ImageEditHelper.Previews previews, int i, ImageEditHelper imageEditHelper, Continuation<? super ImageEditHelper$Previews$readBitmap$2> continuation) {
        super(2, continuation);
        this.$path = str;
        this.this$0 = previews;
        this.$maxWidth = i;
        this.this$1 = imageEditHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$Previews$readBitmap$2(this.$path, this.this$0, this.$maxWidth, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0062 A[PHI: r5
      0x0062: PHI (r5v1 'bitmap' android.graphics.Bitmap) = (r5v0 'bitmap' android.graphics.Bitmap), (r5v2 'bitmap' android.graphics.Bitmap) binds: [B:21:0x00a8, B:9:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            if (r0 != 0) goto Ld4
            kotlin.ResultKt.throwOnFailure(r16)
            long r12 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = r15.$path
            java.lang.String r1 = "raw"
            r0 = 2
            r6 = 0
            r11 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r1, r6, r0, r11)
            r4 = 1
            if (r0 == 0) goto L74
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews r0 = r15.this$0
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r0.LIZIZ
            java.lang.String r0 = r15.$path
            java.lang.Object r1 = r1.get(r0)
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L63
            java.lang.String r3 = r15.$path
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r2, r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.Boolean r1 = com.ss.android.ttve.nativePort.TEImageInterface.convertBitmapWithRgba(r5, r3, r4)
            java.lang.String r0 = "convertBitmapWithRgba(bitmap, path, mode)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L63
        L62:
            r11 = r5
        L63:
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r9 = r15.this$1
            java.lang.String r10 = r15.$path
            if (r11 != 0) goto Lc8
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$readBitmap$2$1$1 r0 = new com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$readBitmap$2$1$1
            r0.<init>()
            r9.getClass()
            int r0 = X.C721710SCo.LIZJ
            return r11
        L74:
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options
            r3.<init>()
            r3.inMutable = r4
            int r0 = r15.$maxWidth
            if (r0 <= 0) goto L98
            r3.inJustDecodeBounds = r4
            java.lang.String r0 = r15.$path
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r3)
            int r0 = r3.outWidth
            float r1 = (float) r0
            int r0 = r15.$maxWidth
            float r0 = (float) r0
            float r1 = r1 / r0
            double r0 = (double) r1
            double r1 = java.lang.Math.ceil(r0)
            float r0 = (float) r1
            int r0 = (int) r0
            r3.inSampleSize = r0
            r3.inJustDecodeBounds = r6
        L98:
            java.lang.String r0 = r15.$path
            android.graphics.Bitmap r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r3)
            if (r5 == 0) goto L63
            java.lang.String r1 = r15.$path
            r0 = 10
            int r0 = com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager.LJ(r0, r1)
            if (r0 == 0) goto L62
            int r8 = r5.getWidth()
            int r9 = r5.getHeight()
            android.graphics.Matrix r10 = new android.graphics.Matrix
            r10.<init>()
            float r0 = (float) r0
            r10.setRotate(r0)
            r7 = r6
            r11 = r6
            android.graphics.Bitmap r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r5, r6, r7, r8, r9, r10, r11)
            r5.recycle()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            goto L63
        Lc8:
            kotlin.jvm.internal.ALambdaS16S1200100_13 r8 = new kotlin.jvm.internal.ALambdaS16S1200100_13
            r14 = 0
            r8.<init>(r9, r10, r11, r12, r14)
            r9.getClass()
            int r0 = X.C721710SCo.LIZJ
            return r11
        Ld4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$Previews$readBitmap$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
