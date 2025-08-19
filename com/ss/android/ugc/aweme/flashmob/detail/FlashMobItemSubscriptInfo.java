package com.ss.android.ugc.aweme.flashmob.detail;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FlashMobItemSubscriptInfo {

    @SerializedName("height")
    public int height;

    @SerializedName("icon")
    public String icon;

    @SerializedName("width")
    public int width;

    public final FlashMobItemSubscriptInfo copy(String str, int i, int i2) {
        return new FlashMobItemSubscriptInfo(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashMobItemSubscriptInfo)) {
            return false;
        }
        FlashMobItemSubscriptInfo flashMobItemSubscriptInfo = (FlashMobItemSubscriptInfo) obj;
        return Intrinsics.areEqual(this.icon, flashMobItemSubscriptInfo.icon) && this.height == flashMobItemSubscriptInfo.height && this.width == flashMobItemSubscriptInfo.width;
    }

    public int hashCode() {
        String str = this.icon;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.height) * 31) + this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashMobItemSubscriptInfo(icon=");
        sb.append(this.icon);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final int getWidth() {
        return this.width;
    }

    public FlashMobItemSubscriptInfo() {
        this(null, 0, 0);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public FlashMobItemSubscriptInfo(String str, int i, int i2) {
        this.icon = str;
        this.height = i;
        this.width = i2;
    }
}
