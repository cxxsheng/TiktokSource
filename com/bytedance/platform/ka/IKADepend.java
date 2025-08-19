package com.bytedance.platform.ka;

/* loaded from: classes3.dex */
public interface IKADepend {
    boolean doubleCheck();

    boolean enableIfTelephoneInDevMode();

    boolean enableStartInstr();

    boolean enableStartTimer();

    long getActiveTime();

    long getBackgroundProtectInterval();

    String getDaemonProcessName();

    IKaEventCallback getEventCallback();

    long getTimerTimeStamp();

    boolean onlyWorkInBackground();

    int transactFlags();

    boolean useNativeMode();
}
