package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomRightWidgetParam implements Serializable {

    @SerializedName("bottom_margin")
    public final Integer bottomMargin;

    public final BottomRightWidgetParam copy(Integer num) {
        return new BottomRightWidgetParam(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BottomRightWidgetParam) && Intrinsics.areEqual(this.bottomMargin, ((BottomRightWidgetParam) obj).bottomMargin);
    }

    public int hashCode() {
        Integer num = this.bottomMargin;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomRightWidgetParam(bottomMargin=");
        sb.append(this.bottomMargin);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBottomMargin() {
        return this.bottomMargin;
    }

    public BottomRightWidgetParam() {
        this(null);
    }

    public BottomRightWidgetParam(Integer num) {
        this.bottomMargin = num;
    }
}
