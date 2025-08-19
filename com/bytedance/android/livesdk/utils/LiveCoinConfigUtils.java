package com.bytedance.android.livesdk.utils;

import X.C09EP;
import com.bytedance.android.live.api.IImageModel;

/* loaded from: classes39.dex */
public final class LiveCoinConfigUtils {
    public static final LiveCoinConfigUtils INSTANCE = new LiveCoinConfigUtils();

    public final String getCoinIcon() {
        return C09EP.LIZ.getValue().LJ();
    }

    public final IImageModel getCoinIconImage() {
        return C09EP.LIZ.getValue().LIZLLL();
    }

    public final String getCurrency() {
        return C09EP.LIZ.getValue().LIZ();
    }

    public final String getCurrencyDesc() {
        return C09EP.LIZ.getValue().LIZIZ();
    }

    public final String getCurrencyFullDesc() {
        return C09EP.LIZ.getValue().LIZJ();
    }

    public final String getPoint() {
        return C09EP.LIZ.getValue().LJFF();
    }

    public final boolean isNew() {
        return C09EP.LIZ.getValue().LJI();
    }
}
