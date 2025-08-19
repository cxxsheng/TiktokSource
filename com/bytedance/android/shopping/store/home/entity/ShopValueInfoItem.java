package com.bytedance.android.shopping.store.home.entity;

import X.C320250CaC;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShopValueInfoItem implements Serializable {
    public static final C320250CaC Companion = new Object() { // from class: X.0CaC
    };
    public static final long serialVersionUID = 2;

    @SerializedName("desc")
    public String desc;

    @SerializedName("icon")
    public ECUrlModel icon;

    @SerializedName("number_text")
    public String numberText;

    @SerializedName("unit")
    public String suffix;

    @SerializedName("url")
    public String url;

    public final ShopValueInfoItem copy(String str, String str2, String str3, ECUrlModel eCUrlModel, String str4) {
        return new ShopValueInfoItem(str, str2, str3, eCUrlModel, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopValueInfoItem)) {
            return false;
        }
        ShopValueInfoItem shopValueInfoItem = (ShopValueInfoItem) obj;
        return Intrinsics.areEqual(this.numberText, shopValueInfoItem.numberText) && Intrinsics.areEqual(this.suffix, shopValueInfoItem.suffix) && Intrinsics.areEqual(this.desc, shopValueInfoItem.desc) && Intrinsics.areEqual(this.icon, shopValueInfoItem.icon) && Intrinsics.areEqual(this.url, shopValueInfoItem.url);
    }

    public int hashCode() {
        String str = this.numberText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.suffix;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode4 = (iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str4 = this.url;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopValueInfoItem(numberText=");
        sb.append(this.numberText);
        sb.append(", suffix=");
        sb.append(this.suffix);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getNumberText() {
        return this.numberText;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final String getUrl() {
        return this.url;
    }

    public ShopValueInfoItem() {
        this(null, null, null, null, null);
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setNumberText(String str) {
        this.numberText = str;
    }

    public final void setSuffix(String str) {
        this.suffix = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public ShopValueInfoItem(String str, String str2, String str3, ECUrlModel eCUrlModel, String str4) {
        this.numberText = str;
        this.suffix = str2;
        this.desc = str3;
        this.icon = eCUrlModel;
        this.url = str4;
    }
}
