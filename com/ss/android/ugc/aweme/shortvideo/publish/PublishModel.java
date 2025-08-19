package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C1BSO;
import X.C749700TMf;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishModel {
    public static final C749700TMf Companion = new Object() { // from class: X.0TMf
    };
    public String creationId;
    public volatile AwemeDraft draft;
    public long duration;
    public final Serializable editAwemeModel;
    public BaseShortVideoContext editModel;
    public boolean isCompileProbe;
    public boolean isCompileResultReuse;
    public boolean isEditPrePublish;
    public volatile boolean isPreTask;
    public final boolean isRetry;
    public boolean isSingleVideoPublish;
    public boolean isSkipEnc;
    public C1BSO landingInfo;
    public List<Pair<String, String>> localImages;
    public BaseShortVideoContext preEditModel;
    public final int prePublishType;
    public String publishPreviewAid;
    public final int publishType;
    public final String shootWay;
    public final int uploadType;
    public final String videoCoverPath;
    public volatile IWaterMarkService.IWatermarkParam watermarkParam;

    public final String getCreationId() {
        return this.creationId;
    }

    public final AwemeDraft getDraft() {
        return this.draft;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Serializable getEditAwemeModel() {
        return this.editAwemeModel;
    }

    public final BaseShortVideoContext getEditModel() {
        return this.editModel;
    }

    public final C1BSO getLandingInfo() {
        return this.landingInfo;
    }

    public final List<Pair<String, String>> getLocalImages() {
        return this.localImages;
    }

    public final BaseShortVideoContext getPreEditModel() {
        return this.preEditModel;
    }

    public final int getPrePublishType() {
        return this.prePublishType;
    }

    public final String getPublishPreviewAid() {
        return this.publishPreviewAid;
    }

    public final int getPublishType() {
        return this.publishType;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final int getUploadType() {
        return this.uploadType;
    }

    public final String getVideoCoverPath() {
        return this.videoCoverPath;
    }

    public final IWaterMarkService.IWatermarkParam getWatermarkParam() {
        return this.watermarkParam;
    }

    public final boolean isCompileProbe() {
        return this.isCompileProbe;
    }

    public final boolean isCompileResultReuse() {
        return this.isCompileResultReuse;
    }

    public final boolean isEditPrePublish() {
        return this.isEditPrePublish;
    }

    public final boolean isPreTask() {
        return this.isPreTask;
    }

    public final boolean isRetry() {
        return this.isRetry;
    }

    public final boolean isSingleVideoPublish() {
        return this.isSingleVideoPublish;
    }

    public final boolean isSkipEnc() {
        return this.isSkipEnc;
    }

    public final void setCompileProbe(boolean z) {
        this.isCompileProbe = z;
    }

    public final void setCompileResultReuse(boolean z) {
        this.isCompileResultReuse = z;
    }

    public final void setDraft(AwemeDraft awemeDraft) {
        this.draft = awemeDraft;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEditPrePublish(boolean z) {
        this.isEditPrePublish = z;
    }

    public final void setLocalImages(List<Pair<String, String>> list) {
        this.localImages = list;
    }

    public final void setPreEditModel(BaseShortVideoContext baseShortVideoContext) {
        this.preEditModel = baseShortVideoContext;
    }

    public final void setPreTask(boolean z) {
        this.isPreTask = z;
    }

    public final void setPublishPreviewAid(String str) {
        this.publishPreviewAid = str;
    }

    public final void setSingleVideoPublish(boolean z) {
        this.isSingleVideoPublish = z;
    }

    public final void setSkipEnc(boolean z) {
        this.isSkipEnc = z;
    }

    public final void setWatermarkParam(IWaterMarkService.IWatermarkParam iWatermarkParam) {
        this.watermarkParam = iWatermarkParam;
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationId = str;
    }

    public final void setEditModel(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<set-?>");
        this.editModel = baseShortVideoContext;
    }

    public final void setLandingInfo(C1BSO c1bso) {
        Intrinsics.checkNotNullParameter(c1bso, "<set-?>");
        this.landingInfo = c1bso;
    }

    public PublishModel(String shootWay, String creationId, int i, boolean z, int i2, int i3, String videoCoverPath, boolean z2, BaseShortVideoContext editModel, BaseShortVideoContext baseShortVideoContext, AwemeDraft awemeDraft, long j, IWaterMarkService.IWatermarkParam iWatermarkParam, Serializable serializable, boolean z3, boolean z4, List<Pair<String, String>> list, String str, boolean z5, C1BSO landingInfo, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(videoCoverPath, "videoCoverPath");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(landingInfo, "landingInfo");
        this.shootWay = shootWay;
        this.creationId = creationId;
        this.prePublishType = i;
        this.isRetry = z;
        this.uploadType = i2;
        this.publishType = i3;
        this.videoCoverPath = videoCoverPath;
        this.isPreTask = z2;
        this.editModel = editModel;
        this.preEditModel = baseShortVideoContext;
        this.draft = awemeDraft;
        this.duration = j;
        this.watermarkParam = iWatermarkParam;
        this.editAwemeModel = serializable;
        this.isEditPrePublish = z3;
        this.isCompileProbe = z4;
        this.localImages = list;
        this.publishPreviewAid = str;
        this.isSingleVideoPublish = z5;
        this.landingInfo = landingInfo;
        this.isSkipEnc = z6;
        this.isCompileResultReuse = z7;
    }
}
