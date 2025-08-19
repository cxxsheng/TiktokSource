package com.bytedance.minigame.nativegame.decompress.decoder;

import com.bytedance.starkcontainer.xz.XzNativeInputStream;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class XzDecoder implements IDecoder {
    @Override // com.bytedance.minigame.nativegame.decompress.decoder.IDecoder
    public InputStream getCompressedStream(InputStream inputStream) {
        return new XzNativeInputStream(inputStream);
    }
}
