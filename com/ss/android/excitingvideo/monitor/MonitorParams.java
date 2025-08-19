package com.ss.android.excitingvideo.monitor;

import X.C20303414Pt;
import X.C21474318uA;
import X.C643390P5i;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import java.util.Map;

/* loaded from: classes40.dex */
public class MonitorParams {
    public int adTimes;
    public int adTimesWithoutChange;
    public C21474318uA adVideoBmfSrConfig;
    public C643390P5i adVideoFormatInfo;
    public int enableSrType;
    public int hasClickAgainPanel;
    public int hasShowAgainPanel;
    public int mAdCount;
    public String mAdFrom;
    public long mAdParserEndTime;
    public Map<String, String> mBitRateResult;
    public String mCreatorId;
    public String mCreatorScene;
    public long mDataReceivedCurTime;
    public long mDuration;
    public long mDurationCacheData;
    public long mDurationLaunch;
    public long mDurationNetRequest;
    public long mDurationPlayerRender;
    public long mDurationReBack;
    public long mDurationTemplateLoad;
    public long mDurationViewRender;
    public long mDynamicRenderBeginCurTime;
    public long mDynamicRenderSuccessCurTime;
    public long mDynamicStartCurTime;
    public long mDynamicTempLoadBeginCurTime;
    public long mDynamicTempLoadSuccessCurTime;
    public boolean mHasMonitorJsbError;
    public boolean mIsPreload;
    public long mLatestShowCurTime;
    public int mLynxStatus;
    public LynxTemplateLoadData mLynxTemplateLoadData;
    public long mNaRenderSuccessCurTime;
    public long mNativeStartCurTime;
    public long mPlayDuration;
    public long mRequestBeginTime;
    public long mRequestEndTime;
    public String mResolution;
    public long mStartExcitingVideoCurTime;
    public long mStartFallbackCurTime;
    public long mStayDuration;
    public int mTemplateDataEnterFrom;
    public long mVideoBufferEndTime;
    public long mVideoBufferStartTime;
    public long mVideoFirstFrameCurTime;
    public float sourceVolumeLoudness;
    public float targetVolumeLoudness;
    public C20303414Pt videoABRStrategyConfig;
    public boolean videoPlayUsedSR;
    public int videoSRFailedReason;
    public int mPlayStatus = 1;
    public int mPlayDurationStatus = 5;

    public static long getValidDuration(long j) {
        if (j < 0 || j > 10000000) {
            return 0L;
        }
        return j;
    }

    public int getAdCount() {
        return this.mAdCount;
    }

    public String getAdFrom() {
        return this.mAdFrom;
    }

    public long getAdParserEndTime() {
        return this.mAdParserEndTime;
    }

    public int getAdTimes() {
        return this.adTimes;
    }

    public int getAdTimesWithoutChange() {
        return this.adTimesWithoutChange;
    }

    public C21474318uA getAdVideoBmfSrConfig() {
        return this.adVideoBmfSrConfig;
    }

    public C643390P5i getAdVideoFormatInfo() {
        return this.adVideoFormatInfo;
    }

    public Map<String, String> getBitRateResult() {
        return this.mBitRateResult;
    }

    public String getCreatorId() {
        return this.mCreatorId;
    }

    public String getCreatorScene() {
        return this.mCreatorScene;
    }

    public long getDataReceivedCurTime() {
        return this.mDataReceivedCurTime;
    }

    public long getDuration() {
        return this.mDuration;
    }

    public long getDurationCacheData() {
        return this.mDurationCacheData;
    }

    public long getDurationLaunch() {
        return this.mDurationLaunch;
    }

    public long getDurationNetRequest() {
        return this.mDurationNetRequest;
    }

    public long getDurationPlayerRender() {
        return this.mDurationPlayerRender;
    }

    public long getDurationReBack() {
        return this.mDurationReBack;
    }

    public long getDurationTemplateLoad() {
        return this.mDurationTemplateLoad;
    }

    public long getDurationViewRender() {
        return this.mDurationViewRender;
    }

    public long getDynamicRenderBeginCurTime() {
        return this.mDynamicRenderBeginCurTime;
    }

