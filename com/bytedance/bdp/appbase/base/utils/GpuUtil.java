package com.bytedance.bdp.appbase.base.utils;

import java.io.File;

/* loaded from: classes21.dex */
public final class GpuUtil {
    public static final GpuUtil INSTANCE = new GpuUtil();
    public static final RendererType LIZ;

    public enum RendererType {
        ADRENO,
        MALI,
        MEDIATEK,
        UNKNOWN
    }

    static {
        RendererType rendererType;
        if (new File("/sys/class/kgsl/kgsl-3d0/gpubusy").canRead()) {
            rendererType = RendererType.ADRENO;
        } else if (new File("/sys/class/misc/mali0/device/utilization").canRead()) {
            rendererType = RendererType.MALI;
        } else if (new File("/sys/module/ged/parameters/gpu_idle").canRead()) {
            rendererType = RendererType.MEDIATEK;
        } else {
            rendererType = RendererType.UNKNOWN;
        }
        LIZ = rendererType;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final double getGpuUsage(boolean r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.utils.GpuUtil.getGpuUsage(boolean):double");
    }
}
