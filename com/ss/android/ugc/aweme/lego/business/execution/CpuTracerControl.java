package com.ss.android.ugc.aweme.lego.business.execution;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CpuTracerControl {
    public static final Companion Companion = new Companion();
    public final CpuTracer cpuTracer;
    public final int type;

    public static final class Companion {
    }

    public final CpuTracer getCpuTracer() {
        return this.cpuTracer;
    }

    public final int getType() {
        return this.type;
    }

    public CpuTracerControl(int i, CpuTracer cpuTracer) {
        Intrinsics.checkNotNullParameter(cpuTracer, "cpuTracer");
        this.type = i;
        this.cpuTracer = cpuTracer;
    }
}
