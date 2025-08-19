package com.ss.android.ugc.aweme.commerce.sdk.feedcard.product.net;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes18.dex */
public final class ECProductCard {

    @SerializedName("card_url")
    public final String cardUrl;

    @SerializedName("comment_list")
    public final List<CommentInfo> commentList;

    @SerializedName("good_comment_num")
    public final int goodCommentNum;

    @SerializedName("icon_list")
    public final List<String> iconList;

    @SerializedName("img_url")
    public final ImageUrl imgUrl;

    @SerializedName("price")
    public final long price;

    @SerializedName("prod_id")
    public final String prodId;

    public final String getCardUrl() {
        return this.cardUrl;
    }

    public final List<CommentInfo> getCommentList() {
        return this.commentList;
    }

    public final int getGoodCommentNum() {
        return this.goodCommentNum;
    }

    public final List<String> getIconList() {
        return this.iconList;
    }

    public final ImageUrl getImgUrl() {
        return this.imgUrl;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getProdId() {
        return this.prodId;
    }
}
