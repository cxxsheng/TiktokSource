package com.bytedance.minigame.nativegame.decompress.decoder;

import java.io.InputStream;

/* loaded from: classes4.dex */
public interface IDecoder {
    InputStream getCompressedStream(InputStream inputStream);
}
