package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes14.dex */
public class ClearArgs {
    public final String[] LIZ = new String[0];

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClearArgs{excludeIds=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
