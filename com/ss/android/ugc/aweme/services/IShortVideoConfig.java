package com.ss.android.ugc.aweme.services;

/* loaded from: classes22.dex */
public interface IShortVideoConfig {

    public interface MusicWaveDataListener {
    }

    String cutsameFeatureBits();

    String cutsameSdkVersion();

    void enableHookLibrary(boolean z);

    boolean getUsingOnline();

    boolean isAllowReopenRecord();

    boolean isCallingInFloatWindowEnable();

    boolean isHookLibrary();

    boolean isRecording();

    long maxDuetVideoTime();

    long maxRecordingTime();

    long maxStitchVideoTime();
}
