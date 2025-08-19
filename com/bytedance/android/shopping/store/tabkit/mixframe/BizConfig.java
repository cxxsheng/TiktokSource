package com.bytedance.android.shopping.store.tabkit.mixframe;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class BizConfig implements Serializable {

    @SerializedName("no_more_text")
    public String NoMoreText;

    @SerializedName("can_refresh")
    public boolean canRefresh;

    public final BizConfig copy(boolean z, String str) {
        return new BizConfig(z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BizConfig)) {
            return false;
        }
        BizConfig bizConfig = (BizConfig) obj;
        return this.canRefresh == bizConfig.canRefresh && Intrinsics.areEqual(this.NoMoreText, bizConfig.NoMoreText);
    }

    public int hashCode() {
        int i = (this.canRefresh ? 1231 : 1237) * 31;
        String str = this.NoMoreText;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizConfig(canRefresh=");
        sb.append(this.canRefresh);
        sb.append(", NoMoreText=");
        sb.append(this.NoMoreText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getCanRefresh() {
        return this.canRefresh;
    }

    public final String getNoMoreText() {
        return this.NoMoreText;
    }

    public BizConfig() {
        this(false, "没有更多了～");
    }

    public final void setCanRefresh(boolean z) {
        this.canRefresh = z;
    }

    public final void setNoMoreText(String str) {
        this.NoMoreText = str;
    }

    public BizConfig(boolean z, String str) {
        this.canRefresh = z;
        this.NoMoreText = str;
    }
}
