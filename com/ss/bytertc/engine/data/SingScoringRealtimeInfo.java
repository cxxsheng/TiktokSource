package com.ss.bytertc.engine.data;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class SingScoringRealtimeInfo {
    public int averageScore;
    public int currentPosition;
    public int sentenceIndex;
    public int sentenceScore;
    public int standardPitch;
    public int totalScore;
    public int userPitch;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingScoringRealtimeInfo{currentPosition='");
        sb.append(this.currentPosition);
        sb.append('\'');
        sb.append("userPitch='");
        sb.append(this.userPitch);
        sb.append('\'');
        sb.append("standardPitch='");
        sb.append(this.standardPitch);
        sb.append('\'');
        sb.append("sentenceIndex='");
        sb.append(this.sentenceIndex);
        sb.append('\'');
        sb.append("sentenceScore='");
        sb.append(this.sentenceScore);
        sb.append('\'');
        sb.append("totalScore='");
        sb.append(this.totalScore);
        sb.append('\'');
        sb.append("averageScore='");
        sb.append(this.averageScore);
        sb.append('\'');
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public static SingScoringRealtimeInfo create(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        return new SingScoringRealtimeInfo(i, i2, i3, i4, i5, i6, i7);
    }

    public SingScoringRealtimeInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.currentPosition = i;
        this.userPitch = i2;
        this.standardPitch = i3;
        this.sentenceIndex = i4;
        this.sentenceScore = i5;
        this.totalScore = i6;
        this.averageScore = i7;
    }
}
