package com.bytedance.android.shopping.commentv3.data.interfaces;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes38.dex */
public final class CommentResponse implements Serializable {

    @SerializedName("comment_title")
    public String commentTitle;

    @SerializedName("comments")
    public List<PromotionProductCommentDTO> comments;

    @SerializedName("global")
    public Map<String, ? extends Object> global;

    @SerializedName("components")
    public CommentGroupList groups;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("product_name")
    public String productName;

    @SerializedName("sku_info")
    public List<PromotionProductSkuStruct> skuInfo;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("toast_data")
    public ToastData toastData;

    public final String getCommentTitle() {
        return this.commentTitle;
    }

    public final List<PromotionProductCommentDTO> getComments() {
        return this.comments;
    }

    public final Map<String, Object> getGlobal() {
        return this.global;
    }

    public final CommentGroupList getGroups() {
        return this.groups;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final List<PromotionProductSkuStruct> getSkuInfo() {
        return this.skuInfo;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final ToastData getToastData() {
        return this.toastData;
    }

    public final void setCommentTitle(String str) {
        this.commentTitle = str;
    }

    public final void setComments(List<PromotionProductCommentDTO> list) {
        this.comments = list;
    }

    public final void setGlobal(Map<String, ? extends Object> map) {
        this.global = map;
    }

    public final void setGroups(CommentGroupList commentGroupList) {
        this.groups = commentGroupList;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final void setSkuInfo(List<PromotionProductSkuStruct> list) {
        this.skuInfo = list;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setToastData(ToastData toastData) {
        this.toastData = toastData;
    }
}
