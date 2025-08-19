package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;

/* loaded from: classes8.dex */
public abstract class AudioEncoderFactory extends NativeObject {
    public abstract AudioEncoder CreateAudioEncoder(String str, boolean z);

    public abstract String GetSupportedFormats();
}
