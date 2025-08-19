package com.bytedance.minigame.merge.app.minigame.basic.volume;

/* loaded from: classes43.dex */
public final class VolumeStreamHelper {
    public static final VolumeStreamHelper INSTANCE = new VolumeStreamHelper();

    public final int reTransformType(int i) {
        if (i == 3841) {
            return 1;
        }
        return i == 3842 ? 2 : 0;
    }

    public final int transformType(int i, int i2) {
        if (i == 1) {
            return 3841;
        }
        if (i == 2) {
            return 3842;
        }
        return i2;
    }
}
