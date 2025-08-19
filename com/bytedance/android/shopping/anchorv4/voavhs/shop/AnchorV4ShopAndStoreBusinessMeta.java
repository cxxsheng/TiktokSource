package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ShopAndStoreBusinessMeta implements Serializable {

    @SerializedName("is_store")
    public final boolean isStore;

    @SerializedName("shop_author_id")
    public final String shopAuthorId;

    @SerializedName("shop_avatar_link")
    public final String shopAvatarLink;

    @SerializedName("shop_coupon_entrance_location")
    public final List<String> shopCouponEntranceLocation;

    @SerializedName("shop_coupon_type")
    public final List<Long> shopCouponType;

    @SerializedName("shop_coupon_url")
    public final List<String> shopCouponUrl;

    @SerializedName("shop_nav_link")
    public final String shopNavLink;

    @SerializedName("shop_portfolio_url")
    public final String shopPortfolioUrl;

    @SerializedName("shop_rank_list")
    public final String shopRankList;

    @SerializedName("shop_reputation_link")
    public final String shopReputationLink;

    public final AnchorV4ShopAndStoreBusinessMeta copy(String str, String str2, String str3, boolean z, String str4, List<String> list, List<Long> list2, List<String> list3, String str5, String str6) {
        return new AnchorV4ShopAndStoreBusinessMeta(str, str2, str3, z, str4, list, list2, list3, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ShopAndStoreBusinessMeta)) {
            return false;
        }
        AnchorV4ShopAndStoreBusinessMeta anchorV4ShopAndStoreBusinessMeta = (AnchorV4ShopAndStoreBusinessMeta) obj;
        return Intrinsics.areEqual(this.shopNavLink, anchorV4ShopAndStoreBusinessMeta.shopNavLink) && Intrinsics.areEqual(this.shopAvatarLink, anchorV4ShopAndStoreBusinessMeta.shopAvatarLink) && Intrinsics.areEqual(this.shopPortfolioUrl, anchorV4ShopAndStoreBusinessMeta.shopPortfolioUrl) && this.isStore == anchorV4ShopAndStoreBusinessMeta.isStore && Intrinsics.areEqual(this.shopAuthorId, anchorV4ShopAndStoreBusinessMeta.shopAuthorId) && Intrinsics.areEqual(this.shopCouponUrl, anchorV4ShopAndStoreBusinessMeta.shopCouponUrl) && Intrinsics.areEqual(this.shopCouponType, anchorV4ShopAndStoreBusinessMeta.shopCouponType) && Intrinsics.areEqual(this.shopCouponEntranceLocation, anchorV4ShopAndStoreBusinessMeta.shopCouponEntranceLocation) && Intrinsics.areEqual(this.shopRankList, anchorV4ShopAndStoreBusinessMeta.shopRankList) && Intrinsics.areEqual(this.shopReputationLink, anchorV4ShopAndStoreBusinessMeta.shopReputationLink);
    }

    public int hashCode() {
        String str = this.shopNavLink;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shopAvatarLink;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.shopPortfolioUrl;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isStore ? 1231 : 1237)) * 31;
        String str4 = this.shopAuthorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.shopCouponUrl;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<Long> list2 = this.shopCouponType;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.shopCouponEntranceLocation;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str5 = this.shopRankList;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.shopReputationLink;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ShopAndStoreBusinessMeta(shopNavLink=");
        sb.append(this.shopNavLink);
        sb.append(", shopAvatarLink=");
        sb.append(this.shopAvatarLink);
        sb.append(", shopPortfolioUrl=");
        sb.append(this.shopPortfolioUrl);
        sb.append(", isStore=");
        sb.append(this.isStore);
        sb.append(", shopAuthorId=");
        sb.append(this.shopAuthorId);
        sb.append(", shopCouponUrl=");
        sb.append(this.shopCouponUrl);
        sb.append(", shopCouponType=");
        sb.append(this.shopCouponType);
        sb.append(", shopCouponEntranceLocation=");
        sb.append(this.shopCouponEntranceLocation);
        sb.append(", shopRankList=");
        sb.append(this.shopRankList);
        sb.append(", shopReputationLink=");
        sb.append(this.shopReputationLink);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getShopAuthorId() {
        return this.shopAuthorId;
    }

    public final String getShopAvatarLink() {
        return this.shopAvatarLink;
    }

    public final List<String> getShopCouponEntranceLocation() {
        return this.shopCouponEntranceLocation;
    }

    public final List<Long> getShopCouponType() {
        return this.shopCouponType;
    }

    public final List<String> getShopCouponUrl() {
        return this.shopCouponUrl;
    }

    public final String getShopNavLink() {
        return this.shopNavLink;
    }

    public final String getShopPortfolioUrl() {
        return this.shopPortfolioUrl;
    }

    public final String getShopRankList() {
        return this.shopRankList;
    }

    public final String getShopReputationLink() {
        return this.shopReputationLink;
    }

    public final boolean isStore() {
        return this.isStore;
    }

    public AnchorV4ShopAndStoreBusinessMeta() {
        this(null, null, null, false, null, null, null, null, null, null);
    }

    public AnchorV4ShopAndStoreBusinessMeta(String str, String str2, String str3, boolean z, String str4, List<String> list, List<Long> list2, List<String> list3, String str5, String str6) {
        this.shopNavLink = str;
        this.shopAvatarLink = str2;
        this.shopPortfolioUrl = str3;
        this.isStore = z;
        this.shopAuthorId = str4;
        this.shopCouponUrl = list;
        this.shopCouponType = list2;
        this.shopCouponEntranceLocation = list3;
        this.shopRankList = str5;
        this.shopReputationLink = str6;
    }
}
