package com.ss.byteaudiokit.type.stream;

/* loaded from: classes49.dex */
public class BAudioKitRecordingResult {
    public double fileAudioLevelAverage;
    public long fileDurationMs;
    public boolean fileMute;
    public long firstFrameTimestampMs;
    public long firstNonMuteFrameTimestampMs;
    public long startTimestampMs;
    public int status;
    public long stopTimestampMs;

    public double getFileAudioLevelAverage() {
        return this.fileAudioLevelAverage;
    }

    public long getFileDurationMs() {
        return this.fileDurationMs;
    }

    public long getFirstFrameTimestampMs() {
        return this.firstFrameTimestampMs;
    }

    public long getFirstNonMuteFrameTimestampMs() {
        return this.firstNonMuteFrameTimestampMs;
    }

    public long getStartTimestampMs() {
        return this.startTimestampMs;
    }

    public int getStatus() {
        return this.status;
    }

    public long getStopTimestampMs() {
        return this.stopTimestampMs;
    }

    public boolean isFileMute() {
        return this.fileMute;
    }

    public static BAudioKitRecordingResult create() {
        return new BAudioKitRecordingResult();
    }

    public void setFileAudioLevelAverage(double d) {
        this.fileAudioLevelAverage = d;
    }

    public void setFileDurationMs(long j) {
        this.fileDurationMs = j;
    }

    public void setFileMute(boolean z) {
        this.fileMute = z;
    }

    public void setFirstFrameTimestampMs(long j) {
        this.firstFrameTimestampMs = j;
    }

    public void setFirstNonMuteFrameTimestampMs(long j) {
        this.firstNonMuteFrameTimestampMs = j;
    }

    public void setStartTimestampMs(long j) {
        this.startTimestampMs = j;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setStopTimestampMs(long j) {
        this.stopTimestampMs = j;
    }
}
