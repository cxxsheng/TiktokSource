package com.bytedance.android.shopping.anchorv4.bottom;

import X.C337620D5h;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class LikeMeta implements Serializable {
    public String commissionInfo;

    @SerializedName("cost_price")
    public final long costPrice;

    @SerializedName("is_liked")
    public boolean isLike;
    public String productId;

    @SerializedName("real_price")
    public final long realPrice;

    public final LikeMeta copy(String str, String str2, long j, long j2, boolean z) {
        return new LikeMeta(str, str2, j, j2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LikeMeta)) {
            return false;
        }
        LikeMeta likeMeta = (LikeMeta) obj;
        return Intrinsics.areEqual(this.productId, likeMeta.productId) && Intrinsics.areEqual(this.commissionInfo, likeMeta.commissionInfo) && this.realPrice == likeMeta.realPrice && this.costPrice == likeMeta.costPrice && this.isLike == likeMeta.isLike;
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.commissionInfo;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.realPrice;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.costPrice;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.isLike ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeMeta(productId=");
        sb.append(this.productId);
        sb.append(", commissionInfo=");
        sb.append(this.commissionInfo);
        sb.append(", realPrice=");
        sb.append(this.realPrice);
        sb.append(", costPrice=");
        sb.append(this.costPrice);
        sb.append(", isLike=");
        sb.append(this.isLike);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCommissionInfo() {
        return this.commissionInfo;
    }

    public final long getCostPrice() {
        return this.costPrice;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final long getRealPrice() {
        return this.realPrice;
    }

    public final boolean isLike() {
        return this.isLike;
    }

    public LikeMeta() {
        this(null, "{}", 0L, 0L, false);
    }

    public final void setCommissionInfo(String str) {
        this.commissionInfo = str;
    }

    public final void setLike(boolean z) {
        this.isLike = z;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final LikeMeta fillLikeMeta(CommonMeta commonMeta) throws JSONException {
        String productId;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        String creativeId = null;
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        } else {
            productId = null;
        }
        this.productId = productId;
        JSONObject jSONObject = new JSONObject(this.commissionInfo);
        if (commonMeta != null && (entranceInfo = commonMeta.getEntranceInfo()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(entranceInfo)) != null) {
            jSONObject.put("ecom_scene_id", jSONObjectLJIJI.optString("ecom_scene_id"));
            jSONObject.put("promotion_id", jSONObjectLJIJI.optString("promotion_id"));
            jSONObject.put("author_id", jSONObjectLJIJI.optString("anchor_id"));
            jSONObject.put("room_id", jSONObjectLJIJI.optString("room_id"));
            jSONObject.put("media_id", jSONObjectLJIJI.optString("group_id"));
            ECAdLogExtra adLogExtra = commonMeta.getAdLogExtra();
            if (adLogExtra != null) {
                creativeId = adLogExtra.getCreativeId();
            }
            jSONObject.put("creative_id", creativeId);
            String secAuthorId = commonMeta.getSecAuthorId();
            if (secAuthorId == null) {
                secAuthorId = "";
            }
            jSONObject.put("sec_author_id", secAuthorId);
        }
        this.commissionInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        return this;
    }

    public LikeMeta(String str, String str2, long j, long j2, boolean z) {
        this.productId = str;
        this.commissionInfo = str2;
        this.realPrice = j;
        this.costPrice = j2;
        this.isLike = z;
    }
}
