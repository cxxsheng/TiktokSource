package com.ss.android.ugc.aweme.poi.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CouponDesc implements Serializable {

    @SerializedName("action_schema")
    public final String actionSchema;

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("first_text")
    public final String prefixText;

    @SerializedName("second_text")
    public final String suffixText;

    public final CouponDesc copy(String str, String str2, UrlModel urlModel, String str3) {
        return new CouponDesc(str, str2, urlModel, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponDesc)) {
            return false;
        }
        CouponDesc couponDesc = (CouponDesc) obj;
        return Intrinsics.areEqual(this.prefixText, couponDesc.prefixText) && Intrinsics.areEqual(this.suffixText, couponDesc.suffixText) && Intrinsics.areEqual(this.iconUrl, couponDesc.iconUrl) && Intrinsics.areEqual(this.actionSchema, couponDesc.actionSchema);
    }

    public int hashCode() {
        String str = this.prefixText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.suffixText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.iconUrl;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.actionSchema;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponDesc(prefixText=");
        sb.append(this.prefixText);
        sb.append(", suffixText=");
        sb.append(this.suffixText);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", actionSchema=");
        sb.append(this.actionSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionSchema() {
        return this.actionSchema;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getPrefixText() {
        return this.prefixText;
    }

    public final String getSuffixText() {
        return this.suffixText;
    }

    public CouponDesc() {
        this(null, null, null, null);
    }

    public CouponDesc(String str, String str2, UrlModel urlModel, String str3) {
        this.prefixText = str;
        this.suffixText = str2;
        this.iconUrl = urlModel;
        this.actionSchema = str3;
    }
}
