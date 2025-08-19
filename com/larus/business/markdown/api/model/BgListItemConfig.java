package com.larus.business.markdown.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BgListItemConfig {
    public final int bgColor;
    public final int bgMargin;
    public final Float bgRadius;
    public final Integer leading;

    public final BgListItemConfig copy(int i, int i2, Float f, Integer num) {
        return new BgListItemConfig(i, i2, f, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BgListItemConfig)) {
            return false;
        }
        BgListItemConfig bgListItemConfig = (BgListItemConfig) obj;
        return this.bgColor == bgListItemConfig.bgColor && this.bgMargin == bgListItemConfig.bgMargin && Intrinsics.areEqual((Object) this.bgRadius, (Object) bgListItemConfig.bgRadius) && Intrinsics.areEqual(this.leading, bgListItemConfig.leading);
    }

    public int hashCode() {
        int i = ((this.bgColor * 31) + this.bgMargin) * 31;
        Float f = this.bgRadius;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.leading;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BgListItemConfig(bgColor=");
        sb.append(this.bgColor);
        sb.append(", bgMargin=");
        sb.append(this.bgMargin);
        sb.append(", bgRadius=");
        sb.append(this.bgRadius);
        sb.append(", leading=");
        sb.append(this.leading);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    public final int getBgMargin() {
        return this.bgMargin;
    }

    public final Float getBgRadius() {
        return this.bgRadius;
    }

    public final Integer getLeading() {
        return this.leading;
    }

    public BgListItemConfig(int i, int i2, Float f, Integer num) {
        this.bgColor = i;
        this.bgMargin = i2;
        this.bgRadius = f;
        this.leading = num;
    }
}
