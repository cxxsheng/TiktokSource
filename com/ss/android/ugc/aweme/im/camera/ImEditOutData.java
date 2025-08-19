package com.ss.android.ugc.aweme.im.camera;

import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class ImEditOutData extends ImShootBaseData {
    public long compileCost;
    public String contentSource;
    public String contentType;
    public String coverPath;
    public Serializable creationData;
    public int duration;
    public List<String> editTextList;
    public String effectExtraInfo;
    public EffectInfo effectInfo;
    public String effectUGCId;
    public boolean imExChangeSupportVideo;
    public boolean isAigc;
    public boolean isCompileOnBackGround;
    public boolean isEdit;
    public boolean isExchange;
    public boolean isLivePhotoOpen;
    public boolean isOnlySeeOne;
    public Integer livePhotoImageHeight;
    public String livePhotoImagePath;
    public Integer livePhotoImageWidth;
    public String localPath;
    public int mediaHeight;
    public String mediaType;
    public int mediaWidth;
    public boolean needSaveToAlbum;
    public boolean saveDraftPreCheckFail;
    public long sendStartTime;
    public ShootTogetherEntryData shootTogetherEntryData;
    public boolean shouldSendShareComplete;
    public String srcFramePath;
    public String srcVideoMd5;
    public String stickerId;
    public int isMediaFromGallery = -1;
    public String aiType = "";

    public final String getAiType() {
        return this.aiType;
    }

    public final long getCompileCost() {
        return this.compileCost;
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final Serializable getCreationData() {
        return this.creationData;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final List<String> getEditTextList() {
        return this.editTextList;
    }

    public final String getEffectExtraInfo() {
        return this.effectExtraInfo;
    }

    public final EffectInfo getEffectInfo() {
        return this.effectInfo;
    }

    public final String getEffectUGCId() {
        return this.effectUGCId;
    }

    public final boolean getImExChangeSupportVideo() {
        return this.imExChangeSupportVideo;
    }

    public final Integer getLivePhotoImageHeight() {
        return this.livePhotoImageHeight;
    }

    public final String getLivePhotoImagePath() {
        return this.livePhotoImagePath;
    }

    public final Integer getLivePhotoImageWidth() {
        return this.livePhotoImageWidth;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final int getMediaHeight() {
        return this.mediaHeight;
    }

    public final String getMediaType() {
        return this.mediaType;
    }

    public final int getMediaWidth() {
        return this.mediaWidth;
    }

    public final boolean getNeedSaveToAlbum() {
        return this.needSaveToAlbum;
    }

    public final boolean getSaveDraftPreCheckFail() {
        return this.saveDraftPreCheckFail;
    }

    public final long getSendStartTime() {
        return this.sendStartTime;
    }

    public final ShootTogetherEntryData getShootTogetherEntryData() {
        return this.shootTogetherEntryData;
    }

    public final boolean getShouldSendShareComplete() {
        return this.shouldSendShareComplete;
    }

    public final String getSrcFramePath() {
        return this.srcFramePath;
    }

    public final String getSrcVideoMd5() {
        return this.srcVideoMd5;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final boolean isAigc() {
        return this.isAigc;
    }

    public final boolean isCompileOnBackGround() {
        return this.isCompileOnBackGround;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }

    public final boolean isExchange() {
        return this.isExchange;
    }

    public final boolean isLivePhotoOpen() {
        return this.isLivePhotoOpen;
    }

    public final int isMediaFromGallery() {
        return this.isMediaFromGallery;
    }

    public final boolean isOnlySeeOne() {
        return this.isOnlySeeOne;
    }

    @Override // com.ss.android.ugc.aweme.im.camera.ImShootBaseData
    public String toString() {
        return "ImShareOutData(editTextList=" + this.editTextList + ", isMediaFromGallery=" + this.isMediaFromGallery + ", conversationId=" + getConversationId() + ", imStoryToUserId=" + getImStoryToUserId() + ", localPath=" + this.localPath + ", srcFramePath=" + this.srcFramePath + ", srcVideoMd5=" + this.srcVideoMd5 + ", coverPath=" + this.coverPath + ", mediaWidth=" + this.mediaWidth + ", mediaHeight=" + this.mediaHeight + ", duration=" + this.duration + ", isOnlySeeOne=" + this.isOnlySeeOne + ", imFinishActivity=" + getImFinishActivity() + ", shouldSendShareComplete=" + this.shouldSendShareComplete + ", mediaType=" + this.mediaType + ", isExchange=" + this.isExchange + ", imEntrance=" + getImEntrance() + ", imExChangeSupportVideo=" + this.imExChangeSupportVideo + ", isLivePhotoOpen=" + this.isLivePhotoOpen + ", contentSource=" + this.contentSource + ", contentType=" + this.contentType + ", shootWay=" + getShootWay() + ", stickerId=" + this.stickerId + ", ugTaskId=" + getUgTaskId() + ", ugTaskToken=" + getUgTaskToken() + ", ugTaskGroup=" + getUgTaskGroup() + " enterFrom=" + getEnterFrom() + ",  enterMethod=" + getEnterMethod();
    }

    public final void setAiType(String str) {
        this.aiType = str;
    }

    public final void setAigc(boolean z) {
        this.isAigc = z;
    }

    public final void setCompileCost(long j) {
        this.compileCost = j;
    }

    public final void setCompileOnBackGround(boolean z) {
        this.isCompileOnBackGround = z;
    }

    public final void setContentSource(String str) {
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        this.contentType = str;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setCreationData(Serializable serializable) {
        this.creationData = serializable;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setEdit(boolean z) {
        this.isEdit = z;
    }

    public final void setEditTextList(List<String> list) {
        this.editTextList = list;
    }

    public final void setEffectExtraInfo(String str) {
        this.effectExtraInfo = str;
    }

    public final void setEffectInfo(EffectInfo effectInfo) {
        this.effectInfo = effectInfo;
    }

    public final void setEffectUGCId(String str) {
        this.effectUGCId = str;
    }

    public final void setExchange(boolean z) {
        this.isExchange = z;
    }

    public final void setImExChangeSupportVideo(boolean z) {
        this.imExChangeSupportVideo = z;
    }

    public final void setLivePhotoImageHeight(Integer num) {
        this.livePhotoImageHeight = num;
    }

    public final void setLivePhotoImagePath(String str) {
        this.livePhotoImagePath = str;
    }

    public final void setLivePhotoImageWidth(Integer num) {
        this.livePhotoImageWidth = num;
    }

    public final void setLivePhotoOpen(boolean z) {
        this.isLivePhotoOpen = z;
    }

    public final void setLocalPath(String str) {
        this.localPath = str;
    }

    public final void setMediaFromGallery(int i) {
        this.isMediaFromGallery = i;
    }

    public final void setMediaHeight(int i) {
        this.mediaHeight = i;
    }

    public final void setMediaType(String str) {
        this.mediaType = str;
    }

    public final void setMediaWidth(int i) {
        this.mediaWidth = i;
    }

    public final void setNeedSaveToAlbum(boolean z) {
        this.needSaveToAlbum = z;
    }

    public final void setOnlySeeOne(boolean z) {
        this.isOnlySeeOne = z;
    }

    public final void setSaveDraftPreCheckFail(boolean z) {
        this.saveDraftPreCheckFail = z;
    }

    public final void setSendStartTime(long j) {
        this.sendStartTime = j;
    }

    public final void setShootTogetherEntryData(ShootTogetherEntryData shootTogetherEntryData) {
        this.shootTogetherEntryData = shootTogetherEntryData;
    }

    public final void setShouldSendShareComplete(boolean z) {
        this.shouldSendShareComplete = z;
    }

    public final void setSrcFramePath(String str) {
        this.srcFramePath = str;
    }

    public final void setSrcVideoMd5(String str) {
        this.srcVideoMd5 = str;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }
}