    public long getDynamicRenderSuccessCurTime() {
        return this.mDynamicRenderSuccessCurTime;
    }

    public long getDynamicStartCurTime() {
        return this.mDynamicStartCurTime;
    }

    public long getDynamicTempLoadBeginCurTime() {
        return this.mDynamicTempLoadBeginCurTime;
    }

    public long getDynamicTempLoadSuccCurTime() {
        return this.mDynamicTempLoadSuccessCurTime;
    }

    public int getEnableSrType() {
        return this.enableSrType;
    }

    public int getLynxStatus() {
        return this.mLynxStatus;
    }

    public LynxTemplateLoadData getLynxTemplateLoadData() {
        return this.mLynxTemplateLoadData;
    }

    public long getNaRenderSuccessCurTime() {
        return this.mNaRenderSuccessCurTime;
    }

    public long getNativeStartCurTime() {
        return this.mNativeStartCurTime;
    }

    public long getPlayDuration() {
        return this.mPlayDuration;
    }

    public int getPlayDurationStatus() {
        return this.mPlayDurationStatus;
    }

    public int getPlayStatus() {
        return this.mPlayStatus;
    }

    public long getRequestBeginTime() {
        return this.mRequestBeginTime;
    }

    public long getRequestEndTime() {
        return this.mRequestEndTime;
    }

    public String getResolution() {
        return this.mResolution;
    }

    public float getSourceVolumeLoudness() {
        return this.sourceVolumeLoudness;
    }

    public long getStartExcitingVideoCurTime() {
        return this.mStartExcitingVideoCurTime;
    }

    public long getStartFallbackCurTime() {
        return this.mStartFallbackCurTime;
    }

    public float getTargetVolumeLoudness() {
        return this.targetVolumeLoudness;
    }

    public int getTemplateDataEnterFrom() {
        return this.mTemplateDataEnterFrom;
    }

    public C20303414Pt getVideoABRStrategyConfig() {
        return this.videoABRStrategyConfig;
    }

    public long getVideoFirstFrameCurTime() {
        return this.mVideoFirstFrameCurTime;
    }

    public int getVideoSRFailedReasonCode() {
        return this.videoSRFailedReason;
    }

    public boolean isHasMonitorJsbError() {
        return this.mHasMonitorJsbError;
    }

    public boolean isPreload() {
        return this.mIsPreload;
    }

    public boolean isVideoPlayUsedSR() {
        return this.videoPlayUsedSR;
    }

    public long getVideoBufferDuration() {
        return (this.mVideoBufferEndTime - this.mVideoBufferStartTime) / 1000;
    }

    public void setAdCount(int i) {
        this.mAdCount = i;
    }

    public void setAdFrom(String str) {
        this.mAdFrom = str;
    }

    public void setAdParserEndTime(long j) {
        this.mAdParserEndTime = j;
    }

    public void setAdTimes(int i) {
        this.adTimes = i;
    }

    public void setAdTimesWithoutChange(int i) {
        this.adTimesWithoutChange = i;
    }

    public void setAdVideoBmfSrConfig(C21474318uA c21474318uA) {
        this.adVideoBmfSrConfig = c21474318uA;
    }

    public void setAdVideoFormatInfo(C643390P5i c643390P5i) {
        this.adVideoFormatInfo = c643390P5i;
    }

    public void setBitRateResult(Map<String, String> map) {
        this.mBitRateResult = map;
    }

    public void setCreatorId(String str) {
        this.mCreatorId = str;
    }

    public void setCreatorScene(String str) {
        this.mCreatorScene = str;
    }

