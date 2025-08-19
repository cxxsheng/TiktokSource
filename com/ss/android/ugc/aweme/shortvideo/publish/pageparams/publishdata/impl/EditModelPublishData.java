package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C0T4E;
import X.C0T4G;
import X.C0T52;
import X.C764120TrT;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@Deprecated(message = "不需要支持@daiyiming.unique")
/* loaded from: classes11.dex */
public final class EditModelPublishData implements PublishData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Parcelable.Creator<EditModelPublishData> CREATOR;
    public final AigcInfoModel aigcInfoModel;
    public final AtUserData atUserData;
    public final C0T4E businessType;
    public final C764120TrT commerceModel$delegate;
    public final VideoPublishEditModel editModel;
    public FeatureConfig featureConfig;
    public FlowConfig flowConfig;
    public final FromData fromData;
    public final HotSpotData hotSpotData;
    public final MicroAppData microAppData;
    public final MobData mobData;
    public final PositionData positionData;
    public final C764120TrT publishModel$delegate;
    public final ReeditData reeditData;
    public String shootInfiniPath;
    public final C764120TrT socialData$delegate;
    public boolean supportSlideBigCover;
    public boolean useNewSlidesCover;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public boolean isSingleCreation() {
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editModel, i);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public AigcInfoModel getAigcInfoModel() {
        return this.aigcInfoModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public AtUserData getAtUserData() {
        return this.atUserData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public C0T4E getBusinessType() {
        return this.businessType;
    }

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public FeatureConfig getFeatureConfig() {
        return this.featureConfig;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public FlowConfig getFlowConfig() {
        return this.flowConfig;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public FromData getFromData() {
        return this.fromData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public HotSpotData getHotSpotData() {
        return this.hotSpotData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public MicroAppData getMicroAppData() {
        return this.microAppData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public MobData getMobData() {
        return this.mobData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public PositionData getPositionData() {
        return this.positionData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public ReeditData getReeditData() {
        return this.reeditData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public String getShootInfiniPath() {
        return this.shootInfiniPath;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public boolean getSupportSlideBigCover() {
        return this.supportSlideBigCover;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public boolean getUseNewSlidesCover() {
        return this.useNewSlidesCover;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public CommentVideoModel getCommentVideoModel() {
        return this.editModel.commentVideoModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public Creation getComposerData() {
        return this.editModel.getCreation();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public LiveModel getLiveModel() {
        return this.editModel.livePublishModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public VideoSyncStruct getVideoSyncStruct() {
        return this.editModel.videoSyncStruct;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public CommerceModel getCommerceModel() {
        return (CommerceModel) this.commerceModel$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public String getCreationId() {
        String creationId = this.editModel.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        return creationId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public EditChallengeModel getEditChallengeModel() {
        EditChallengeModel editChallengeModel = this.editModel.getEditChallengeModel();
        Intrinsics.checkNotNullExpressionValue(editChallengeModel, "getEditChallengeModel(...)");
        return editChallengeModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public EditPermissionModel getEditPermissionModel() {
        EditPermissionModel editPermissionModel = this.editModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return editPermissionModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public PublishModel getPublishModel() {
        return (PublishModel) this.publishModel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public QuickStoryModel getQuickStoryModel() {
        QuickStoryModel quickStoryModel = this.editModel.getQuickStoryModel();
        Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
        return quickStoryModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public EditShareModel getShareModel() {
        EditShareModel shareModel = this.editModel.getShareModel();
        Intrinsics.checkNotNullExpressionValue(shareModel, "getShareModel(...)");
        return shareModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public SocialData getSocialData() {
        return (SocialData) this.socialData$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(EditModelPublishData.class, "publishModel", "getPublishModel()Lcom/ss/ugc/aweme/creative/PublishModel;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(EditModelPublishData.class, "commerceModel", "getCommerceModel()Lcom/ss/ugc/aweme/commerce/CommerceModel;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(EditModelPublishData.class, "socialData", "getSocialData()Lcom/ss/ugc/aweme/social/SocialData;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        CREATOR = new Parcelable.Creator<EditModelPublishData>() { // from class: X.0Gs9
            @Override // android.os.Parcelable.Creator
            public final EditModelPublishData[] newArray(int i) {
                return new EditModelPublishData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final EditModelPublishData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new EditModelPublishData((VideoPublishEditModel) parcel.readParcelable(EditModelPublishData.class.getClassLoader()));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setFeatureConfig(FeatureConfig featureConfig) {
        this.featureConfig = featureConfig;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setFlowConfig(FlowConfig flowConfig) {
        this.flowConfig = flowConfig;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setShootInfiniPath(String str) {
        this.shootInfiniPath = str;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setSupportSlideBigCover(boolean z) {
        this.supportSlideBigCover = z;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setUseNewSlidesCover(boolean z) {
        this.useNewSlidesCover = z;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setCommerceModel(CommerceModel commerceModel) {
        Intrinsics.checkNotNullParameter(commerceModel, "<set-?>");
        this.commerceModel$delegate.setValue(this, $$delegatedProperties[1], commerceModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public void setPublishModel(PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(publishModel, "<set-?>");
        this.publishModel$delegate.setValue(this, $$delegatedProperties[0], publishModel);
    }

    public void setSocialData(SocialData socialData) {
        Intrinsics.checkNotNullParameter(socialData, "<set-?>");
        this.socialData$delegate.setValue(this, $$delegatedProperties[2], socialData);
    }

    public EditModelPublishData(VideoPublishEditModel editModel) {
        C0T4E c0t4g;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
        if (editModel.isImageEditMode()) {
            c0t4g = new C0T52(false);
        } else {
            c0t4g = new C0T4G(false);
        }
        this.businessType = c0t4g;
        this.fromData = new EditModelFromData(editModel);
        this.publishModel$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 185), new ALambdaS849S0100000_18(this, 137));
        this.commerceModel$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 184), new ALambdaS849S0100000_18(this, 136));
        this.atUserData = new EditModelAtUserData(editModel);
        this.positionData = new EditModelPositionData(editModel);
        this.microAppData = new EditModelMicroAppData(editModel);
        this.hotSpotData = new EditModelHotSpotData(editModel);
        this.mobData = new EditModelMobData(editModel);
        this.socialData$delegate = new C764120TrT(new ALambdaS902S0100000_18(this, 186), new ALambdaS849S0100000_18(this, 138));
    }
}
