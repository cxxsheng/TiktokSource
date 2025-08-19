package com.bytedance.android.shopping.anchorv3.repository.dto;

import X.C01MQ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PromotionPageStyleDTO implements Serializable {
    public static final C01MQ Companion = new Object() { // from class: X.01MQ
    };

    @SerializedName("comment_page_tag_max")
    public final int commentPageTagMax;

    @SerializedName("confirm_order_style")
    public final int confirmOrderStyle;

    @SerializedName("confirm_order_short_url")
    public final List<Object> confirmOrderUrl;

    @SerializedName("detail_page_stats_show")
    public final boolean detailPageStatsShow;

    @SerializedName("detail_page_tag_max")
    public final int detailPageTagMax;

    @SerializedName("detail_page_tag_show")
    public final boolean detailPageTagShow;

    public final PromotionPageStyleDTO copy(boolean z, boolean z2, int i, int i2, int i3, List<Object> list) {
        return new PromotionPageStyleDTO(z, z2, i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionPageStyleDTO)) {
            return false;
        }
        PromotionPageStyleDTO promotionPageStyleDTO = (PromotionPageStyleDTO) obj;
        return this.detailPageTagShow == promotionPageStyleDTO.detailPageTagShow && this.detailPageStatsShow == promotionPageStyleDTO.detailPageStatsShow && this.detailPageTagMax == promotionPageStyleDTO.detailPageTagMax && this.commentPageTagMax == promotionPageStyleDTO.commentPageTagMax && this.confirmOrderStyle == promotionPageStyleDTO.confirmOrderStyle && Intrinsics.areEqual(this.confirmOrderUrl, promotionPageStyleDTO.confirmOrderUrl);
    }

    public int hashCode() {
        int i = (((((((((this.detailPageTagShow ? 1231 : 1237) * 31) + (this.detailPageStatsShow ? 1231 : 1237)) * 31) + this.detailPageTagMax) * 31) + this.commentPageTagMax) * 31) + this.confirmOrderStyle) * 31;
        List<Object> list = this.confirmOrderUrl;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionPageStyleDTO(detailPageTagShow=");
        sb.append(this.detailPageTagShow);
        sb.append(", detailPageStatsShow=");
        sb.append(this.detailPageStatsShow);
        sb.append(", detailPageTagMax=");
        sb.append(this.detailPageTagMax);
        sb.append(", commentPageTagMax=");
        sb.append(this.commentPageTagMax);
        sb.append(", confirmOrderStyle=");
        sb.append(this.confirmOrderStyle);
        sb.append(", confirmOrderUrl=");
        sb.append(this.confirmOrderUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCommentPageTagMax() {
        return this.commentPageTagMax;
    }

    public final int getConfirmOrderStyle() {
        return this.confirmOrderStyle;
    }

    public final List<Object> getConfirmOrderUrl() {
        return this.confirmOrderUrl;
    }

    public final boolean getDetailPageStatsShow() {
        return this.detailPageStatsShow;
    }

    public final int getDetailPageTagMax() {
        return this.detailPageTagMax;
    }

    public final boolean getDetailPageTagShow() {
        return this.detailPageTagShow;
    }

    public PromotionPageStyleDTO() {
        this(false, true, 3, 0, 0, null);
    }

    public PromotionPageStyleDTO(boolean z, boolean z2, int i, int i2, int i3, List<Object> list) {
        this.detailPageTagShow = z;
        this.detailPageStatsShow = z2;
        this.detailPageTagMax = i;
        this.commentPageTagMax = i2;
        this.confirmOrderStyle = i3;
        this.confirmOrderUrl = list;
    }
}
