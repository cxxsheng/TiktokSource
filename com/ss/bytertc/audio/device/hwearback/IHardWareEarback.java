package com.ss.bytertc.audio.device.hwearback;

/* loaded from: classes43.dex */
public interface IHardWareEarback {
    int close();

    int getLatency();

    int init();

    boolean isSupport();

    void notifyEarbackRecordStateChanged(boolean z);

    int open();

    int release();

    int setEffect(int i);

    int setEqualizer(int i);

    int setVolume(int i);
}
