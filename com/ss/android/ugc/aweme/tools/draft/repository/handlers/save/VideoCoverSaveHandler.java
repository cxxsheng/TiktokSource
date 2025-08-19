package com.ss.android.ugc.aweme.tools.draft.repository.handlers.save;

import X.C0TW1;
import X.C0TWK;
import X.C318930CVk;
import X.C426320Ggt;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes11.dex */
public final class VideoCoverSaveHandler extends SimpleDraftSaveHandler {
    public static void LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        EventBus.getDefault().post(new C318930CVk(str));
    }

    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        AwemeDraftModel awemeDraftModelLJJIJ;
        ImportModel importModel;
        VideoImageMixFastImportData videoImageMixFastImportData;
        String coverPath;
        AwemeDraftModel awemeDraftModelLJJIJ2;
        PublishModel publish;
        CoverPublishModel coverPublishModel;
        String videoCropCoverPath;
        AwemeDraftModel awemeDraftModelLJJIJ3;
        PublishModel publish2;
        String coverImagePath;
        AwemeDraftModel awemeDraftModelLJJIJ4;
        MVModel mv;
        MvCreateVideoData mvCreateVideoData;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI()) != null) {
            arrayList.add(C0TWK.LIZJ(multiEditVideoStatusRecordDataLJJLJLI.coverImagePath, "multi_edit_cover_img.png", DraftResourceType.ROOT, new ALambdaS491S0200000_18(multiEditVideoStatusRecordDataLJJLJLI, this, 110)));
        }
        AwemeDraft awemeDraft2 = params.LIZIZ;
        if (awemeDraft2 != null && (awemeDraftModelLJJIJ4 = awemeDraft2.LJJIJ()) != null && (mv = awemeDraftModelLJJIJ4.getMv()) != null && (mvCreateVideoData = mv.getMvCreateVideoData()) != null) {
            arrayList.add(C0TWK.LIZJ(mvCreateVideoData.videoCoverImgPath, "mv_video_cover.png", DraftResourceType.ROOT, new ALambdaS491S0200000_18(mvCreateVideoData, this, 111)));
        }
        AwemeDraft awemeDraft3 = params.LIZIZ;
        if (awemeDraft3 != null && (awemeDraftModelLJJIJ3 = awemeDraft3.LJJIJ()) != null && (publish2 = awemeDraftModelLJJIJ3.getPublish()) != null && (coverImagePath = publish2.getCoverImagePath()) != null) {
            arrayList.add(C0TWK.LIZJ(coverImagePath, "cover.png", DraftResourceType.ROOT, new ALambdaS491S0200000_18((C426320Ggt) params, (C426320Ggt<VideoPublishEditModel>) this, (VideoCoverSaveHandler) 112)));
        }
        AwemeDraft awemeDraft4 = params.LIZIZ;
        if (awemeDraft4 != null && (awemeDraftModelLJJIJ2 = awemeDraft4.LJJIJ()) != null && (publish = awemeDraftModelLJJIJ2.getPublish()) != null && (coverPublishModel = publish.getCoverPublishModel()) != null && (videoCropCoverPath = coverPublishModel.getVideoCropCoverPath()) != null) {
            arrayList.add(C0TWK.LIZJ(videoCropCoverPath, "video_crop_cover.png", DraftResourceType.ROOT, new ALambdaS491S0200000_18((C426320Ggt) params, (C426320Ggt<VideoPublishEditModel>) this, (VideoCoverSaveHandler) 113)));
        }
        AwemeDraft awemeDraft5 = params.LIZIZ;
        if (awemeDraft5 != null && (awemeDraftModelLJJIJ = awemeDraft5.LJJIJ()) != null && (importModel = awemeDraftModelLJJIJ.getImport()) != null && (videoImageMixFastImportData = importModel.getVideoImageMixFastImportData()) != null && (coverPath = videoImageMixFastImportData.getCoverPath()) != null) {
            arrayList.add(C0TWK.LIZJ(coverPath, "mix_fast_import_cover.png", DraftResourceType.ROOT, new ALambdaS491S0200000_18((C426320Ggt) params, (C426320Ggt<VideoPublishEditModel>) this, (VideoCoverSaveHandler) 114)));
        }
        return arrayList;
    }
}
