package com.ss.bytertc.engine.live;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class MixedStreamAudioEffectConfig {
    public String mAudioEffectType = "";

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixedStreamAudioEffectConfig:{audioEffectType='");
        sb.append(this.mAudioEffectType);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }
}
