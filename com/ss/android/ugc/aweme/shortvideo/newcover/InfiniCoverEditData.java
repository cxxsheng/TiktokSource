package com.ss.android.ugc.aweme.shortvideo.newcover;

import X.C2268221DjV;
import X.C542850LAq;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniCoverEditData implements Parcelable, ICoverEditData, Serializable {
    public static final Parcelable.Creator<InfiniCoverEditData> CREATOR = new Parcelable.Creator<InfiniCoverEditData>() { // from class: X.0Rt5
        @Override // android.os.Parcelable.Creator
        public final InfiniCoverEditData[] newArray(int i) {
            return new InfiniCoverEditData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniCoverEditData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfiniCoverEditData((CreationData) parcel.readParcelable(InfiniCoverEditData.class.getClassLoader()), parcel.readInt());
        }
    };
    public final CreationData creationData;
    public final int packIndex;
    public float videoCoverStartTimeInSeconds;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean getHasUserSelectCover() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isMvThemeVideoType() {
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
        dest.writeInt(this.packIndex);
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    public final int getPackIndex() {
        return this.packIndex;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public float getVideoCoverStartTimeInSeconds() {
        return this.videoCoverStartTimeInSeconds;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public CoverPublishModel getCoverPublishModel() {
        return this.creationData.getCoverPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public int getInMultiContent() {
        return MobUtilsKt.LJJJJZ(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isImageEditMode() {
        return CreationReviewerExtKt.LLLLLLZ(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isSlidesBigCover() {
        return CreationReviewerExtKt.H0(this.creationData);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void clearNleCoverDraftModel() {
        this.creationData.getPublishModel().setNleCoverEditDraftModel(null);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String getAwemeId() {
        String awemeId = this.creationData.getPublishMobData().getAwemeId();
        if (awemeId == null) {
            return "";
        }
        return awemeId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public EditContextModel getEditContextModel() {
        EditContextModel editContextModel = this.creationData.getEditContextModel();
        Intrinsics.checkNotNullExpressionValue(editContextModel, "getEditContextModel(...)");
        return editContextModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.creationData.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public NleCoverEditDraftModel getNleCoverEditDraftModel() {
        return this.creationData.getPublishModel().getNleCoverEditDraftModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public PublishModel getPublishModel() {
        PublishModel publishModel = this.creationData.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String getRecommendCoverTaskId() {
        String recommendCoverTaskId = this.creationData.getEditorData().getRecommendCoverTaskId();
        if (recommendCoverTaskId == null) {
            return "";
        }
        return recommendCoverTaskId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public float getVideoCoverStartTimeInMilliseconds() {
        return getVideoCoverStartTimeInSeconds() * 1000;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isCoverImageEdited() {
        return this.creationData.getPublishModel().isCoverImageEdited();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isFromEditAwemePage() {
        return Intrinsics.areEqual(getEditReportModel().getShootWay(), "reedit");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean isReeditAfterPublish() {
        return this.creationData.getPublishMobData().isEditAwemeAfterPublish();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public boolean getShowRecommendCover() {
        if (!this.creationData.getPublishMobData().isEditAwemeAfterPublish() && !CreationReviewerExtKt.H0(this.creationData)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String getUploadPath() {
        return this.creationData.getEditorData().getAudioData().getMusicModel().getUploadPath();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public String buildFinishCoverPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZ(getEditContextModel().getCreationId(), null).getAbsolutePath());
        sb.append(File.separator);
        sb.append(C542850LAq.LJII("_cover.png"));
        String strRelease = StringBuilderCache.release(sb);
        this.creationData.getPublishModel().setCoverImagePath(strRelease);
        return strRelease;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setVideoCoverStartTimeInSeconds(float f) {
        this.videoCoverStartTimeInSeconds = f;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setVideoCoverStartTimeInMilliseconds(float f) {
        setVideoCoverStartTimeInSeconds(f / 1000);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setCoverImageEdited(boolean z) {
        this.creationData.getPublishModel().setCoverImageEdited(z);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public void setNleCoverEditDraftModel(NleCoverEditDraftModel nleCoverEditDraftModel) {
        this.creationData.getPublishModel().setNleCoverEditDraftModel(nleCoverEditDraftModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public int videoHeight(int i) {
        InfiniPackSyntheticData syntheticData;
        if (i > 0) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(this.creationData.getEditorData().getPackData(), i);
            if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
                return syntheticData.getPreviewDrawHeight();
            }
            return 1920;
        }
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.creationData.getEditorData().getPackData())).getSyntheticData().getPreviewDrawHeight();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData
    public int videoWidth(int i) {
        InfiniPackSyntheticData syntheticData;
        if (i > 0) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(this.creationData.getEditorData().getPackData(), i);
            if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
                return syntheticData.getPreviewDrawWidth();
            }
            return 1440;
        }
        return ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.creationData.getEditorData().getPackData())).getSyntheticData().getPreviewDrawWidth();
    }

    public InfiniCoverEditData(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
        this.packIndex = i;
        this.videoCoverStartTimeInSeconds = creationData.getPublishModel().getCoverTsp();
    }
}
