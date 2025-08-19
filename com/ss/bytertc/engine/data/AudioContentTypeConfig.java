package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class AudioContentTypeConfig {
    public boolean hasMediaPlayer;
    public boolean hasMic;
    public boolean hasScreenAudio;

    public AudioContentTypeConfig() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioContentTypeConfig{hasMic='");
        sb.append(this.hasMic);
        sb.append('\'');
        sb.append(", hasScreenAudio='");
        sb.append(this.hasScreenAudio);
        sb.append('\'');
        sb.append(", hasMediaPlayer='");
        sb.append(this.hasMediaPlayer);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AudioContentTypeConfig(boolean z, boolean z2, boolean z3) {
        this.hasMic = z;
        this.hasScreenAudio = z2;
        this.hasMediaPlayer = z3;
    }
}
