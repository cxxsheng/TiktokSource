package com.ss.android.ugc.aweme.freeflowcard.data.entity;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes30.dex */
public class AppStartMode implements Serializable {
    public int id;
    public int mode;
    public long time;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppStartMode{id=");
        sb.append(this.id);
        sb.append(", time=");
        sb.append(this.time);
        sb.append(", mode=");
        sb.append(this.mode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
