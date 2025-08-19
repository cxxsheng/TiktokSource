package com.bytedance.locallife.poi.newdetail.component.feed.coi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CoiStyles implements Serializable {

    @SerializedName("coi_item_styles")
    public final List<CoiDoubleUICell> styles;

    public final CoiStyles copy(List<CoiDoubleUICell> list) {
        return new CoiStyles(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CoiStyles) && Intrinsics.areEqual(this.styles, ((CoiStyles) obj).styles);
    }

    public int hashCode() {
        List<CoiDoubleUICell> list = this.styles;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoiStyles(styles=");
        sb.append(this.styles);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CoiDoubleUICell> getStyles() {
        return this.styles;
    }

    public CoiStyles() {
        this(null);
    }

    public CoiStyles(List<CoiDoubleUICell> list) {
        this.styles = list;
    }
}
