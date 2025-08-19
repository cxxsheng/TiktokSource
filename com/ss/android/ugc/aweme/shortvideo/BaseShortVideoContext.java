package com.ss.android.ugc.aweme.shortvideo;

import X.C0RJO;
import X.C1FTD;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.model.DraftEditTransferModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes11.dex */
public abstract class BaseShortVideoContext implements Parcelable {
    public static boolean isFromStrongGuideBubble;
    public AIGCStickerModel aigcStickerModel;
    public ArrayList<String> arTextList;
    public CaptionModel captionModel;
    public String city;
    public CommerceModel commerceModel;
    public CutSameEditData cutSameEditData;
    public int cutSameResolutionFlag;
    public DraftEditTransferModel draftEditTransferModel;
    public String dynamicRecorderLastItemId;
    public String dynamicRecorderPoiId;
    public EditContextModel editContextModel;
    public EditImportModel editImportModel;
    public EditPermissionModel editPermissionModel;
    public EditReportModel editReportModel;
    public EditShareModel editShareModel;
    public String globalData;
    public boolean isDynamicRecorder;
    public boolean isDynamicRecorderNeedUploadAudio;
    public boolean isDynamicRecorderNeedUploadVideo;
    public String latitude;
    public String longitude;
    public boolean mIsFromDraft;
    public boolean mIsFromImageEditingActivity;
    public POIModel mPOIModel;
    public int mVideoLength;
    public String mainBusinessData;
    public ArrayList<String> messageBubbleTexts;
    public MusicModel momentMusic;
    public String nationalTaskId;
    public NearbyModel nearbyModel;
    public String poiData;
    public HashMap<String, String> poiServerMobParam;
    public PublishExternalModel publishExternalModel;
    public PublishModel publishModel;
    public int publishType = -1;
    public QuestionInfoModel questionInfoModel;
    public int reactDuetSetting;
    public RecordModel recordModel;
    public SocialData socialData;
    public StickerInfo stickerInfo;
    public String tagId;
    public String techData;
    public int type;
    public String ugData;
    public long userClickPublishTime;

    public abstract int commentSettings();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract int getPrivateType();

    public abstract QuickStoryModel getQuickStoryModel();

    public abstract boolean getRestoreThroughDraft();

    public boolean isPublishDyStar() {
        return false;
    }

    public boolean isXGUpdatedUserPublishVideo() {
        return false;
    }

    public abstract void setPrivateType(int i, C1FTD c1ftd);

    public abstract void setQuickStoryModel(QuickStoryModel quickStoryModel, AwemePermissionModifierTag awemePermissionModifierTag);

    public static boolean isIsFromStrongGuideBubble() {
        return isFromStrongGuideBubble;
    }

    public boolean fromDraft() {
        return this.mIsFromDraft;
    }

    public boolean fromImageEditingActivity() {
        return this.mIsFromImageEditingActivity;
    }

    public AIGCStickerModel getAigcStickerModel() {
        return this.aigcStickerModel;
    }

    public CutSameEditData getCutSameEditData() {
        return this.cutSameEditData;
    }

    public int getCutSameResolutionFlag() {
        return this.cutSameResolutionFlag;
    }

    public DraftEditTransferModel getDraftEditTransferModel() {
        return this.draftEditTransferModel;
    }

    public String getDynamicRecorderLastItemId() {
        return this.dynamicRecorderLastItemId;
    }

    public String getDynamicRecorderPoiId() {
        return this.dynamicRecorderPoiId;
    }

    public String getMainBusinessData() {
        return this.mainBusinessData;
    }

    public MusicModel getMomentMusic() {
        return this.momentMusic;
    }

    public POIModel getPOIModel() {
        return this.mPOIModel;
    }

    public int getType() {
        return this.type;
    }

    public int getVideoLength() {
        return this.mVideoLength;
    }

    public boolean isDynamicRecorder() {
        return this.isDynamicRecorder;
    }

    public boolean isDynamicRecorderNeedUploadAudio() {
        return this.isDynamicRecorderNeedUploadAudio;
    }

    public boolean isDynamicRecorderNeedUploadVideo() {
        return this.isDynamicRecorderNeedUploadVideo;
    }

    public BaseShortVideoContext() {
    }

