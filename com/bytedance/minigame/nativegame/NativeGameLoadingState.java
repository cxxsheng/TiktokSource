package com.bytedance.minigame.nativegame;

/* loaded from: classes4.dex */
public enum NativeGameLoadingState {
    META_READY(10),
    PKG_DOWNLOAD_START(11),
    PKG_DOWNLOAD_SUCCESS(80),
    UN_ZIP_START(81),
    LINK_SO_START(85),
    LINK_SO_END(90),
    CHECK_UNITY_PLAYER_ENV_START(91),
    CHECK_UNITY_PLAYER_ENV_SUCCESS(94),
    BIND_UNITY_PLAYER_START(95),
    BIND_UNITY_PLAYER_SUCCESS(100);

    public final int progress;

    public final int getProgress() {
        return this.progress;
    }

    NativeGameLoadingState(int i) {
        this.progress = i;
    }
}
