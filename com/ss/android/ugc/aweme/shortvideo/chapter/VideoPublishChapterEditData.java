package com.ss.android.ugc.aweme.shortvideo.chapter;

import X.C2268221DjV;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoPublishChapterEditData implements Parcelable, IChapterEditData {
    public static final Parcelable.Creator<VideoPublishChapterEditData> CREATOR = new Parcelable.Creator<VideoPublishChapterEditData>() { // from class: X.0RzO
        @Override // android.os.Parcelable.Creator
        public final VideoPublishChapterEditData[] newArray(int i) {
            return new VideoPublishChapterEditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoPublishChapterEditData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoPublishChapterEditData((VideoPublishEditModel) parcel.readParcelable(VideoPublishChapterEditData.class.getClassLoader()));
        }
    };
    public final VideoPublishEditModel model;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.model, i);
    }

    public final VideoPublishEditModel getModel() {
        return this.model;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getNleData() {
        return this.model.getNleData();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getOriginalResolution() {
        return EditPageModelExtension.LJ(this.model);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public boolean hasLegalChapter() {
        return this.model.hasLegalChapter();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public int videoHeight() {
        return this.model.videoHeight();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public int videoWidth() {
        return this.model.videoWidth();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getCreationId() {
        return this.model.getEditContextModel().getCreationId();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public Chapter getDraftChapter() {
        Chapter draftChapter = this.model.getDraftChapter();
        Intrinsics.checkNotNullExpressionValue(draftChapter, "getDraftChapter(...)");
        return draftChapter;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.model.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public PublishModel getPublishModel() {
        PublishModel publishModel = this.model.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getResolution() {
        String videoResolution = this.model.getVideoResolution();
        Intrinsics.checkNotNullExpressionValue(videoResolution, "getVideoResolution(...)");
        return videoResolution;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getFirstOriginSoundPath() {
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        String audioPath;
        EditPreviewInfo previewInfo = this.model.getPreviewInfo();
        if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) == null || (audioPath = editVideoSegment.getAudioPath()) == null) {
            return "";
        }
        return audioPath;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public String getFirstVideoPath() {
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        String videoPath;
        EditPreviewInfo previewInfo = this.model.getPreviewInfo();
        if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) == null || (videoPath = editVideoSegment.getVideoPath()) == null) {
            return "";
        }
        return videoPath;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public boolean isFromShoot() {
        String contentSource;
        EditReportModel editReportModel = this.model.getEditReportModel();
        if (editReportModel != null) {
            contentSource = editReportModel.getContentSource();
        } else {
            contentSource = null;
        }
        return Intrinsics.areEqual(contentSource, "shoot");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public boolean isSupportPublishType() {
        if (this.model.isImageEditMode() || C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this.model, false)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long getVideoDurationMS() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r9.model
            long r1 = r0.editVideoDuration
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto Lb
            return r1
        Lb:
            com.bytedance.ies.nle.editor_jni.NLEEditor r1 = X.C0SRG.LIZ()     // Catch: java.lang.Throwable -> L2c
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r9.model     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = r0.getNLEModelString()     // Catch: java.lang.Throwable -> L2c
            r1.LJIILIIL(r0)     // Catch: java.lang.Throwable -> L2c
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r1.LJIIIZ()     // Catch: java.lang.Throwable -> L2c
            long r5 = r0.getDuration()     // Catch: java.lang.Throwable -> L2c
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0     // Catch: java.lang.Throwable -> L2c
            long r5 = r5 / r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L2a
            goto L41
        L2a:
            r4 = move-exception
            goto L2f
        L2c:
            r4 = move-exception
            r5 = 0
        L2f:
            java.lang.String r3 = "c.s.a.u.aw.sho.cha3.vid166"
            java.lang.String r2 = "gvidums"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L41:
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L46
            return r5
        L46:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r9.model
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r0.getPreviewInfo()
            if (r0 == 0) goto L6e
            java.util.List r0 = r0.getVideoList()
            if (r0 == 0) goto L6e
            java.util.Iterator r2 = r0.iterator()
        L58:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment r0 = (com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment) r0
            com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo r0 = r0.getVideoFileInfo()
            long r0 = r0.getDuration()
            long r7 = r7 + r0
            goto L58
        L6e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.chapter.VideoPublishChapterEditData.getVideoDurationMS():long");
    }

    public VideoPublishChapterEditData(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData
    public void setDraftChapter(Chapter value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.model.setDraftChapter(value);
    }
}
