package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BackgroundInfo {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("bg_url")
    public final String bgUrl;

    public final BackgroundInfo copy(String str, String str2) {
        return new BackgroundInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackgroundInfo)) {
            return false;
        }
        BackgroundInfo backgroundInfo = (BackgroundInfo) obj;
        return Intrinsics.areEqual(this.bgColor, backgroundInfo.bgColor) && Intrinsics.areEqual(this.bgUrl, backgroundInfo.bgUrl);
    }

    public int hashCode() {
        String str = this.bgColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundInfo(bgColor=");
        sb.append(this.bgColor);
        sb.append(", bgUrl=");
        sb.append(this.bgUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBgUrl() {
        return this.bgUrl;
    }

    public BackgroundInfo() {
        this(null, null);
    }

    public BackgroundInfo(String str, String str2) {
        this.bgColor = str;
        this.bgUrl = str2;
    }
}
