package com.bytedance.bmf_mods_lite.packageHandler;

import X.C2304801F3j;

/* loaded from: classes47.dex */
public class PackageHandler {
    public long LIZ;

    private native int nativeBmfPackageDisableAlg(long j, int i);

    private native int nativeBmfPackageEnableAlg(long j, long j2);

    private native int nativeBmfPackageEnableAlgAsync(long j, long j2);

    private native int nativeBmfPackageGetAlgInstanceId(long j);

    private native int nativeBmfPackageGetAlgStatus(long j);

    private native int nativeBmfPackageGetHandlerAlgCreateCount(long j);

    private native int nativeBmfPackageGetInfo(long j, long j2);

    private native int nativeBmfPackageInit(long j, long j2);

    private native int nativeBmfPackageProcess(long j, long j2, long j3, long j4, long j5);

    private native int nativeBmfPackageRelease(long j);

    private native int nativeBmfPackageSetCurrentThreadGlobalDeviceContext(long j);

    private native int nativeBmfPackageUnrefVideoFrame(long j, long j2);

    private native long nativeCreateBmfPackage();

    public final void finalize() {
        long j = this.LIZ;
        if (j != 0) {
            nativeBmfPackageRelease(j);
            this.LIZ = 0L;
        }
    }

    public PackageHandler() {
        boolean z = C2304801F3j.LIZIZ;
        if (!C2304801F3j.LIZIZ) {
            return;
        }
        this.LIZ = nativeCreateBmfPackage();
    }

    public final int LIZIZ(VideoFrame videoFrame) {
        long j = this.LIZ;
        if (j == 0) {
            return -100010;
        }
        return nativeBmfPackageUnrefVideoFrame(j, videoFrame.LIZ);
    }

    public final int LIZ(VideoFrame videoFrame, Param param, VideoFrame videoFrame2, Param param2) {
        long j = this.LIZ;
        if (j == 0) {
            return -100010;
        }
        return nativeBmfPackageProcess(j, videoFrame.LIZ, param.LIZ, videoFrame2.LIZ, param2.LIZ);
    }
}
