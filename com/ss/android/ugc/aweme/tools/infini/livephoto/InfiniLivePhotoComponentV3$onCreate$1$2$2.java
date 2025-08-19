package com.ss.android.ugc.aweme.tools.infini.livephoto;

import X.C429210GlY;
import X.C760580Tll;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3$onCreate$1$2$2", f = "InfiniLivePhotoComponentV3.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InfiniLivePhotoComponentV3$onCreate$1$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C429210GlY $pack;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniLivePhotoComponentV3$onCreate$1$2$2(C429210GlY c429210GlY, Continuation<? super InfiniLivePhotoComponentV3$onCreate$1$2$2> continuation) {
        super(2, continuation);
        this.$pack = c429210GlY;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniLivePhotoComponentV3$onCreate$1$2$2(this.$pack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long videoDuration;
        String videoSource;
        VEUtils.VEVideoFileInfo vEVideoFileInfo;
        InfiniPackLivePhotoData livePhotoData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (C760580Tll.LJI(this.$pack.LIZ)) {
                InfiniPackLivePhotoData livePhotoData2 = this.$pack.LIZ.getData().getLivePhotoData();
                if (livePhotoData2 != null) {
                    videoDuration = livePhotoData2.getVideoDuration();
                } else {
                    videoDuration = -1;
                }
                InfiniPackLivePhotoData livePhotoData3 = this.$pack.LIZ.getData().getLivePhotoData();
                if (livePhotoData3 != null) {
                    videoSource = livePhotoData3.getVideoSource();
                } else {
                    videoSource = null;
                }
                if (videoDuration <= 0 && videoSource != null && (vEVideoFileInfo = VEUtils.getVEVideoFileInfo(videoSource)) != null && (livePhotoData = this.$pack.LIZ.getData().getLivePhotoData()) != null) {
                    livePhotoData.setVideoRotation(vEVideoFileInfo.rotation);
                    livePhotoData.setVideoWidth(vEVideoFileInfo.width);
                    livePhotoData.setVideoHeight(vEVideoFileInfo.height);
                    livePhotoData.setVideoDuration(vEVideoFileInfo.duration);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
