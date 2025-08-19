package com.ss.android.ugc.aweme.lego.experiment;

/* loaded from: classes21.dex */
public final class CpuMonitorValueHelper {
    public static final CpuMonitorValueHelper INSTANCE = new CpuMonitorValueHelper();

    public final CpuMonitorValue parseValue(long j) {
        return new CpuMonitorValue(j % 100, (j / 100) % 100000000);
    }
}
