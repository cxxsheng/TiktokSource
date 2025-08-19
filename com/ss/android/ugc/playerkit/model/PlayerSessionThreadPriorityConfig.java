package com.ss.android.ugc.playerkit.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class PlayerSessionThreadPriorityConfig {
    public int prepareStory;
    public int preprepareStory;
    public int recycleStory;
    public int releaseStory;

    public PlayerSessionThreadPriorityConfig() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerSessionThreadPriorityConfig{preprepareStory=");
        sb.append(this.preprepareStory);
        sb.append(", prepareStory=");
        sb.append(this.prepareStory);
        sb.append(", recycleStory=");
        sb.append(this.recycleStory);
        sb.append(", releaseStory=");
        sb.append(this.releaseStory);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public PlayerSessionThreadPriorityConfig(int i, int i2, int i3, int i4) {
        this.preprepareStory = i;
        this.prepareStory = i2;
        this.recycleStory = i3;
        this.releaseStory = i4;
    }
}
