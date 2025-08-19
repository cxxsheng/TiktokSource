package com.ss.android.ugc.aweme.miniapp.bdp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ProductInfo {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("img_url")
    public final String LIZJ;

    @SerializedName("introduction_list")
    public final List<Object> LIZLLL;

    @SerializedName("label_list")
    public final List<Object> LJ;

    @SerializedName("price")
    public final ProductPriceInfo LJFF;

    @SerializedName("action_text")
    public final String LJI;

    @SerializedName("isShow")
    public final boolean LJII;

    @SerializedName("jump_setting")
    public ProductJumpSetting LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductInfo)) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) obj;
        return Intrinsics.areEqual(this.LIZ, productInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, productInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, productInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, productInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, productInfo.LJ) && Intrinsics.areEqual(this.LJFF, productInfo.LJFF) && Intrinsics.areEqual(this.LJI, productInfo.LJI) && this.LJII == productInfo.LJII && Intrinsics.areEqual(this.LJIIIIZZ, productInfo.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Object> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Object> list2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ProductPriceInfo productPriceInfo = this.LJFF;
        int iHashCode6 = (iHashCode5 + (productPriceInfo == null ? 0 : productPriceInfo.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        ProductJumpSetting productJumpSetting = this.LJIIIIZZ;
        return iHashCode7 + (productJumpSetting != null ? productJumpSetting.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductInfo(productId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZJ);
        sb.append(", introductionList=");
        sb.append(this.LIZLLL);
        sb.append(", labelList=");
        sb.append(this.LJ);
        sb.append(", price=");
        sb.append(this.LJFF);
        sb.append(", actionText=");
        sb.append(this.LJI);
        sb.append(", isShow=");
        sb.append(this.LJII);
        sb.append(", jumpSetting=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public ProductInfo() {
        this(null, null, null, null, null, null, null, false, null);
    }

    public ProductInfo(String str, String str2, String str3, List<Object> list, List<Object> list2, ProductPriceInfo productPriceInfo, String str4, boolean z, ProductJumpSetting productJumpSetting) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = list;
        this.LJ = list2;
        this.LJFF = productPriceInfo;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = productJumpSetting;
    }
}
