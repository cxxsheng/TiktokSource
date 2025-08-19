package com.bytedance.ies.xbridge.base.runtime.depend;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BackPressConfig {
    public final Integer disableBackPress;

    public final BackPressConfig copy(Integer num) {
        return new BackPressConfig(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BackPressConfig) && Intrinsics.areEqual(this.disableBackPress, ((BackPressConfig) obj).disableBackPress);
    }

    public int hashCode() {
        Integer num = this.disableBackPress;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackPressConfig(disableBackPress=");
        sb.append(this.disableBackPress);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getDisableBackPress() {
        return this.disableBackPress;
    }

    public BackPressConfig() {
        this(null);
    }

    public BackPressConfig(Integer num) {
        this.disableBackPress = num;
    }
}
