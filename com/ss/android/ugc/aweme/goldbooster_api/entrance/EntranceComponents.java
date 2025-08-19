package com.ss.android.ugc.aweme.goldbooster_api.entrance;

/* loaded from: classes19.dex */
public enum EntranceComponents {
    Tips("tips"),
    Lottie("lottie_view"),
    Icon("background"),
    Debug("debug");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    EntranceComponents(String str) {
        this.desc = str;
    }
}
