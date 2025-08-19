package com.bytedance.android.shopping.anchorv3.repository.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LubanParam implements Serializable {

    @SerializedName("luban_order_style")
    public final String lubanStyle;

    @SerializedName("page_id")
    public String pageId;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("qianchuan_ab")
    public final String qianchuanAB;

    public final LubanParam copy(String productId, String pageId, String str, String str2) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        return new LubanParam(productId, pageId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LubanParam)) {
            return false;
        }
        LubanParam lubanParam = (LubanParam) obj;
        return Intrinsics.areEqual(this.productId, lubanParam.productId) && Intrinsics.areEqual(this.pageId, lubanParam.pageId) && Intrinsics.areEqual(this.lubanStyle, lubanParam.lubanStyle) && Intrinsics.areEqual(this.qianchuanAB, lubanParam.qianchuanAB);
    }

    public int hashCode() {
        int iHashCode = ((this.productId.hashCode() * 31) + this.pageId.hashCode()) * 31;
        String str = this.lubanStyle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.qianchuanAB;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LubanParam(productId=");
        sb.append(this.productId);
        sb.append(", pageId=");
        sb.append(this.pageId);
        sb.append(", lubanStyle=");
        sb.append(this.lubanStyle);
        sb.append(", qianchuanAB=");
        sb.append(this.qianchuanAB);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLubanStyle() {
        return this.lubanStyle;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getQianchuanAB() {
        return this.qianchuanAB;
    }

    public LubanParam() {
        this("", "", null, null);
    }

    public final void setPageId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageId = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productId = str;
    }

    public LubanParam(String productId, String pageId, String str, String str2) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.productId = productId;
        this.pageId = pageId;
        this.lubanStyle = str;
        this.qianchuanAB = str2;
    }
}
