package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes31.dex */
public class MediaPlayerConfig {
    public boolean autoPlay;
    public long callbackOnProgressInterval;
    public int playCount;
    public int startPos;
    public boolean syncProgressToRecordFrame;
    public AudioMixingType type;

    public MediaPlayerConfig() {
        this.type = AudioMixingType.AUDIO_MIXING_TYPE_PLAYOUT_AND_PUBLISH;
        this.playCount = 1;
        this.autoPlay = true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPlayerConfig{type='");
        sb.append(this.type);
        sb.append('\'');
        sb.append(", playCount='");
        sb.append(this.playCount);
        sb.append('\'');
        sb.append(", startPos='");
        sb.append(this.startPos);
        sb.append('\'');
        sb.append(", autoPlay='");
        sb.append(this.autoPlay);
        sb.append('\'');
        sb.append(", syncProgressToRecordFrame='");
        sb.append(this.syncProgressToRecordFrame);
        sb.append('\'');
        sb.append(", callbackOnProgressInterval='");
        sb.append(this.callbackOnProgressInterval);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MediaPlayerConfig(AudioMixingType audioMixingType, int i) {
        this(audioMixingType, i, 0, true, 0L, false);
    }

    public MediaPlayerConfig(AudioMixingType audioMixingType, int i, int i2, boolean z, long j, boolean z2) {
        this.type = audioMixingType;
        this.playCount = i;
        this.startPos = i2;
        this.autoPlay = z;
        this.syncProgressToRecordFrame = z2;
        this.callbackOnProgressInterval = j;
    }
}
