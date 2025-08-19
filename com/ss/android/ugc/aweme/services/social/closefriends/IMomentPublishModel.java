package com.ss.android.ugc.aweme.services.social.closefriends;

import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.ExchangeLocationModel;
import java.util.List;

/* loaded from: classes30.dex */
public interface IMomentPublishModel {

    public static final class DefaultImpls {
        public static /* synthetic */ void getSourceType$annotations() {
        }
    }

    String getActivityExtraJson();

    String getActivityVideoType();

    String getBeautifyId();

    NowCameraFacing getCameraFacing();

    Integer getCanvasHeight();

    Integer getCanvasWidth();

    String getContentSource();

    String getContentType();

    String getCoverFilePath();

    String getCoverFilePathSecondary();

    long getCreateTime();

    boolean getEnableFlash();

    ExchangeLocationModel getExchangeLocationModel();

    List<String> getExtraUploadFrames();

    List<String> getExtraUploadText();

    String getFilePath();

    String getFilePathSecondary();

    FilterBean getFilterBean();

    String getFilterList();

    String getMomentType();

    String getNotesMomentAudioWave();

    String getNotesMomentText();

    int getNotesTimeliness();

    List<IMomentUser> getPartSeeUserList();

    int getPermissionType();

    long getPublishCalendarTime();

    MomentPublishExtra getPublishExtra();

    String getPublishId();

    NowCameraRatio getRatio();

    int getRetakeCount();

    String getSourceType();

    MomentPublishState getState();

    long getTaskCommitTime();

    int getType();

    long getUpdateTime();

    int getVideoDuration();

    int getVideoType();

    int getVideoTypeSecondary();

    float getZoom();

    Boolean isCalendarRecheck();

    boolean isDraft();

    boolean isIdleOrFailed();

    boolean isMainMode();

    int isPainted();

    boolean isPublishRunning();

    int isTextAdded();

    boolean isValid();

    void moveToState(MomentPublishState momentPublishState);

    void setBeautifyId(String str);

    void setEnableFlash(boolean z);

    void setExchangeLocationModel(ExchangeLocationModel exchangeLocationModel);

    void setIsDraft(boolean z);

    void setNotesMomentAudioWave(String str);

    void setPermission(int i);

    void setTaskCommitTime(long j);

    void setUpdateTime(long j);

    void setVideoDuration(int i);

    void setZoom(float f);

    void updateRetakeCount(int i);
}