    public CaptionModel getCaptionModel() {
        if (this.captionModel == null) {
            this.captionModel = new CaptionModel();
        }
        return this.captionModel;
    }

    public CommerceModel getCommerceModel() {
        if (this.commerceModel == null) {
            this.commerceModel = new CommerceModel();
        }
        return this.commerceModel;
    }

    public EditContextModel getEditContextModel() {
        if (this.editContextModel == null) {
            this.editContextModel = new EditContextModel();
        }
        return this.editContextModel;
    }

    public EditImportModel getEditImportModel() {
        if (this.editImportModel == null) {
            this.editImportModel = new EditImportModel();
        }
        return this.editImportModel;
    }

    public PublishModel getPublishModel() {
        if (this.publishModel == null) {
            this.publishModel = new PublishModel();
        }
        return this.publishModel;
    }

    public RecordModel getRecordModel() {
        if (this.recordModel == null) {
            this.recordModel = new RecordModel();
        }
        return this.recordModel;
    }

    public EditShareModel getShareModel() {
        if (this.editShareModel == null) {
            this.editShareModel = new EditShareModel();
        }
        return this.editShareModel;
    }

    public SocialData getSocialData() {
        if (this.socialData == null) {
            this.socialData = new SocialData();
        }
        return this.socialData;
    }

    public StickerInfo getStickerInfo() {
        if (this.stickerInfo == null) {
            this.stickerInfo = new StickerInfo();
        }
        return this.stickerInfo;
    }

    public boolean isMomentVideo() {
        return "close_friends_moment".equals(getEditReportModel().getShootWay());
    }

    public boolean realFromDraft() {
        return getEditReportModel().getRealFromDraft();
    }

    public int getCoordinateCount() {
        if (TextUtils.isEmpty(this.poiData)) {
            return 0;
        }
        return this.poiData.split(";").length;
    }

    public String getDraftPrimaryKey() {
        if (getDraftEditTransferModel() != null) {
            return getDraftEditTransferModel().getPrimaryKey();
        }
        return null;
    }

    public EditReportModel getEditReportModel() {
        if (this.editReportModel == null) {
            EditReportModel editReportModel = new EditReportModel();
            this.editReportModel = editReportModel;
            editReportModel.setContentType(UGCMonitor.TYPE_VIDEO);
            this.editReportModel.setContentSource("shoot");
        }
        return this.editReportModel;
    }

    public String getPropGradeKey() {
        if (getStickerInfo() == null) {
            return "";
        }
        return getStickerInfo().getGradeKey();
    }

    public String getPropSelectFrom() {
        if (getStickerInfo() == null) {
            return "";
        }
        return C0RJO.LIZ(getStickerInfo());
    }

    public PublishSafeModel getPublishSafeModel() {
        PublishModel publishModel = getPublishModel();
        PublishSafeModel publishSafeModel = publishModel.getPublishSafeModel();
        if (publishSafeModel == null) {
            PublishSafeModel publishSafeModel2 = new PublishSafeModel();
            publishModel.setPublishSafeModel(publishSafeModel2);
            return publishSafeModel2;
        }
        return publishSafeModel;
    }

    public boolean isPoiOrderRate() {
        if (this.mPOIModel == null) {
            return false;
        }
        return !TextUtils.isEmpty(r0.getPoiRatingId());
    }

    public boolean useMusicBeatSticker() {
        if (getStickerInfo() != null && getStickerInfo().isMusicBeatSticker()) {
            return true;
        }
        return false;
    }

    public EditPermissionModel getEditPermissionModel() {
        if (this.editPermissionModel == null) {
            this.editPermissionModel = new EditPermissionModel();
            CrashlyticsWrapper.log(4, "creative-tools", "editPermissionModel create");
        }
        if (UploadPermissionChangeFallback.isEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("editPermissionModel");
            sb.append(this.editPermissionModel);
            sb.append("stack");
            sb.append(Log.getStackTraceString(new Exception()));
            CrashlyticsWrapper.log(4, "creative-tools", StringBuilderCache.release(sb));
        }
        return this.editPermissionModel;
    }

    public static void setIsFromStrongGuideBubble(boolean z) {
        isFromStrongGuideBubble = z;
    }

    public void setAigcStickerModel(AIGCStickerModel aIGCStickerModel) {
        this.aigcStickerModel = aIGCStickerModel;
    }

