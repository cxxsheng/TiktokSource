package com.ss.android.ugc.aweme.services.external.ui;

import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoPublishConfig {
    public String appName;
    public Boolean autoSaveVideo;
    public List<? extends AVChallenge> challenges;
    public CommerceModel commerceModel;
    public String creationId;
    public String enterFrom;
    public String filePath;
    public List<String> imagePathList;
    public boolean isShortCutPublish;
    public Integer launchFlag;
    public String musicOrigin;
    public Function1<? super String, Unit> observePublishId;
    public Function1<? super Boolean, Unit> onFinish;
    public String publishTitle;
    public EditReportModel reportModel;
    public ShareContext shareContext;
    public String shootWay;
    public boolean showCancel;
    public boolean silentPublish;

    public static class Builder {
        public VideoPublishConfig config;
        public String filePath;

        public final String getFilePath() {
            return this.filePath;
        }

        public final VideoPublishConfig build() {
            if (this.config.getCreationId() == null) {
                this.config.setCreationId(UUID.randomUUID().toString());
            }
            return this.config;
        }

        public final Builder appName(String str) {
            this.config.setAppName(str);
            return this;
        }

        public final Builder commerceModel(CommerceModel commerceModel) {
            this.config.setCommerceModel(commerceModel);
            return this;
        }

        public final Builder creationId(String str) {
            this.config.setCreationId(str);
            return this;
        }

        public final Builder enterFrom(String str) {
            this.config.setEnterFrom(str);
            return this;
        }

        public final Builder imagePathList(List<String> list) {
            this.config.setImagePathList(list);
            return this;
        }

        public final Builder isShortCutPublish(boolean z) {
            this.config.setShortCutPublish(z);
            return this;
        }

        public final Builder musicOrigin(String str) {
            this.config.setMusicOrigin(str);
            return this;
        }

        public final Builder observePublishId(Function1<? super String, Unit> function1) {
            this.config.setObservePublishId(function1);
            return this;
        }

        public final Builder publishTitle(String str) {
            this.config.setPublishTitle(str);
            return this;
        }

        public final void setFilePath(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.filePath = str;
        }

        public final Builder setOnFinish(Function1<? super Boolean, Unit> function1) {
            this.config.setOnFinish(function1);
            return this;
        }

        public final Builder shootWay(String str) {
            this.config.setShootWay(str);
            return this;
        }

        public final Builder showCancel(boolean z) {
            this.config.setShowCancel(z);
            return this;
        }

        public final Builder silentPublish(boolean z) {
            this.config.setSilentPublish(z);
            return this;
        }

        public final Builder autoSaveVideo(boolean z) {
            this.config.setAutoSaveVideo(Boolean.valueOf(z));
            return this;
        }

        public final Builder challenges(List<? extends AVChallenge> challenges) {
            Intrinsics.checkNotNullParameter(challenges, "challenges");
            this.config.setChallenges(challenges);
            return this;
        }

        public final Builder launchFlag(int i) {
            this.config.setLaunchFlag(Integer.valueOf(i));
            return this;
        }

        public final Builder reportModel(EditReportModel reportModel) {
            Intrinsics.checkNotNullParameter(reportModel, "reportModel");
            this.config.setReportModel(reportModel);
            return this;
        }

        public final Builder shareContext(ShareContext shareContext) {
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            this.config.setShareContext(shareContext);
            return this;
        }

        public Builder(String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            this.filePath = filePath;
            this.config = new VideoPublishConfig(filePath);
        }

        public final Builder setActivityMobJson(String mobJson) {
            Intrinsics.checkNotNullParameter(mobJson, "mobJson");
            if (this.config.getReportModel() == null) {
                this.config.setReportModel(new EditReportModel());
            }
            EditReportModel reportModel = this.config.getReportModel();
            if (reportModel != null) {
                reportModel.setActivityMobJson(mobJson);
            }
            return this;
        }
    }

    public final String getAppName() {
        return this.appName;
    }

    public final Boolean getAutoSaveVideo() {
        return this.autoSaveVideo;
    }

    public final List<AVChallenge> getChallenges() {
        return this.challenges;
    }

    public final CommerceModel getCommerceModel() {
        return this.commerceModel;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final List<String> getImagePathList() {
        return this.imagePathList;
    }

    public final Integer getLaunchFlag() {
        return this.launchFlag;
    }

    public final String getMusicOrigin() {
        return this.musicOrigin;
    }

    public final Function1<String, Unit> getObservePublishId() {
        return this.observePublishId;
    }

    public final Function1<Boolean, Unit> getOnFinish() {
        return this.onFinish;
    }

    public final String getPublishTitle() {
        return this.publishTitle;
    }

    public final EditReportModel getReportModel() {
        return this.reportModel;
    }

    public final ShareContext getShareContext() {
        return this.shareContext;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean getShowCancel() {
        return this.showCancel;
    }

    public final boolean getSilentPublish() {
        return this.silentPublish;
    }

    public final boolean isShortCutPublish() {
        return this.isShortCutPublish;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setAutoSaveVideo(Boolean bool) {
        this.autoSaveVideo = bool;
    }

    public final void setChallenges(List<? extends AVChallenge> list) {
        this.challenges = list;
    }

    public final void setCommerceModel(CommerceModel commerceModel) {
        this.commerceModel = commerceModel;
    }

    public final void setCreationId(String str) {
        this.creationId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setImagePathList(List<String> list) {
        this.imagePathList = list;
    }

    public final void setLaunchFlag(Integer num) {
        this.launchFlag = num;
    }

    public final void setMusicOrigin(String str) {
        this.musicOrigin = str;
    }

    public final void setObservePublishId(Function1<? super String, Unit> function1) {
        this.observePublishId = function1;
    }

    public final void setOnFinish(Function1<? super Boolean, Unit> function1) {
        this.onFinish = function1;
    }

    public final void setPublishTitle(String str) {
        this.publishTitle = str;
    }

    public final void setReportModel(EditReportModel editReportModel) {
        this.reportModel = editReportModel;
    }

    public final void setShareContext(ShareContext shareContext) {
        this.shareContext = shareContext;
    }

    public final void setShootWay(String str) {
        this.shootWay = str;
    }

    public final void setShortCutPublish(boolean z) {
        this.isShortCutPublish = z;
    }

    public final void setShowCancel(boolean z) {
        this.showCancel = z;
    }

    public final void setSilentPublish(boolean z) {
        this.silentPublish = z;
    }

    public VideoPublishConfig(String str) {
        this.filePath = str;
    }

    public final void setFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filePath = str;
    }
}
