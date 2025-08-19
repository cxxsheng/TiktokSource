package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ProductRecommendInfo implements Serializable {

    @SerializedName("comment_info")
    public CommentInfo commentInfo;

    @SerializedName("common_info")
    public CommonInfo commonInfo;

    @SerializedName("compare_price_info")
    public ShopInfo comparePriceInfo;

    @SerializedName("double_common_info")
    public DoubleCommonInfo doubleCommonInfos;

    @SerializedName("icon_recommend_area")
    public IconRecommendendArea iconRecommendendArea;

    @SerializedName("is_recommend_kol")
    public String isRecommendKol;

    @SerializedName("kol_info")
    public KOLInfo kolInfo;

    @SerializedName("leaderboard")
    public LeaderBoard leaderBoard;

    @SerializedName("shop_info")
    public ShopInfo shopInfo;

    @SerializedName("user_info")
    public UserInfo userInfo;

    public final CommentInfo getCommentInfo() {
        return this.commentInfo;
    }

    public final CommonInfo getCommonInfo() {
        return this.commonInfo;
    }

    public final ShopInfo getComparePriceInfo() {
        return this.comparePriceInfo;
    }

    public final DoubleCommonInfo getDoubleCommonInfos() {
        return this.doubleCommonInfos;
    }

    public final IconRecommendendArea getIconRecommendendArea() {
        return this.iconRecommendendArea;
    }

    public final KOLInfo getKolInfo() {
        return this.kolInfo;
    }

    public final LeaderBoard getLeaderBoard() {
        return this.leaderBoard;
    }

    public final ShopInfo getShopInfo() {
        return this.shopInfo;
    }

    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public final String isRecommendKol() {
        return this.isRecommendKol;
    }

    public final void setCommentInfo(CommentInfo commentInfo) {
        this.commentInfo = commentInfo;
    }

    public final void setCommonInfo(CommonInfo commonInfo) {
        this.commonInfo = commonInfo;
    }

    public final void setComparePriceInfo(ShopInfo shopInfo) {
        this.comparePriceInfo = shopInfo;
    }

    public final void setDoubleCommonInfos(DoubleCommonInfo doubleCommonInfo) {
        this.doubleCommonInfos = doubleCommonInfo;
    }

    public final void setIconRecommendendArea(IconRecommendendArea iconRecommendendArea) {
        this.iconRecommendendArea = iconRecommendendArea;
    }

    public final void setKolInfo(KOLInfo kOLInfo) {
        this.kolInfo = kOLInfo;
    }

    public final void setLeaderBoard(LeaderBoard leaderBoard) {
        this.leaderBoard = leaderBoard;
    }

    public final void setRecommendKol(String str) {
        this.isRecommendKol = str;
    }

    public final void setShopInfo(ShopInfo shopInfo) {
        this.shopInfo = shopInfo;
    }

    public final void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }
}
