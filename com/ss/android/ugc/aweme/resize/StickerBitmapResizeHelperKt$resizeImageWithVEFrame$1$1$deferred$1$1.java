package com.ss.android.ugc.aweme.resize;

import X.C384080Eux;
import X.C540660L2f;
import android.graphics.Bitmap;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.resize.StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1$1$deferred$1$1", f = "StickerBitmapResizeHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1$1$deferred$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    public final /* synthetic */ List<VEFrame> $frameList;
    public final /* synthetic */ MediaData $media;
    public final /* synthetic */ C384080Eux $resizeParams;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1$1$deferred$1$1(MediaData mediaData, C384080Eux c384080Eux, List<VEFrame> list, Continuation<? super StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1$1$deferred$1$1> continuation) {
        super(2, continuation);
        this.$media = mediaData;
        this.$resizeParams = c384080Eux;
        this.$frameList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StickerBitmapResizeHelperKt$resizeImageWithVEFrame$1$1$deferred$1$1(this.$media, this.$resizeParams, this.$frameList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VEFrame vEFrameCreateByteBufferFrame;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MediaData mediaData = this.$media;
            String str = mediaData.LIZ;
            if (str == null) {
                str = "";
            }
            Bitmap bitmapLIZIZ = EffectImageResizeUtilsKt.LIZIZ(str, Bitmap.Config.ARGB_8888, this.$resizeParams, new int[]{mediaData.LJII, mediaData.LJIIIIZZ});
            if (bitmapLIZIZ != null && (vEFrameCreateByteBufferFrame = VEFrame.createByteBufferFrame(bitmapLIZIZ, System.currentTimeMillis())) != null) {
                Boxing.boxBoolean(this.$frameList.add(vEFrameCreateByteBufferFrame));
            }
            C540660L2f.LJI(bitmapLIZIZ);
            return bitmapLIZIZ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