    public void setCaptionModel(CaptionModel captionModel) {
        this.captionModel = captionModel;
    }

    public void setCommerceModel(CommerceModel commerceModel) {
        this.commerceModel = commerceModel;
    }

    public void setCutSameEditData(CutSameEditData cutSameEditData) {
        this.cutSameEditData = cutSameEditData;
    }

    public void setCutSameResolutionFlag(int i) {
        this.cutSameResolutionFlag = i;
    }

    public void setDraftEditTransferModel(DraftEditTransferModel draftEditTransferModel) {
        this.draftEditTransferModel = draftEditTransferModel;
    }

    public void setDynamicRecorder(boolean z) {
        this.isDynamicRecorder = z;
    }

    public void setDynamicRecorderLastItemId(String str) {
        this.dynamicRecorderLastItemId = str;
    }

    public void setDynamicRecorderNeedUploadAudio(boolean z) {
        this.isDynamicRecorderNeedUploadAudio = z;
    }

    public void setDynamicRecorderNeedUploadVideo(boolean z) {
        this.isDynamicRecorderNeedUploadVideo = z;
    }

    public void setDynamicRecorderPoiId(String str) {
        this.dynamicRecorderPoiId = str;
    }

    public void setEditContextModel(EditContextModel editContextModel) {
        this.editContextModel = editContextModel;
    }

    public void setEditImportModel(EditImportModel editImportModel) {
        this.editImportModel = editImportModel;
    }

    public void setEditReportModel(EditReportModel editReportModel) {
        this.editReportModel = editReportModel;
    }

    public void setFromDraft(boolean z) {
        this.mIsFromDraft = z;
    }

    public void setFromImageEditingActivity(boolean z) {
        this.mIsFromImageEditingActivity = z;
    }

    public void setMainBusinessData(String str) {
        this.mainBusinessData = str;
    }

    public void setMomentMusic(MusicModel musicModel) {
        this.momentMusic = musicModel;
    }

    public void setPOIModel(POIModel pOIModel) {
        this.mPOIModel = pOIModel;
    }

    public void setRecordModel(RecordModel recordModel) {
        this.recordModel = recordModel;
    }

    public void setShareModel(EditShareModel editShareModel) {
        this.editShareModel = editShareModel;
    }

    public void setSocialData(SocialData socialData) {
        this.socialData = socialData;
    }

