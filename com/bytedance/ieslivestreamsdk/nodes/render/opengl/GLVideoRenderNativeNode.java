package com.bytedance.ieslivestreamsdk.nodes.render.opengl;

import android.view.Surface;
import com.bytedance.ieslivestreamsdk.tools.NativeObject;
import com.ss.avframework.live.VeLiveVideoFrame;

/* loaded from: classes8.dex */
public class GLVideoRenderNativeNode extends NativeObject {
    private native void nativeInit(GLVideoRenderNodeBuilder gLVideoRenderNodeBuilder);

    private native void nativeOnLayoutChanged(int i, int i2);

    private native void nativeOnSurfaceChanged(int i, int i2, int i3);

    private native void nativeOnSurfaceCreate(Surface surface);

    private native void nativeOnSurfaceDestroy();

    private native void nativePushVideoFrame(VeLiveVideoFrame veLiveVideoFrame, float[] fArr, float[] fArr2);

    private native void nativePushVideoFrameTemp(int i, boolean z, float[] fArr, float[] fArr2);
}
