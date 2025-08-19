package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ClassifyTabData implements Serializable {
    public final List<Tab> tabs;

    public final ClassifyTabData copy(List<Tab> list) {
        return new ClassifyTabData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ClassifyTabData) && Intrinsics.areEqual(this.tabs, ((ClassifyTabData) obj).tabs);
    }

    public int hashCode() {
        List<Tab> list = this.tabs;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClassifyTabData(tabs=");
        sb.append(this.tabs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Tab> getTabs() {
        return this.tabs;
    }

    public ClassifyTabData() {
        this(null);
    }

    public ClassifyTabData(List<Tab> list) {
        this.tabs = list;
    }
}
