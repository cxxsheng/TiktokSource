package com.ss.android.ugc.gamora.editor.image.adapter;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$generateImageEditorPreview$2", f = "ImageEditHelper.kt", i = {0, 1}, l = {901, 304}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes6.dex */
public final class ImageEditHelper$generateImageEditorPreview$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ int $height;
    public final /* synthetic */ ImageEditBean $imageBean;
    public final /* synthetic */ int $width;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ ImageEditHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditHelper$generateImageEditorPreview$2(ImageEditHelper imageEditHelper, ImageEditBean imageEditBean, int i, int i2, Continuation<? super ImageEditHelper$generateImageEditorPreview$2> continuation) {
        super(2, continuation);
        this.this$0 = imageEditHelper;
        this.$imageBean = imageEditBean;
        this.$width = i;
        this.$height = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditHelper$generateImageEditorPreview$2(this.this$0, this.$imageBean, this.$width, this.$height, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(5:(1:(1:(7:6|37|7|35|25|26|27)(2:10|11))(1:12))(2:13|(1:15))|35|25|26|27)|33|16|(1:18)|19|(1:21)|22|(1:24)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b8, code lost:
    
        r0 = th;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            r16 = this;
            r5 = r17
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r11 = r16
            int r0 = r11.label
            r3 = 2
            r1 = 1
            r12 = 0
            if (r0 == 0) goto L3b
            if (r0 == r1) goto L27
            if (r0 != r3) goto L1f
            java.lang.Object r2 = r11.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L1c
            goto L9d
        L1c:
            r0 = move-exception
            goto Lbb
        L1f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L27:
            int r10 = r11.I$1
            int r9 = r11.I$0
            java.lang.Object r8 = r11.L$2
            com.ss.android.ugc.aweme.images.ImageEditBean r8 = (com.ss.android.ugc.aweme.images.ImageEditBean) r8
            java.lang.Object r6 = r11.L$1
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r6 = (com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper) r6
            java.lang.Object r2 = r11.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5b
        L3b:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r6 = r11.this$0
            kotlinx.coroutines.sync.Mutex r2 = r6.k
            com.ss.android.ugc.aweme.images.ImageEditBean r8 = r11.$imageBean
            int r9 = r11.$width
            int r10 = r11.$height
            r11.L$0 = r2
            r11.L$1 = r6
            r11.L$2 = r8
            r11.I$0 = r9
            r11.I$1 = r10
            r11.label = r1
            java.lang.Object r0 = r2.lock(r12, r11)
            if (r0 != r4) goto L5b
            return r4
        L5b:
            kotlinx.coroutines.Job r0 = r6.f13844m     // Catch: java.lang.Throwable -> Lb8
            if (r0 == 0) goto L62
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r12, r1, r12)     // Catch: java.lang.Throwable -> Lb8
        L62:
            r6.f13844m = r12     // Catch: java.lang.Throwable -> Lb8
            X.0SD9 r7 = r6.l     // Catch: java.lang.Throwable -> Lb8
            if (r7 != 0) goto L8e
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r6.a     // Catch: java.lang.Throwable -> Lb8
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = r0.getCreationId()     // Catch: java.lang.Throwable -> Lb8
            X.0SD9 r7 = r6.LIZ(r0)     // Catch: java.lang.Throwable -> Lb8
            r6.l = r7     // Catch: java.lang.Throwable -> Lb8
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r6.a     // Catch: java.lang.Throwable -> Lb8
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r0 = r0.getCreationId()     // Catch: java.lang.Throwable -> Lb8
            X.C0SDU.LIZ(r7, r0)     // Catch: java.lang.Throwable -> Lb8
            kotlin.jvm.internal.ALambdaS844S0100000_13 r1 = new kotlin.jvm.internal.ALambdaS844S0100000_13     // Catch: java.lang.Throwable -> Lb8
            r0 = 748(0x2ec, float:1.048E-42)
            r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> Lb8
            int r0 = X.C721710SCo.LIZJ     // Catch: java.lang.Throwable -> Lb8
        L8e:
            r11.L$0 = r2     // Catch: java.lang.Throwable -> Lb8
            r11.L$1 = r12     // Catch: java.lang.Throwable -> Lb8
            r11.L$2 = r12     // Catch: java.lang.Throwable -> Lb8
            r11.label = r3     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object r5 = r6.LIZIZ(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lb8
            if (r5 != r4) goto L9d
            return r4
        L9d:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5     // Catch: java.lang.Throwable -> Lba
            r2.unlock(r12)
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper r1 = r11.this$0
            kotlinx.coroutines.CoroutineScope r10 = r1.c
            kotlinx.coroutines.CoroutineDispatcher r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$generateImageEditorPreview$2$2$1 r13 = new com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$generateImageEditorPreview$2$2$1
            r13.<init>(r1, r12)
            r14 = 2
            r15 = r12
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r10, r11, r12, r13, r14, r15)
            r1.f13844m = r0
            return r5
        Lb8:
            r0 = move-exception
            goto Lbb
        Lba:
            r0 = move-exception
        Lbb:
            r2.unlock(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper$generateImageEditorPreview$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
