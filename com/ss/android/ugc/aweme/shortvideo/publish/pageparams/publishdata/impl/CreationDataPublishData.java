package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C0T4E;
import X.C702250RZs;
import X.C764120TrT;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.SingleCreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.MiddleVideoModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.FromData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.HotSpotData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PositionData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class CreationDataPublishData implements PublishData {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final Parcelable.Creator<CreationDataPublishData> CREATOR;
    public final AtUserData atUserData;
    public final C0T4E businessType;
    public final C764120TrT commerceModel$delegate;
    public final CreationData creationData;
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
    public final MiddleVideoModel videoSyncStruct$receiver;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
        ReeditData reeditData = this.reeditData;
        if (reeditData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            reeditData.writeToParcel(dest, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public AtUserData getAtUserData() {
        return this.atUserData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public C0T4E getBusinessType() {
        return this.businessType;
    }

    public final CreationData getCreationData() {
        return this.creationData;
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
        return this.creationData.getCommentVideoModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public Creation getComposerData() {
        return this.creationData.getCreation();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public EditChallengeModel getEditChallengeModel() {
        return this.creationData.getEditChallengeModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public LiveModel getLiveModel() {
        return this.creationData.getLiveModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public QuickStoryModel getQuickStoryModel() {
        return this.creationData.getQuickStoryModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public VideoSyncStruct getVideoSyncStruct() {
        return this.videoSyncStruct$receiver.getVideoSyncStruct();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public CommerceModel getCommerceModel() {
        return (CommerceModel) this.commerceModel$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public String getCreationId() {
        String creationId = this.creationData.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        return creationId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public EditPermissionModel getEditPermissionModel() {
        EditPermissionModel editPermissionModel = this.creationData.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return editPermissionModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public PublishModel getPublishModel() {
        return (PublishModel) this.publishModel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public EditShareModel getShareModel() {
        EditShareModel shareModel = this.creationData.getShareModel();
        Intrinsics.checkNotNullExpressionValue(shareModel, "getShareModel(...)");
        return shareModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public SocialData getSocialData() {
        return (SocialData) this.socialData$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public AigcInfoModel getAigcInfoModel() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getAigcInfoModel();
        }
        return null;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreationDataPublishData.class, "publishModel", "getPublishModel()Lcom/ss/ugc/aweme/creative/PublishModel;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(CreationDataPublishData.class, "commerceModel", "getCommerceModel()Lcom/ss/ugc/aweme/commerce/CommerceModel;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(CreationDataPublishData.class, "socialData", "getSocialData()Lcom/ss/ugc/aweme/social/SocialData;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        CREATOR = new Parcelable.Creator<CreationDataPublishData>() { // from class: X.0SEk
            @Override // android.os.Parcelable.Creator
            public final CreationDataPublishData[] newArray(int i) {
                return new CreationDataPublishData[i];
            }

            @Override // android.os.Parcelable.Creator
            public final CreationDataPublishData createFromParcel(Parcel parcel) {
                ReeditData reeditDataCreateFromParcel;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                CreationData creationData = (CreationData) parcel.readParcelable(CreationDataPublishData.class.getClassLoader());
                if (parcel.readInt() == 0) {
                    reeditDataCreateFromParcel = null;
                } else {
                    reeditDataCreateFromParcel = ReeditData.CREATOR.createFromParcel(parcel);
                }
                return new CreationDataPublishData(creationData, reeditDataCreateFromParcel);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData
    public boolean isSingleCreation() {
        String shootWay;
        SingleCreationModel singleCreationModel;
        EditReportModel editReportModel;
        CreationData creationData = this.creationData;
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZJ()) {
            return false;
        }
        if (creationData != null && (editReportModel = creationData.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (!C702250RZs.LIZIZ(shootWay) || creationData == null || (singleCreationModel = creationData.getSingleCreationModel()) == null || !singleCreationModel.getInSingleCreation()) {
            return false;
        }
        return true;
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CreationDataPublishData(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5, com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData r6) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData):void");
    }
}
