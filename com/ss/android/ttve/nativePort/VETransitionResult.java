package com.ss.android.ttve.nativePort;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class VETransitionResult {
    public int duration;
    public int transitionsType;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitionResult{transitionsType=");
        sb.append(this.transitionsType);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
