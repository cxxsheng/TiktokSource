package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import X.C0T4E;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.SocialData;
import java.io.Serializable;

/* loaded from: classes11.dex */
public interface PublishData extends Parcelable, Serializable {
    AigcInfoModel getAigcInfoModel();

    AtUserData getAtUserData();

    C0T4E getBusinessType();

    CommentVideoModel getCommentVideoModel();

    CommerceModel getCommerceModel();

    Creation getComposerData();

    String getCreationId();

    EditChallengeModel getEditChallengeModel();

    EditPermissionModel getEditPermissionModel();

    FeatureConfig getFeatureConfig();

    FlowConfig getFlowConfig();

    FromData getFromData();

    HotSpotData getHotSpotData();

    LiveModel getLiveModel();

    MicroAppData getMicroAppData();

    MobData getMobData();

    PositionData getPositionData();

    PublishModel getPublishModel();

    QuickStoryModel getQuickStoryModel();

    ReeditData getReeditData();

    EditShareModel getShareModel();

    String getShootInfiniPath();

    SocialData getSocialData();

    boolean getSupportSlideBigCover();

    boolean getUseNewSlidesCover();

    VideoSyncStruct getVideoSyncStruct();

    boolean isSingleCreation();

    void setCommerceModel(CommerceModel commerceModel);

    void setFeatureConfig(FeatureConfig featureConfig);

    void setFlowConfig(FlowConfig flowConfig);

    void setPublishModel(PublishModel publishModel);

    void setShootInfiniPath(String str);

    void setSupportSlideBigCover(boolean z);

    void setUseNewSlidesCover(boolean z);
}
