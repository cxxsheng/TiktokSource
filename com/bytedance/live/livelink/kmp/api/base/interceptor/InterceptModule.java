package com.bytedance.live.livelink.kmp.api.base.interceptor;

/* loaded from: classes8.dex */
public enum InterceptModule {
    INVALID("invalid"),
    SEI_MANAGER("sei_manager"),
    VIDEO_MANAGER("video_manager"),
    STREAM_MIX("stream_mix"),
    CLIENT_STREAM_MIX("client_stream_mix"),
    SERVER_STREAM_MIX("server_stream_mix");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    InterceptModule(String str) {
        this.value = str;
    }
}
