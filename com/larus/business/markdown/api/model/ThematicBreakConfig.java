package com.larus.business.markdown.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ThematicBreakConfig {
    public final Integer bgColor;
    public final Integer height;

    public final ThematicBreakConfig copy(Integer num, Integer num2) {
        return new ThematicBreakConfig(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThematicBreakConfig)) {
            return false;
        }
        ThematicBreakConfig thematicBreakConfig = (ThematicBreakConfig) obj;
        return Intrinsics.areEqual(this.height, thematicBreakConfig.height) && Intrinsics.areEqual(this.bgColor, thematicBreakConfig.bgColor);
    }

    public int hashCode() {
        Integer num = this.height;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.bgColor;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThematicBreakConfig(height=");
        sb.append(this.height);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBgColor() {
        return this.bgColor;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public ThematicBreakConfig() {
        this(null, null);
    }

    public ThematicBreakConfig(Integer num, Integer num2) {
        this.height = num;
        this.bgColor = num2;
    }
}
