package com.bytedance.android.shopping.anchorv4.voavhs.head;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.matchpurchase.Point;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CombinationTagElement implements Serializable {

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("orientation")
    public final String orientation;

    @SerializedName("position")
    public final Point position;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("sub_title")
    public final String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final CombinationTagElement copy(ECUrlModel eCUrlModel, String str, String str2, String str3, String str4, String str5, Point point) {
        return new CombinationTagElement(eCUrlModel, str, str2, str3, str4, str5, point);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CombinationTagElement)) {
            return false;
        }
        CombinationTagElement combinationTagElement = (CombinationTagElement) obj;
        return Intrinsics.areEqual(this.icon, combinationTagElement.icon) && Intrinsics.areEqual(this.title, combinationTagElement.title) && Intrinsics.areEqual(this.subTitle, combinationTagElement.subTitle) && Intrinsics.areEqual(this.schema, combinationTagElement.schema) && Intrinsics.areEqual(this.productId, combinationTagElement.productId) && Intrinsics.areEqual(this.orientation, combinationTagElement.orientation) && Intrinsics.areEqual(this.position, combinationTagElement.position);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.schema;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.orientation;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Point point = this.position;
        return iHashCode6 + (point != null ? point.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinationTagElement(icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", subTitle=");
        sb.append(this.subTitle);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", orientation=");
        sb.append(this.orientation);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final Point getPosition() {
        return this.position;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public CombinationTagElement() {
        this(null, null, null, null, null, null, null);
    }

    public CombinationTagElement(ECUrlModel eCUrlModel, String str, String str2, String str3, String str4, String str5, Point point) {
        this.icon = eCUrlModel;
        this.title = str;
        this.subTitle = str2;
        this.schema = str3;
        this.productId = str4;
        this.orientation = str5;
        this.position = point;
    }
}
