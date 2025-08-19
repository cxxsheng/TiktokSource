package com.bytedance.locallife.dito.common.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DitoToolbarStyle implements Serializable {
    public final String backgroundColor;
    public final List<Float> radius;

    public final DitoToolbarStyle copy(String str, List<Float> list) {
        return new DitoToolbarStyle(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoToolbarStyle)) {
            return false;
        }
        DitoToolbarStyle ditoToolbarStyle = (DitoToolbarStyle) obj;
        return Intrinsics.areEqual(this.backgroundColor, ditoToolbarStyle.backgroundColor) && Intrinsics.areEqual(this.radius, ditoToolbarStyle.radius);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Float> list = this.radius;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoToolbarStyle(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", radius=");
        sb.append(this.radius);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<Float> getRadius() {
        return this.radius;
    }

    public DitoToolbarStyle() {
        this(null, null);
    }

    public DitoToolbarStyle(String str, List<Float> list) {
        this.backgroundColor = str;
        this.radius = list;
    }
}
