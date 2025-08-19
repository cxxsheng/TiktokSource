package com.bytedance.codecx;

import android.view.Surface;

/* loaded from: classes48.dex */
public class CodecXVideoSurfaceController {
    public static CodecXVideoSurfaceController instance = new CodecXVideoSurfaceController();
    public CodecXSurfaceListener mSurfaceLisener;
    public boolean usePassSurfaceMode;

    public interface CodecXSurfaceListener {
        void onSurfaceAvailable(Surface surface);
    }

    public static CodecXVideoSurfaceController getInstance() {
        return instance;
    }

    public boolean usePassSurfaceMode() {
        return this.usePassSurfaceMode;
    }

    public void setPassSurfaceMode(boolean z) {
        this.usePassSurfaceMode = z;
    }

    public void setSurfaceListener(CodecXSurfaceListener codecXSurfaceListener) {
        this.mSurfaceLisener = codecXSurfaceListener;
    }

    public void setSurface(Surface surface) {
        CodecXSurfaceListener codecXSurfaceListener = this.mSurfaceLisener;
        if (codecXSurfaceListener != null) {
            codecXSurfaceListener.onSurfaceAvailable(surface);
        }
    }
}
