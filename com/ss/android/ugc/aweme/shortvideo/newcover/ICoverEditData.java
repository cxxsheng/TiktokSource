package com.ss.android.ugc.aweme.shortvideo.newcover;

import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;

/* loaded from: classes11.dex */
public interface ICoverEditData extends Serializable {
    String buildFinishCoverPath();

    void clearNleCoverDraftModel();

    String getAwemeId();

    CoverPublishModel getCoverPublishModel();

    EditContextModel getEditContextModel();

    EditReportModel getEditReportModel();

    boolean getHasUserSelectCover();

    int getInMultiContent();

    NleCoverEditDraftModel getNleCoverEditDraftModel();

    PublishModel getPublishModel();

    String getRecommendCoverTaskId();

    boolean getShowRecommendCover();

    String getUploadPath();

    float getVideoCoverStartTimeInMilliseconds();

    float getVideoCoverStartTimeInSeconds();

    boolean isCoverImageEdited();

    boolean isFromEditAwemePage();

    boolean isImageEditMode();

    boolean isMvThemeVideoType();

    boolean isReeditAfterPublish();

    boolean isSlidesBigCover();

    void setCoverImageEdited(boolean z);

    void setNleCoverEditDraftModel(NleCoverEditDraftModel nleCoverEditDraftModel);

    void setVideoCoverStartTimeInMilliseconds(float f);

    void setVideoCoverStartTimeInSeconds(float f);

    int videoHeight(int i);

    int videoWidth(int i);
}
