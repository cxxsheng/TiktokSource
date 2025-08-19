package com.ss.android.ugc.aweme.services.video;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes10.dex */
public class VEVolumeChangeOp {
    public final int mType;
    public final int mVoiceType;
    public final float mVolume;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEVolumeChangeOp{mType=");
        sb.append(this.mType);
        sb.append(", mVolume=");
        sb.append(this.mVolume);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static VEVolumeChangeOp ofMusic(float f) {
        return new VEVolumeChangeOp(1, f);
    }

    public static VEVolumeChangeOp ofVoice(float f) {
        return new VEVolumeChangeOp(0, f);
    }

    public VEVolumeChangeOp(int i, float f) {
        this.mType = i;
        this.mVolume = f;
    }

    public VEVolumeChangeOp(int i, float f, int i2, int i3, int i4) {
        this.mType = i;
        this.mVolume = f;
        this.mVoiceType = i4;
    }
}