    public void setStickerInfo(StickerInfo stickerInfo) {
        this.stickerInfo = stickerInfo;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setVideoLength(int i) {
        this.mVideoLength = i;
    }

    public void setPublishModel(PublishModel publishModel) {
        boolean zIsFromShortCutPublish;
        if (FriendsReportModifyStack.INSTANCE.isOpen()) {
            PublishModel publishModel2 = this.publishModel;
            if (publishModel2 != null) {
                zIsFromShortCutPublish = publishModel2.isFromShortCutPublish();
            } else {
                zIsFromShortCutPublish = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPublishModel, isStory");
            sb.append(zIsFromShortCutPublish);
            sb.append("stack");
            sb.append(Log.getStackTraceString(new Exception()));
            CrashlyticsWrapper.log(4, "creative-tools", StringBuilderCache.release(sb));
        }
        this.publishModel = publishModel;
    }

    public BaseShortVideoContext(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        this.nationalTaskId = parcel.readString();
        this.tagId = parcel.readString();
        this.city = parcel.readString();
        this.longitude = parcel.readString();
        this.latitude = parcel.readString();
        setPOIModel((POIModel) parcel.readSerializable());
        this.mVideoLength = parcel.readInt();
        setStickerInfo((StickerInfo) parcel.readSerializable());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        setFromDraft(z);
        this.reactDuetSetting = parcel.readInt();
        setMainBusinessData(parcel.readString());
        this.poiData = parcel.readString();
        this.commerceModel = (CommerceModel) parcel.readSerializable();
        this.editReportModel = (EditReportModel) parcel.readSerializable();
        this.aigcStickerModel = (AIGCStickerModel) parcel.readSerializable();
        this.captionModel = (CaptionModel) parcel.readSerializable();
        this.editContextModel = (EditContextModel) parcel.readSerializable();
        setType(parcel.readInt());
        this.ugData = parcel.readString();
        this.techData = parcel.readString();
        this.globalData = parcel.readString();
        this.arTextList = parcel.createStringArrayList();
        this.messageBubbleTexts = parcel.createStringArrayList();
        setDraftEditTransferModel((DraftEditTransferModel) parcel.readParcelable(DraftEditTransferModel.class.getClassLoader()));
        this.userClickPublishTime = parcel.readLong();
        this.poiServerMobParam = (HashMap) parcel.readSerializable();
        this.publishModel = (PublishModel) parcel.readParcelable(PublishModel.class.getClassLoader());
        setCutSameEditData((CutSameEditData) parcel.readParcelable(CutSameEditData.class.getClassLoader()));
        setCutSameResolutionFlag(parcel.readInt());
        this.publishExternalModel = (PublishExternalModel) parcel.readParcelable(PublishExternalModel.class.getClassLoader());
        this.questionInfoModel = (QuestionInfoModel) parcel.readSerializable();
        this.nearbyModel = (NearbyModel) parcel.readParcelable(NearbyModel.class.getClassLoader());
        setSocialData((SocialData) parcel.readParcelable(SocialData.class.getClassLoader()));
        setMomentMusic((MusicModel) parcel.readSerializable());
        this.editPermissionModel = (EditPermissionModel) parcel.readSerializable();
        this.editShareModel = (EditShareModel) parcel.readSerializable();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setFromImageEditingActivity(z2);
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        setDynamicRecorder(z3);
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        setDynamicRecorderNeedUploadAudio(z4);
        setDynamicRecorderNeedUploadVideo(parcel.readByte() != 0);
        setDynamicRecorderLastItemId(parcel.readString());
        setDynamicRecorderPoiId(parcel.readString());
    }

    public void setEditPermissionModel(EditPermissionModel editPermissionModel, AwemePermissionModifierTag awemePermissionModifierTag) {
        this.editPermissionModel = editPermissionModel;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.nationalTaskId);
        parcel.writeString(this.tagId);
        parcel.writeString(this.city);
        parcel.writeString(this.longitude);
        parcel.writeString(this.latitude);
        parcel.writeSerializable(getPOIModel());
        parcel.writeInt(this.mVideoLength);
        parcel.writeSerializable(getStickerInfo());
        parcel.writeByte(fromDraft() ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.reactDuetSetting);
        parcel.writeString(getMainBusinessData());
        parcel.writeString(this.poiData);
        parcel.writeSerializable(this.commerceModel);
        parcel.writeSerializable(this.editReportModel);
        parcel.writeSerializable(this.aigcStickerModel);
        parcel.writeSerializable(this.captionModel);
        parcel.writeSerializable(this.editContextModel);
        parcel.writeInt(getType());
        parcel.writeString(this.ugData);
        parcel.writeString(this.techData);
        parcel.writeString(this.globalData);
        parcel.writeStringList(this.arTextList);
        parcel.writeStringList(this.messageBubbleTexts);
        parcel.writeParcelable(getDraftEditTransferModel(), i);
        parcel.writeLong(this.userClickPublishTime);
        parcel.writeSerializable(this.poiServerMobParam);
        parcel.writeParcelable(this.publishModel, i);
        parcel.writeParcelable(getCutSameEditData(), i);
        parcel.writeInt(getCutSameResolutionFlag());
        parcel.writeParcelable(this.publishExternalModel, i);
        parcel.writeSerializable(this.questionInfoModel);
        parcel.writeParcelable(this.nearbyModel, i);
        parcel.writeParcelable(getSocialData(), i);
        parcel.writeSerializable(getMomentMusic());
        parcel.writeSerializable(this.editPermissionModel);
        parcel.writeSerializable(this.editShareModel);
        parcel.writeByte(fromImageEditingActivity() ? (byte) 1 : (byte) 0);
        parcel.writeByte(isDynamicRecorder() ? (byte) 1 : (byte) 0);
        parcel.writeByte(isDynamicRecorderNeedUploadAudio() ? (byte) 1 : (byte) 0);
        parcel.writeByte(isDynamicRecorderNeedUploadVideo() ? (byte) 1 : (byte) 0);
        parcel.writeString(this.dynamicRecorderLastItemId);
        parcel.writeString(this.dynamicRecorderPoiId);
    }
}
