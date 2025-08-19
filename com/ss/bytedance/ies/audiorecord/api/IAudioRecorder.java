package com.ss.bytedance.ies.audiorecord.api;

import android.content.Context;
import com.ss.bytedance.ies.audiorecord.api.model.AudioStreamFormat;

/* loaded from: classes8.dex */
public interface IAudioRecorder {
    int getBGMVolume();

    int getDeviceLoopAndAlgDelay();

    String getInputStreamReportString();

    String getOutStreamReportString();

    void getScoreInfo(double[] dArr);

    int getVoiceVolume();

    void init(String str, Context context, AudioStreamFormat audioStreamFormat);

    void initHardwareEarMonitor();

    boolean isHardWareEarMonitorEnable();

    boolean isHardWareEarMonitorInitialed();

    boolean isSoftWareEarMonitorEnable();

    void pauseBGM();

    void release();

    void resumeBGM();

    void seekBGMTo(long j);

    void seekMidiTo(long j);

    void setBGMProgrssListener(BGMProgressListener bGMProgressListener, long j);

    void setBGMTrack(String str, String str2);

    void setEnableSyncWithVocal(boolean z);

    void setEventHandler(IAudioRecordEventHandler iAudioRecordEventHandler);

    void setHardWareEarMonitorOpen(boolean z);

    int setMidiRes(String str, String str2);

    void setOriginEnable(boolean z);

    void setPitchShift(int i);

    void setRecordInputCallback(RecordInputCallback recordInputCallback);

    void setRecordSaveFile(String str);

    void setRecordSinkCallback(RecordSinkCallback recordSinkCallback);

    void setSoftWareEarMonitorOpen(boolean z);

    void setTuningEffect(int i, int i2);

    void setTuningEffect(String str, String str2, boolean z);

    void setVoiceAccompanySourceLufs(float f);

    void setVoiceAccompanySourcePeak(float f);

    void setVoiceAccompanyTargetLufs(float f);

    void setVoiceTargetLufs(float f);

    void startAccompanyTrack(long j);

    void startBGM(long j);

    void startFullTrack(long j);

    void startRecord();

    void startWriteFile();

    void stopBGM();

    void stopRecord();

    void stopWriteFile();

    void updateBGMVolume(int i);

    void updateHardWareEarMonitorVolume(int i);

    void updateSoftWareEarMonitorVolume(int i);

    void updateVoiceVolume(int i);
}
