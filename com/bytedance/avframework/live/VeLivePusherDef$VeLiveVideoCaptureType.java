package com.bytedance.avframework.live;

/* loaded from: classes.dex */
public enum VeLivePusherDef$VeLiveVideoCaptureType {
    VeLiveVideoCaptureNone,
    VeLiveVideoCaptureFrontCamera,
    VeLiveVideoCaptureBackCamera,
    VeLiveVideoCaptureDualCamera,
    VeLiveVideoCaptureScreen,
    VeLiveVideoCaptureExternal,
    VeLiveVideoCaptureCustomImage,
    VeLiveVideoCaptureLastFrame,
    VeLiveVideoCaptureDummyFrame;

    public boolean isCameraCapture() {
        if (this != VeLiveVideoCaptureFrontCamera && this != VeLiveVideoCaptureBackCamera && this != VeLiveVideoCaptureDualCamera) {
            return false;
        }
        return true;
    }

    public boolean isStaticImageCapture() {
        if (this != VeLiveVideoCaptureCustomImage && this != VeLiveVideoCaptureLastFrame && this != VeLiveVideoCaptureDummyFrame) {
            return false;
        }
        return true;
    }
}