    public void setDataReceivedCurTime(long j) {
        this.mDataReceivedCurTime = j;
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setDurationCacheData(long j) {
        this.mDurationCacheData = j;
    }

    public void setDynamicRenderBeginCurTime(long j) {
        this.mDynamicRenderBeginCurTime = j;
    }

    public void setDynamicRenderSuccessCurTime(long j) {
        this.mDynamicRenderSuccessCurTime = j;
    }

    public void setDynamicStartCurTime(long j) {
        this.mDynamicStartCurTime = j;
    }

    public void setDynamicTempLoadBeginCurTime(long j) {
        this.mDynamicTempLoadBeginCurTime = j;
    }

    public void setDynamicTempLoadSuccCurTime(long j) {
        this.mDynamicTempLoadSuccessCurTime = j;
    }

    public void setEnableSrType(int i) {
        this.enableSrType = i;
    }

    public void setHasMonitorJsbError(boolean z) {
        this.mHasMonitorJsbError = z;
    }

    public void setIsPreload(boolean z) {
        this.mIsPreload = z;
    }

    public void setLatestShowCurtime(long j) {
        this.mLatestShowCurTime = j;
    }

    public void setLynxStatus(int i) {
        this.mLynxStatus = i;
    }

    public void setLynxTemplateLoadData(LynxTemplateLoadData lynxTemplateLoadData) {
        this.mLynxTemplateLoadData = lynxTemplateLoadData;
    }

    public void setNaRenderSuccessCurTime(long j) {
        this.mNaRenderSuccessCurTime = j;
    }

    public void setNativeStartCurTime(long j) {
        this.mNativeStartCurTime = j;
    }

    public void setPlayDuration(long j) {
        this.mPlayDuration = j;
    }

    public void setPlayDurationStatus(int i) {
        this.mPlayDurationStatus = i;
    }

    public void setPlayStatus(int i) {
        this.mPlayStatus = i;
    }

    public void setRequestBeginTime(long j) {
        this.mRequestBeginTime = j;
    }

    public void setRequestEndTime(long j) {
        this.mRequestEndTime = j;
    }

    public void setResolution(String str) {
        this.mResolution = str;
    }

    public void setSourceVolumeLoudness(float f) {
        this.sourceVolumeLoudness = f;
    }

    public void setStartExcitingVideoCurTime(long j) {
        this.mStartExcitingVideoCurTime = j;
    }

    public void setStartFallbackCurTime(long j) {
        this.mStartFallbackCurTime = j;
    }

    public void setStayDuration(long j) {
        this.mStayDuration = j;
    }

    public void setTargetVolumeLoudness(float f) {
        this.targetVolumeLoudness = f;
    }

    public void setTemplateDataEnterFrom(int i) {
        this.mTemplateDataEnterFrom = i;
    }

    public void setVideoABRStrategyConfig(C20303414Pt c20303414Pt) {
        this.videoABRStrategyConfig = c20303414Pt;
    }

    public void setVideoBufferEndTime(long j) {
        this.mVideoBufferEndTime = j;
    }

    public void setVideoBufferStartTime(long j) {
        this.mVideoBufferStartTime = j;
    }

    public void setVideoFirstFrameCurTime(long j) {
        this.mVideoFirstFrameCurTime = j;
    }

    public void setVideoPlayUsedSR(boolean z) {
        this.videoPlayUsedSR = z;
    }

    public void setVideoSRFailedReasonCode(int i) {
        this.videoSRFailedReason = i;
    }

    public void setDurationLaunch(long j) {
        this.mDurationLaunch = getValidDuration(j);
    }

    public void setDurationNetRequest(long j) {
        this.mDurationNetRequest = getValidDuration(j);
    }

    public void setDurationPlayerRender(long j) {
        this.mDurationPlayerRender = getValidDuration(j);
    }

    public void setDurationReBack(long j) {
        this.mDurationReBack = getValidDuration(j);
    }

    public void setDurationTemplateLoad(long j) {
        this.mDurationTemplateLoad = getValidDuration(j);
    }

    public void setDurationViewRender(long j) {
        this.mDurationViewRender = getValidDuration(j);
    }

    public void updateStayDuration(long j) {
        this.mStayDuration += j - this.mLatestShowCurTime;
        this.mLatestShowCurTime = 0L;
    }

    public long getStayDuration(long j) {
        long j2;
        long j3 = this.mLatestShowCurTime;
        if (j3 == 0) {
            j2 = this.mStayDuration;
        } else {
            j2 = (this.mStayDuration + j) - j3;
        }
        return getValidDuration(j2);
    }
}
