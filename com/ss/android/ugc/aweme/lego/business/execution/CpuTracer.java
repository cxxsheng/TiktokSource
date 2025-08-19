package com.ss.android.ugc.aweme.lego.business.execution;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CpuTracer {
    public final CpuReceiver cpuReceiver;
    public final long expiration;
    public final String scene;

    public final CpuReceiver getCpuReceiver() {
        return this.cpuReceiver;
    }

    public final long getExpiration() {
        return this.expiration;
    }

    public final String getScene() {
        return this.scene;
    }

    public CpuTracer(String scene, long j, CpuReceiver cpuReceiver) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.scene = scene;
        this.expiration = j;
        this.cpuReceiver = cpuReceiver;
    }
}
