package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;

/* loaded from: classes8.dex */
public abstract class VideoEncoderFactory extends NativeObject {
    public abstract VideoEncoder CreateVideoEncoder(String str, boolean z);

    public abstract String GetSupportedFormats();

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
    }
}
