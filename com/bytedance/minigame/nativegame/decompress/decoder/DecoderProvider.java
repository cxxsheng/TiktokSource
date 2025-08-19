package com.bytedance.minigame.nativegame.decompress.decoder;

/* loaded from: classes4.dex */
public class DecoderProvider {
    public static IDecoder getDecoder(int i) {
        if (i != 2) {
            return null;
        }
        return new XzDecoder();
    }
}
