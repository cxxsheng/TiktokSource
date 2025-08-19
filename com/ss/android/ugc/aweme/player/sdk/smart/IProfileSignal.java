package com.ss.android.ugc.aweme.player.sdk.smart;

import X.C20017513Du;

/* loaded from: classes36.dex */
public interface IProfileSignal {
    public static final C20017513Du Companion = C20017513Du.LIZ;

    float getComputeProfile(PerfLevel perfLevel);

    float getCpuScore();

    float getCpuUsage(PerfLevel perfLevel);

    float getDeviceScore();

    float getGpuScore();

    float getMainProfile(PerfLevel perfLevel);

    float getMemoryProfile(PerfLevel perfLevel);

    float getNetworkProfile(PerfLevel perfLevel);

    float getPowerProfile(PerfLevel perfLevel);
}
