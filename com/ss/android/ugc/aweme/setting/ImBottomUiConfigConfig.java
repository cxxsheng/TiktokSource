package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImBottomUiConfigConfig {

    @SerializedName("has_nav_bottom_size")
    public final Integer hasNavBottomSize;

    @SerializedName("no_nav_bottom_size")
    public final Integer noNavBottomSize;

    public final ImBottomUiConfigConfig copy(Integer num, Integer num2) {
        return new ImBottomUiConfigConfig(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImBottomUiConfigConfig)) {
            return false;
        }
        ImBottomUiConfigConfig imBottomUiConfigConfig = (ImBottomUiConfigConfig) obj;
        return Intrinsics.areEqual(this.hasNavBottomSize, imBottomUiConfigConfig.hasNavBottomSize) && Intrinsics.areEqual(this.noNavBottomSize, imBottomUiConfigConfig.noNavBottomSize);
    }

    public int hashCode() {
        Integer num = this.hasNavBottomSize;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.noNavBottomSize;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImBottomUiConfigConfig(hasNavBottomSize=");
        sb.append(this.hasNavBottomSize);
        sb.append(", noNavBottomSize=");
        sb.append(this.noNavBottomSize);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getHasNavBottomSize() {
        return this.hasNavBottomSize;
    }

    public final Integer getNoNavBottomSize() {
        return this.noNavBottomSize;
    }

    public ImBottomUiConfigConfig() {
        this(10, 4);
    }

    public ImBottomUiConfigConfig(Integer num, Integer num2) {
        this.hasNavBottomSize = num;
        this.noNavBottomSize = num2;
    }
}
