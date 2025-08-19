package com.ss.android.ugc.aweme.services.external.ui;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireConfig implements Serializable {
    public final String defaultTabId;

    public final InspireConfig copy(String str) {
        return new InspireConfig(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InspireConfig) && Intrinsics.areEqual(this.defaultTabId, ((InspireConfig) obj).defaultTabId);
    }

    public int hashCode() {
        String str = this.defaultTabId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspireConfig(defaultTabId=");
        sb.append(this.defaultTabId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDefaultTabId() {
        return this.defaultTabId;
    }

    public InspireConfig() {
        this(null);
    }

    public InspireConfig(String str) {
        this.defaultTabId = str;
    }
}
