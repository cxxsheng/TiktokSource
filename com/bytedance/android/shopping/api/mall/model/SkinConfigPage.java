package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SkinConfigPage {

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("bg_url")
    public final String bgUrl;

    public final SkinConfigPage copy(String str, String str2) {
        return new SkinConfigPage(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkinConfigPage)) {
            return false;
        }
        SkinConfigPage skinConfigPage = (SkinConfigPage) obj;
        return Intrinsics.areEqual(this.bgUrl, skinConfigPage.bgUrl) && Intrinsics.areEqual(this.bgColor, skinConfigPage.bgColor);
    }

    public int hashCode() {
        String str = this.bgUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bgColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinConfigPage(bgUrl=");
        sb.append(this.bgUrl);
        sb.append(", bgColor=");
        sb.append(this.bgColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBgUrl() {
        return this.bgUrl;
    }

    public SkinConfigPage() {
        this(null, null);
    }

    public SkinConfigPage(String str, String str2) {
        this.bgUrl = str;
        this.bgColor = str2;
    }
}
