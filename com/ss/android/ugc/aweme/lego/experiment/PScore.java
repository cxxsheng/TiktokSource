package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class PScore {
    public int max = 100;
    public int min;
    public int type;

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public final int getType() {
        return this.type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PScore{type=");
        sb.append(this.type);
        sb.append(", min=");
        sb.append(this.min);
        sb.append(", max=");
        sb.append(this.max);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setMax(int i) {
        this.max = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
