package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;
import java.io.File;

/* loaded from: classes14.dex */
public class TextureOpt {
    public static native int nativeUnblockJNISurfaceTexture();

    public static int unblockJNISurfaceTexture() {
        if (!JatoNativeLoader.loadLibrary()) {
            return -1;
        }
        if (new File("/data/local/tmp/disable_sf_opt").exists()) {
            return 0;
        }
        return nativeUnblockJNISurfaceTexture();
    }
}
