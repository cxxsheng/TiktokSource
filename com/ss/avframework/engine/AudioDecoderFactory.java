package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;

/* loaded from: classes8.dex */
public abstract class AudioDecoderFactory extends NativeObject {
    public abstract AudioDecoder CreateAudioDecoder(String str, boolean z);

    public abstract String GetSupportedFormats();
}
