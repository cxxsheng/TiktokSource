package com.bytedance.minigame.webglgame;

/* loaded from: classes4.dex */
public enum WebGlGameLoadingState {
    META_READY(10),
    PKG_DOWNLOAD_START(11),
    PKG_DOWNLOAD_SUCCESS(60),
    UN_ZIP_START(61),
    UN_ZIP_SUCCESS(70),
    BIND_JS_RUNTIME_START(71),
    BIND_JS_RUNTIME_SUCCESS(75),
    BIND_GAME_ENGINE_START(76),
    BIND_GAME_ENGINE_SUCCESS(80),
    LOAD_GAME_JS_START(81),
    LOAD_GAME_JS_SUCCESS(85),
    LOAD_BUNDLES_START(86),
    LOAD_BUNDLES_SUCCESS(90),
    FIRST_FRAME_SUCCESS(94),
    LOAD_WASM_START(95),
    LOAD_WASM_SUCCESS(100);

    public final int progress;

    public final int getProgress() {
        return this.progress;
    }

    WebGlGameLoadingState(int i) {
        this.progress = i;
    }
}
