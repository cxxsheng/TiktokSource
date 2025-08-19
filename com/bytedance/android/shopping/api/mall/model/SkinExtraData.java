package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SkinExtraData {

    @SerializedName("is_dark_mode")
    public final Boolean isDarkMode;

    public final SkinExtraData copy(Boolean bool) {
        return new SkinExtraData(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SkinExtraData) && Intrinsics.areEqual(this.isDarkMode, ((SkinExtraData) obj).isDarkMode);
    }

    public int hashCode() {
        Boolean bool = this.isDarkMode;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinExtraData(isDarkMode=");
        sb.append(this.isDarkMode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean isDarkMode() {
        return this.isDarkMode;
    }

    public SkinExtraData() {
        this(null);
    }

    public SkinExtraData(Boolean bool) {
        this.isDarkMode = bool;
    }
}
