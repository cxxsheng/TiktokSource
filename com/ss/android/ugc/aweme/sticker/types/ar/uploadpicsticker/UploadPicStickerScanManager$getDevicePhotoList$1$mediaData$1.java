package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker;

import X.C701270RVy;
import android.content.Context;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1", f = "UploadPicStickerScanManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MediaModel>>, Object> {
    public int label;
    public final /* synthetic */ UploadPicStickerScanManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1(UploadPicStickerScanManager uploadPicStickerScanManager, Continuation<? super UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1> continuation) {
        super(2, continuation);
        this.this$0 = uploadPicStickerScanManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MediaModel>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            UploadPicStickerScanManager uploadPicStickerScanManager = this.this$0;
            Context context = uploadPicStickerScanManager.LIZLLL;
            int iIntValue = uploadPicStickerScanManager.LJ.invoke().intValue();
            UploadPicStickerScanManager uploadPicStickerScanManager2 = this.this$0;
            return C701270RVy.LIZ(context, iIntValue, uploadPicStickerScanManager2.LJFF, false, uploadPicStickerScanManager2.LJI);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
