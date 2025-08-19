package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.C0RJS;
import X.C1339120kqJ;
import X.C1G59;
import X.C2316808vj;
import X.C694390R5m;
import X.C701970RYq;
import X.InterfaceC687550QrG;
import X.InterfaceC688630Qt0;
import X.InterfaceC690940Qwj;
import X.InterfaceC692890Qzs;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class LivePhotoPostAssembleIntentTask extends PostAssembleIntentTask {
    public final ViewModelProvider p;
    public final Function0<InterfaceC690940Qwj> q;

    @Override // com.ss.android.ugc.aweme.photo.jump.tasks.PostAssembleIntentTask
    public final void LJIIJ() {
        C2316808vj.LIZ(true, new ALambdaS847S0100000_16(this, 387));
        ((C694390R5m) this.p.get(C694390R5m.class)).Zk1("LivePhotoPostAssembleIntentTask", false);
        super.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.photo.jump.tasks.PostAssembleIntentTask
    public final void LIZLLL(int i, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        LivePhotoModel livePhotoModelLJIIJJI = LJIIIIZZ().LJIIJJI();
        Intrinsics.checkNotNullExpressionValue(livePhotoModelLJIIJJI, "getLivePhotoModel(...)");
        if (livePhotoModelLJIIJJI.isOpen() && !TextUtils.isEmpty(livePhotoModelLJIIJJI.getVideoPath()) && new File(livePhotoModelLJIIJJI.getVideoPath()).exists()) {
            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(livePhotoModelLJIIJJI.getVideoPath());
            if (videoFileInfo != null) {
                VideoFileInfo videoFileInfo2 = new VideoFileInfo(videoFileInfo.width, videoFileInfo.height, videoFileInfo.duration, videoFileInfo.fps, videoFileInfo.bitrate, videoFileInfo.codec, videoFileInfo.keyFrameCount, -1, videoFileInfo.floatFPS, false, 0, 0);
                livePhotoModelLJIIJJI.setVideoWidth(videoFileInfo.width);
                livePhotoModelLJIIJJI.setVideoHeight(videoFileInfo.height);
                if (!LJIIIIZZ().LJLLLL() && LJIIIIZZ().LJJJI()) {
                    livePhotoModelLJIIJJI.setVideoWidth(videoFileInfo.height);
                    livePhotoModelLJIIJJI.setVideoHeight(videoFileInfo.width);
                }
                EditPreviewInfo editPreviewInfoLIZ = new C701970RYq(LJFF().getWidth(), LJFF().getHeight(), 12).LIZ(new EditVideoSegment(livePhotoModelLJIIJJI.getVideoPath(), null, videoFileInfo2));
                Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
                return;
            }
        } else {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "livephoto assemblePreviewInfo video file not exist, disable livephoto");
            livePhotoModelLJIIJJI.setOpen(false);
        }
        super.LIZLLL(i, intent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LivePhotoPostAssembleIntentTask(FragmentActivity activity, ViewModelProvider viewModelProvider, C0RJS takePhotoService, Function0<? extends InterfaceC687550QrG> cameraApi, Function0<? extends InterfaceC692890Qzs> recordControlApi, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC688630Qt0> stickerApi, Function0<? extends InterfaceC690940Qwj> beautyApi) {
        super(activity, takePhotoService, cameraApi, recordControlApi, recordRatioApi, stickerApi);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(takePhotoService, "takePhotoService");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        Intrinsics.checkNotNullParameter(beautyApi, "beautyApi");
        this.p = viewModelProvider;
        this.q = beautyApi;
    }
}
