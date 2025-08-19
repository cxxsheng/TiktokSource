package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes31.dex */
public class AudioEffectPlayerConfig {
    public int pitch;
    public int playCount;
    public int startPos;
    public AudioMixingType type;

    public AudioEffectPlayerConfig() {
        this.type = AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT_AND_PUBLISH;
        this.playCount = 1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioEffectPlayerConfig{type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", playCount='");
        sb.append(this.playCount);
        sb.append('\'');
        sb.append(", startPos='");
        sb.append(this.startPos);
        sb.append('\'');
        sb.append(", pitch='");
        sb.append(this.pitch);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AudioEffectPlayerConfig(AudioMixingType audioMixingType, int i, int i2, int i3) {
        this.type = audioMixingType;
        this.playCount = i;
        this.startPos = i2;
        this.pitch = i3;
    }
}
