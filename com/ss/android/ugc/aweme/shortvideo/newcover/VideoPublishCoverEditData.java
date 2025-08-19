package com.ss.android.ugc.aweme.shortvideo.newcover;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.newcover.VideoPublishCoverEditData;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoPublishCoverEditData implements Parcelable, ICoverEditData {
    public static final Parcelable.Creator<VideoPublishCoverEditData> CREATOR = new Parcelable.Creator<VideoPublishCoverEditData>() { // from class: X.0RyS
        @Override // android.os.Parcelable.Creator
        public final VideoPublishCoverEditData[] newArray(int i) {
            return new VideoPublishCoverEditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoPublishCoverEditData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoPublishCoverEditData((VideoPublishEditModel) parcel.readParcelable(VideoPublishCoverEditData.class.getClassLoader()));
        }
    };
    public final VideoPublishEditModel model;
    public float videoCoverStartTimeInMilliseconds;
    public float videoCoverStartTimeInSeconds;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean getShowRecommendCover() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isReeditAfterPublish() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isSlidesBigCover() {
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.model, i);
    }

    public final VideoPublishEditModel getModel() {
        return this.model;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public float getVideoCoverStartTimeInMilliseconds() {
        return this.videoCoverStartTimeInMilliseconds;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public float getVideoCoverStartTimeInSeconds() {
        return this.videoCoverStartTimeInSeconds;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void clearNleCoverDraftModel() {
        this.model.clearNleCoverDraftModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public int getInMultiContent() {
        return MobUtilsKt.LJJJJLL(this.model);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public NleCoverEditDraftModel getNleCoverEditDraftModel() {
        return this.model.getNleCoverEditDraftModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isImageEditMode() {
        return this.model.isImageEditMode();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isMvThemeVideoType() {
        return this.model.isMvThemeVideoType();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String getAwemeId() {
        String str = this.model.awemeId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public CoverPublishModel getCoverPublishModel() {
        CoverPublishModel coverPublishModel = this.model.getCoverPublishModel();
        Intrinsics.checkNotNullExpressionValue(coverPublishModel, "getCoverPublishModel(...)");
        return coverPublishModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public EditContextModel getEditContextModel() {
        EditContextModel editContextModel = this.model.getEditContextModel();
        Intrinsics.checkNotNullExpressionValue(editContextModel, "getEditContextModel(...)");
        return editContextModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.model.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean getHasUserSelectCover() {
        Boolean hasUserSelectCover = this.model.getHasUserSelectCover();
        Intrinsics.checkNotNullExpressionValue(hasUserSelectCover, "getHasUserSelectCover(...)");
        return hasUserSelectCover.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public PublishModel getPublishModel() {
        PublishModel publishModel = this.model.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String getRecommendCoverTaskId() {
        String recommendCoverTaskId = this.model.getRecommendCoverTaskId();
        Intrinsics.checkNotNullExpressionValue(recommendCoverTaskId, "getRecommendCoverTaskId(...)");
        return recommendCoverTaskId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String getUploadPath() {
        return this.model.getEditMusicModel().getUploadPath();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isCoverImageEdited() {
        return this.model.getPublishModel().isCoverImageEdited();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isFromEditAwemePage() {
        return Intrinsics.areEqual(getEditReportModel().getShootWay(), "reedit");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3 A[PHI: r0
      0x00b3: PHI (r0v28 java.lang.String) = (r0v11 java.lang.String), (r0v21 java.lang.String), (r0v36 java.lang.String) binds: [B:20:0x00b0, B:17:0x0095, B:8:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String buildFinishCoverPath() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r4.model
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setHasUserSelectCover(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            boolean r0 = r0.isMvThemeVideoType()
            java.lang.String r2 = ""
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r4.model
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            r1.generateVideoCoverPath(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData r1 = r0.mvCreateVideoData
            java.lang.String r0 = r0.getVideoCoverPath()
            if (r0 != 0) goto L29
            r0 = r2
        L29:
            r1.videoCoverImgPath = r0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            java.lang.String r0 = r0.getVideoCoverPath()
            if (r0 != 0) goto Lb3
        L33:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            r0.setVideoCoverPath(r2)
            return r2
        L39:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            boolean r0 = r0.isMultiVideoEditWithPhoto()
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = r4.model
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r1 = r2.multiEditVideoRecordData
            java.lang.String r0 = X.C0S7X.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r2.getEditContextModel()
            r0.getCreationId()
            java.lang.String r0 = X.C0S7X.LIZLLL()
            r1.coverImagePath = r0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r0.multiEditVideoRecordData
            java.lang.String r2 = r0.coverImagePath
            java.lang.String r0 = "coverImagePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            goto L33
        L60:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            boolean r0 = r0.isVideoImageMixFastImport()
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData r3 = r0.getVideoImageMixFastImportData()
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService r0 = r0.LJLJL()
            com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService$IMvThemeUtil r1 = r0.LIZJ()
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r0.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            java.lang.String r0 = r1.LIZJ(r0)
            r3.setCoverPath(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData r0 = r0.getVideoImageMixFastImportData()
            java.lang.String r0 = r0.getCoverPath()
            if (r0 != 0) goto Lb3
            goto L33
        L98:
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            r0.setVideoCoverPath(r2)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r4.model
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r1.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            r1.generateVideoCoverPath(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.model
            java.lang.String r0 = r0.getVideoCoverPath()
            if (r0 != 0) goto Lb3
            goto L33
        Lb3:
            r2 = r0
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.newcover.VideoPublishCoverEditData.buildFinishCoverPath():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setVideoCoverStartTimeInMilliseconds(float f) {
        this.videoCoverStartTimeInMilliseconds = f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setVideoCoverStartTimeInSeconds(float f) {
        this.videoCoverStartTimeInSeconds = f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setNleCoverEditDraftModel(NleCoverEditDraftModel nleCoverEditDraftModel) {
        this.model.setNleCoverEditDraftModel(nleCoverEditDraftModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public int videoHeight(int i) {
        return this.model.videoHeight();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public int videoWidth(int i) {
        return this.model.videoWidth();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setCoverImageEdited(boolean z) {
        this.model.getPublishModel().setCoverImageEdited(z);
    }

    public VideoPublishCoverEditData(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.videoCoverStartTimeInMilliseconds = model.getVideoCoverStartTimeInMilliseconds();
        this.videoCoverStartTimeInSeconds = model.getVideoCoverStartTimeInSeconds();
    }
}
