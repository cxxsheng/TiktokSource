package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AppointmentMeta implements Serializable {
    public String authorId;

    @SerializedName("is_appointment")
    public final boolean isAppointment;
    public String itemId;
    public String metaParam;
    public String productId;
    public String promotionId;
    public String secAuthorId;

    public final AppointmentMeta copy(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        return new AppointmentMeta(z, str, str2, str3, str4, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppointmentMeta)) {
            return false;
        }
        AppointmentMeta appointmentMeta = (AppointmentMeta) obj;
        return this.isAppointment == appointmentMeta.isAppointment && Intrinsics.areEqual(this.promotionId, appointmentMeta.promotionId) && Intrinsics.areEqual(this.productId, appointmentMeta.productId) && Intrinsics.areEqual(this.authorId, appointmentMeta.authorId) && Intrinsics.areEqual(this.secAuthorId, appointmentMeta.secAuthorId) && Intrinsics.areEqual(this.itemId, appointmentMeta.itemId) && Intrinsics.areEqual(this.metaParam, appointmentMeta.metaParam);
    }

    public int hashCode() {
        int i = (this.isAppointment ? 1231 : 1237) * 31;
        String str = this.promotionId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.secAuthorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.metaParam;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppointmentMeta(isAppointment=");
        sb.append(this.isAppointment);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", secAuthorId=");
        sb.append(this.secAuthorId);
        sb.append(", itemId=");
        sb.append(this.itemId);
        sb.append(", metaParam=");
        sb.append(this.metaParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final boolean isAppointment() {
        return this.isAppointment;
    }

    public AppointmentMeta() {
        this(false, null, null, null, null, null, null);
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final AppointmentMeta fillCommonMeta(CommonMeta commonMeta) {
        String promotionId;
        String productId;
        String authorId;
        String secAuthorId;
        String itemId;
        String metaParam = null;
        if (commonMeta != null) {
            promotionId = commonMeta.getPromotionId();
        } else {
            promotionId = null;
        }
        this.promotionId = promotionId;
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        } else {
            productId = null;
        }
        this.productId = productId;
        if (commonMeta != null) {
            authorId = commonMeta.getAuthorId();
        } else {
            authorId = null;
        }
        this.authorId = authorId;
        if (commonMeta != null) {
            secAuthorId = commonMeta.getSecAuthorId();
        } else {
            secAuthorId = null;
        }
        this.secAuthorId = secAuthorId;
        if (commonMeta != null) {
            itemId = commonMeta.getItemId();
        } else {
            itemId = null;
        }
        this.itemId = itemId;
        if (commonMeta != null) {
            metaParam = commonMeta.getMetaParam();
        }
        this.metaParam = metaParam;
        return this;
    }

    public AppointmentMeta(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        this.isAppointment = z;
        this.promotionId = str;
        this.productId = str2;
        this.authorId = str3;
        this.secAuthorId = str4;
        this.itemId = str5;
        this.metaParam = str6;
    }
}
