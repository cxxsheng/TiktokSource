package com.ss.bytedance.ies.videoclip.api.export;

import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ExportConfigProxy {
    public int audioBitRate;
    public int audioChannelCount;
    public int audioSampleRate;
    public String filePath;
    public String fileType;
    public int height;
    public boolean highLevel;
    public CMTimeRange timeRange;
    public int videoBitRate;
    public int videoFrameRate;
    public int width;

    public final int getAudioBitRate() {
        return this.audioBitRate;
    }

    public final int getAudioChannelCount() {
        return this.audioChannelCount;
    }

    public final int getAudioSampleRate() {
        return this.audioSampleRate;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getFileType() {
        return this.fileType;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getHighLevel() {
        return this.highLevel;
    }

    public final CMTimeRange getTimeRange() {
        return this.timeRange;
    }

    public final int getVideoBitRate() {
        return this.videoBitRate;
    }

    public final int getVideoFrameRate() {
        return this.videoFrameRate;
    }

    public final int getWidth() {
        return this.width;
    }

    public ExportConfigProxy() {
        CMTimeRange cMTimeRange = CMTimeRange.CMTimeRangeInvalid;
        Intrinsics.checkExpressionValueIsNotNull(cMTimeRange, "CMTimeRange.CMTimeRangeInvalid");
        this.timeRange = cMTimeRange;
        this.filePath = "";
        this.fileType = "";
        this.audioChannelCount = 2;
        this.audioSampleRate = 48000;
    }

    public final void setAudioBitRate(int i) {
        this.audioBitRate = i;
    }

    public final void setAudioChannelCount(int i) {
        this.audioChannelCount = i;
    }

    public final void setAudioSampleRate(int i) {
        this.audioSampleRate = i;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFileType(String str) {
        this.fileType = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setHighLevel(boolean z) {
        this.highLevel = z;
    }

    public final void setTimeRange(CMTimeRange cMTimeRange) {
        this.timeRange = cMTimeRange;
    }

    public final void setVideoBitRate(int i) {
        this.videoBitRate = i;
    }

    public final void setVideoFrameRate(int i) {
        this.videoFrameRate = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
