package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LayoutConfig {

    @SerializedName("mode")
    public final Integer mode;

    @SerializedName("value")
    public final Integer value;

    public final LayoutConfig copy(Integer num, Integer num2) {
        return new LayoutConfig(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LayoutConfig)) {
            return false;
        }
        LayoutConfig layoutConfig = (LayoutConfig) obj;
        return Intrinsics.areEqual(this.mode, layoutConfig.mode) && Intrinsics.areEqual(this.value, layoutConfig.value);
    }

    public int hashCode() {
        Integer num = this.mode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.value;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayoutConfig(mode=");
        sb.append(this.mode);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getMode() {
        return this.mode;
    }

    public final Integer getValue() {
        return this.value;
    }

    public LayoutConfig() {
        this(null, null);
    }

    public LayoutConfig(Integer num, Integer num2) {
        this.mode = num;
        this.value = num2;
    }
}
