package com.ss.android.ugc.aweme.closefriends.runtime.data.draft;

import X.C1772470w7G;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentDraft {
    public String activityExtraJson;
    public String activityVideoType;
    public String beautifyId;
    public int cameraFacing;
    public long createTime;
    public boolean enableFlash;
    public String extraUploadFrames;
    public String extraUploadText;
    public String filterExtraJson;
    public String filterList;
    public Boolean isCalendarRecheck;
    public boolean isMomentCalendarUpload;
    public boolean isNewMomentSpring;
    public boolean isPublished;
    public boolean isRealDualCamera;
    public String notesMomentAudioWave;
    public String notesMomentText;
    public int painted;
    public String partSeeUserListJson;
    public int permissionType;
    public long publishCalendarTime;
    public String publishExtraJson;
    public int retakeCount;
    public int textAdded;
    public int type;
    public long updateTime;
    public int videoDuration;
    public float zoom;
    public String publishId = "";
    public String filePath = "";
    public String filePathSecondary = "";
    public int videoType = -1;
    public int videoTypeSecondary = -1;
    public String coverFilePath = "";
    public String coverFilePathSecondary = "";
    public Integer canvasWidth = -1;
    public Integer canvasHeight = -1;
    public String sourceType = "";

    public final String getActivityExtraJson() {
        return this.activityExtraJson;
    }

    public final String getActivityVideoType() {
        return this.activityVideoType;
    }

    public final String getBeautifyId() {
        return this.beautifyId;
    }

    public final int getCameraFacing() {
        return this.cameraFacing;
    }

    public final Integer getCanvasHeight() {
        return this.canvasHeight;
    }

    public final Integer getCanvasWidth() {
        return this.canvasWidth;
    }

    public final String getCoverFilePath() {
        return this.coverFilePath;
    }

    public final String getCoverFilePathSecondary() {
        return this.coverFilePathSecondary;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final boolean getEnableFlash() {
        return this.enableFlash;
    }

    public final String getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final String getExtraUploadText() {
        return this.extraUploadText;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFilePathSecondary() {
        return this.filePathSecondary;
    }

    public final String getFilterExtraJson() {
        return this.filterExtraJson;
    }

    public final String getFilterList() {
        return this.filterList;
    }

    public final String getNotesMomentAudioWave() {
        return this.notesMomentAudioWave;
    }

    public final String getNotesMomentText() {
        return this.notesMomentText;
    }

    public final int getPainted() {
        return this.painted;
    }

    public final String getPartSeeUserListJson() {
        return this.partSeeUserListJson;
    }

    public final int getPermissionType() {
        return this.permissionType;
    }

    public final long getPublishCalendarTime() {
        return this.publishCalendarTime;
    }

    public final String getPublishExtraJson() {
        return this.publishExtraJson;
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final int getRetakeCount() {
        return this.retakeCount;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final int getTextAdded() {
        return this.textAdded;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final int getVideoDuration() {
        return this.videoDuration;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final int getVideoTypeSecondary() {
        return this.videoTypeSecondary;
    }

    public final float getZoom() {
        return this.zoom;
    }

    public final Boolean isCalendarRecheck() {
        return this.isCalendarRecheck;
    }

    public final boolean isMomentCalendarUpload() {
        return this.isMomentCalendarUpload;
    }

    public final boolean isNewMomentSpring() {
        return this.isNewMomentSpring;
    }

    public final boolean isPublished() {
        return this.isPublished;
    }

    public final boolean isRealDualCamera() {
        return this.isRealDualCamera;
    }

    public MomentDraft() {
        int i = C1772470w7G.LIZ;
        this.permissionType = C1772470w7G.LJ;
        this.partSeeUserListJson = "";
        this.extraUploadText = "";
        this.activityVideoType = "";
        this.activityExtraJson = "";
        this.extraUploadFrames = "";
        this.beautifyId = "";
        this.publishExtraJson = "";
        this.filterList = "";
        this.filterExtraJson = "";
        this.notesMomentText = "";
        this.publishCalendarTime = -1L;
        this.notesMomentAudioWave = "";
    }

    public final void setActivityExtraJson(String str) {
        this.activityExtraJson = str;
    }

    public final void setActivityVideoType(String str) {
        this.activityVideoType = str;
    }

    public final void setCalendarRecheck(Boolean bool) {
        this.isCalendarRecheck = bool;
    }

    public final void setCameraFacing(int i) {
        this.cameraFacing = i;
    }

    public final void setCanvasHeight(Integer num) {
        this.canvasHeight = num;
    }

    public final void setCanvasWidth(Integer num) {
        this.canvasWidth = num;
    }

    public final void setCoverFilePath(String str) {
        this.coverFilePath = str;
    }

    public final void setCoverFilePathSecondary(String str) {
        this.coverFilePathSecondary = str;
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setEnableFlash(boolean z) {
        this.enableFlash = z;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFilePathSecondary(String str) {
        this.filePathSecondary = str;
    }

    public final void setMomentCalendarUpload(boolean z) {
        this.isMomentCalendarUpload = z;
    }

    public final void setNewMomentSpring(boolean z) {
        this.isNewMomentSpring = z;
    }

    public final void setPainted(int i) {
        this.painted = i;
    }

    public final void setPermissionType(int i) {
        this.permissionType = i;
    }

    public final void setPublishCalendarTime(long j) {
        this.publishCalendarTime = j;
    }

    public final void setPublished(boolean z) {
        this.isPublished = z;
    }

    public final void setRealDualCamera(boolean z) {
        this.isRealDualCamera = z;
    }

    public final void setRetakeCount(int i) {
        this.retakeCount = i;
    }

    public final void setTextAdded(int i) {
        this.textAdded = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }

    public final void setVideoDuration(int i) {
        this.videoDuration = i;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public final void setVideoTypeSecondary(int i) {
        this.videoTypeSecondary = i;
    }

    public final void setZoom(float f) {
        this.zoom = f;
    }

    public final void setBeautifyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.beautifyId = str;
    }

    public final void setExtraUploadFrames(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraUploadFrames = str;
    }

    public final void setExtraUploadText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraUploadText = str;
    }

    public final void setFilterExtraJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterExtraJson = str;
    }

    public final void setFilterList(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.filterList = str;
    }

    public final void setNotesMomentAudioWave(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notesMomentAudioWave = str;
    }

    public final void setNotesMomentText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notesMomentText = str;
    }

    public final void setPartSeeUserListJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.partSeeUserListJson = str;
    }

    public final void setPublishExtraJson(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publishExtraJson = str;
    }

    public final void setPublishId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.publishId = str;
    }

    public final void setSourceType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourceType = str;
    }
}
