package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker;

import X.C1FD4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerScanManager$getDevicePhotoList$1", f = "UploadPicStickerScanManager.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class UploadPicStickerScanManager$getDevicePhotoList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ UploadPicStickerScanManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadPicStickerScanManager$getDevicePhotoList$1(UploadPicStickerScanManager uploadPicStickerScanManager, Continuation<? super UploadPicStickerScanManager$getDevicePhotoList$1> continuation) {
        super(2, continuation);
        this.this$0 = uploadPicStickerScanManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadPicStickerScanManager$getDevicePhotoList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<MediaModel> listSubList;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.LJIILIIL.isEmpty()) {
                UploadPicStickerScanManager uploadPicStickerScanManager = this.this$0;
                if (uploadPicStickerScanManager.LJIIIIZZ && ((ArrayList) uploadPicStickerScanManager.LJIILIIL).size() >= this.this$0.LJ.invoke().intValue()) {
                    if (((ArrayList) this.this$0.LJIILIIL).size() == this.this$0.LJ.invoke().intValue()) {
                        listSubList = this.this$0.LJIILIIL;
                    } else {
                        UploadPicStickerScanManager uploadPicStickerScanManager2 = this.this$0;
                        listSubList = ((ArrayList) uploadPicStickerScanManager2.LJIILIIL).subList(0, uploadPicStickerScanManager2.LJ.invoke().intValue());
                    }
                    UploadPicStickerScanManager uploadPicStickerScanManager3 = this.this$0;
                    uploadPicStickerScanManager3.LIZJ.LJIIIIZZ = true;
                    C1FD4 c1fd4 = uploadPicStickerScanManager3.LJIIJ;
                    if (c1fd4 != null) {
                        c1fd4.LIZJ(listSubList);
                    }
                    Boxing.boxInt(0);
                    return Unit.INSTANCE;
                }
            }
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1 uploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1 = new UploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, uploadPicStickerScanManager$getDevicePhotoList$1$mediaData$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<? extends MediaModel> list = (List) obj;
        if (list != null) {
            UploadPicStickerScanManager uploadPicStickerScanManager4 = this.this$0;
            ((ArrayList) uploadPicStickerScanManager4.LJIILIIL).clear();
            ((ArrayList) uploadPicStickerScanManager4.LJIILIIL).addAll(list);
            C1FD4 c1fd42 = uploadPicStickerScanManager4.LJIIJ;
            if (c1fd42 != null) {
                c1fd42.LIZJ(list);
            }
        }
        return Unit.INSTANCE;
    }
}
