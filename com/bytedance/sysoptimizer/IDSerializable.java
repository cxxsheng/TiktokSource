package com.bytedance.sysoptimizer;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes.dex */
public class IDSerializable implements Serializable {
    public String id;
    public int valType;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IDSerializable{id='");
        sb.append(this.id);
        sb.append('\'');
        sb.append(", valType=");
        sb.append(this.valType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public IDSerializable(String str, int i) {
        this.id = str;
        this.valType = i;
    }
}
