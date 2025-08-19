package com.ss.android.ugc.aweme.miniapp.bdp.api;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp.bdp.model.ProductInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class GetPresetCardResponse {

    @SerializedName("has_set")
    public final boolean LIZ;

    @SerializedName("image")
    public final ImageModel LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("image_cache")
    public final ImageModel LIZLLL;

    @SerializedName("title_cache")
    public final String LJ;

    @SerializedName("is_product")
    public final boolean LJFF;

    @SerializedName("product_info")
    public final ProductInfo LJI;

    @SerializedName("is_show")
    public final boolean LJII;

    @SerializedName("un_compliance_toast")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetPresetCardResponse)) {
            return false;
        }
        GetPresetCardResponse getPresetCardResponse = (GetPresetCardResponse) obj;
        return this.LIZ == getPresetCardResponse.LIZ && Intrinsics.areEqual(this.LIZIZ, getPresetCardResponse.LIZIZ) && Intrinsics.areEqual(this.LIZJ, getPresetCardResponse.LIZJ) && Intrinsics.areEqual(this.LIZLLL, getPresetCardResponse.LIZLLL) && Intrinsics.areEqual(this.LJ, getPresetCardResponse.LJ) && this.LJFF == getPresetCardResponse.LJFF && Intrinsics.areEqual(this.LJI, getPresetCardResponse.LJI) && this.LJII == getPresetCardResponse.LJII && Intrinsics.areEqual(this.LJIIIIZZ, getPresetCardResponse.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ImageModel imageModel = this.LIZIZ;
        int iHashCode = (i + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ImageModel imageModel2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        ProductInfo productInfo = this.LJI;
        int iHashCode5 = (((iHashCode4 + (productInfo == null ? 0 : productInfo.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetPresetCardResponse(hasSet=");
        sb.append(this.LIZ);
        sb.append(", image=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", cacheImage=");
        sb.append(this.LIZLLL);
        sb.append(", cacheTitle=");
        sb.append(this.LJ);
        sb.append(", isProduct=");
        sb.append(this.LJFF);
        sb.append(", productInfo=");
        sb.append(this.LJI);
        sb.append(", isShow=");
        sb.append(this.LJII);
        sb.append(", errorToast=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final ProductInfo LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public GetPresetCardResponse() {
        this(false, null, null, null, null, false, null, false, null);
    }

    public GetPresetCardResponse(boolean z, ImageModel imageModel, String str, ImageModel imageModel2, String str2, boolean z2, ProductInfo productInfo, boolean z3, String str3) {
        this.LIZ = z;
        this.LIZIZ = imageModel;
        this.LIZJ = str;
        this.LIZLLL = imageModel2;
        this.LJ = str2;
        this.LJFF = z2;
        this.LJI = productInfo;
        this.LJII = z3;
        this.LJIIIIZZ = str3;
    }
}
