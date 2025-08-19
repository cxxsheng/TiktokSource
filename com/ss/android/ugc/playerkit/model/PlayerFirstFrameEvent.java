package com.ss.android.ugc.playerkit.model;

import java.io.Serializable;

/* loaded from: classes36.dex */
public class PlayerFirstFrameEvent implements Serializable {
    public int accertSessionPrepareType;
    public String actionType;
    public boolean bytevc1;
    public int codecType;
    public long currentTimeMillis;
    public long elapsedRealtime;
    public boolean enablePlayerSdkEventTracking;
    public int engineState;
    public boolean hasSetToken;
    public int hwDecErrReason;
    public String id;
    public boolean isCodecTypeChanged;
    public boolean isEncodedKeyUpdated;
    public Boolean isMidRollAdVideo;
    public boolean isMute;
    public boolean isPrepareAgainWhenPrepared;
    public boolean isTextureRender;
    public String mDecryptionKeys;
    public String mEncodedKeys;
    public long onRenderTime;
    public int playJavaThreadPriority;
    public int playerArchVersion;
    public boolean preDemuxCompeted;
    public int prerenderJavaThreadPriority;
    public int recyclerType;
    public boolean renderDisplayed;
    public int sessionCnt;
    public int sessionStatus;
    public String subTag;
    public long tid;
    public int urlProtocolType;

    public int getAccertSessionPrepareType() {
        return this.accertSessionPrepareType;
    }

    public int getCodecType() {
        return this.codecType;
    }

    public long getCurrentTimeMillis() {
        return this.currentTimeMillis;
    }

    public String getDecryptionKeys() {
        return this.mDecryptionKeys;
    }

    public long getElapsedRealtime() {
        return this.elapsedRealtime;
    }

    public String getEncodedKeys() {
        return this.mEncodedKeys;
    }

    public int getEngineState() {
        return this.engineState;
    }

    public int getHwDecErrReason() {
        return this.hwDecErrReason;
    }

    public String getId() {
        return this.id;
    }

    public long getOnRenderTime() {
        return this.onRenderTime;
    }

    public int getPlayJavaThreadPriority() {
        return this.playJavaThreadPriority;
    }

    public int getPlayerArchVersion() {
        return this.playerArchVersion;
    }

    public int getPlayerSessionCnt() {
        return this.sessionCnt;
    }

    public int getPrerenderJavaThreadPriority() {
        return this.prerenderJavaThreadPriority;
    }

    public int getRecyclerType() {
        return this.recyclerType;
    }

    public boolean getRenderDisplayed() {
        return this.renderDisplayed;
    }

    public int getSessionStatus() {
        return this.sessionStatus;
    }

    public long getTid() {
        return this.tid;
    }

    public int getUrlProtocolType() {
        return this.urlProtocolType;
    }

    public boolean isCodecTypeChanged() {
        return this.isCodecTypeChanged;
    }

    public boolean isEncodedKeyUpdated() {
        return this.isEncodedKeyUpdated;
    }

    public boolean isMute() {
        return this.isMute;
    }

    public boolean isPlayerSdkEventTrackingEnabled() {
        return this.enablePlayerSdkEventTracking;
    }

    public boolean isPreDemuxCompeted() {
        return this.preDemuxCompeted;
    }

    public boolean isPrepareAgainWhenPrepared() {
        return this.isPrepareAgainWhenPrepared;
    }

    public boolean isTextureRender() {
        return this.isTextureRender;
    }

    public boolean getIsMidRollAdVideo() {
        return this.isMidRollAdVideo.booleanValue();
    }

    public boolean isBytevc1() {
        if (1 == this.codecType) {
            return true;
        }
        return false;
    }

    public boolean isPlayerSdkEventTrackingDisabled() {
        return !this.enablePlayerSdkEventTracking;
    }

    public void setAccertSessionPrepareType(int i) {
        this.accertSessionPrepareType = i;
    }

    public void setBytevc1(boolean z) {
        this.codecType = z ? 1 : 0;
    }

    public void setCodecType(int i) {
        this.codecType = i;
    }

    public void setCodecTypeChanged(boolean z) {
        this.isCodecTypeChanged = z;
    }

    public void setCurrentTimeMillis(long j) {
        this.currentTimeMillis = j;
    }

    public void setDecryptionKeys(String str) {
        this.mDecryptionKeys = str;
    }

    public void setElapsedRealtime(long j) {
        this.elapsedRealtime = j;
    }

    public void setEnablePlayerSdkEventTracking(boolean z) {
        this.enablePlayerSdkEventTracking = z;
    }

    public void setEncodedKeyUpdated(boolean z) {
        this.isEncodedKeyUpdated = z;
    }

    public void setEncodedKeys(String str) {
        this.mEncodedKeys = str;
    }

    public void setEngineState(int i) {
        this.engineState = i;
    }

    public void setHwDecErrReason(int i) {
        this.hwDecErrReason = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setMute(boolean z) {
        this.isMute = z;
    }

    public void setOnRenderTime(long j) {
        this.onRenderTime = j;
    }

    public void setPlayJavaThreadPriority(int i) {
        this.playJavaThreadPriority = i;
    }

    public void setPlayerArchVersion(int i) {
        this.playerArchVersion = i;
    }

    public void setPlayerSessionCnt(int i) {
        this.sessionCnt = i;
    }

    public void setPreDemuxCompeted(boolean z) {
        this.preDemuxCompeted = z;
    }

    public void setPrepareAgainWhenPrepared(boolean z) {
        this.isPrepareAgainWhenPrepared = z;
    }

    public void setPrerenderJavaThreadPriority(int i) {
        this.prerenderJavaThreadPriority = i;
    }

    public void setRecyclerType(int i) {
        this.recyclerType = i;
    }

    public void setRenderDisplayed(boolean z) {
        this.renderDisplayed = z;
    }

    public void setSessionStatus(int i) {
        this.sessionStatus = i;
    }

    public void setTextureRender(boolean z) {
        this.isTextureRender = z;
    }

    public void setTid(long j) {
        this.tid = j;
    }

    public void setIsMidRollAdVideo(boolean z) {
        this.isMidRollAdVideo = Boolean.valueOf(z);
    }

    public void setUrlProtocolType(int i) {
        this.urlProtocolType = Math.max(i, -1);
    }

    public PlayerFirstFrameEvent(String str, boolean z, boolean z2) {
        this(str, z ? 1 : 0, z2);
    }

    public PlayerFirstFrameEvent(String str, int i, boolean z) {
        this.engineState = -1;
        this.tid = -1L;
        this.onRenderTime = -1L;
        this.elapsedRealtime = -1L;
        this.currentTimeMillis = -1L;
        this.urlProtocolType = -1;
        this.actionType = "";
        this.mEncodedKeys = "";
        this.mDecryptionKeys = "";
        this.isMidRollAdVideo = Boolean.FALSE;
        this.id = str;
        this.codecType = i;
        this.renderDisplayed = z;
    }
}
