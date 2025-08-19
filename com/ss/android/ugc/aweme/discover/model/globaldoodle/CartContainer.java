package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CartContainer implements Serializable {

    @SerializedName("cart_schema")
    public final String cartSchema;

    @SerializedName("des_x")
    public final int destX;

    @SerializedName("des_y")
    public final int destY;

    @SerializedName("location_x")
    public final int locationX;

    @SerializedName("location_y")
    public final int locationY;

    @SerializedName("show_add_to_cart_animation")
    public final boolean showAddAnim;

    public final CartContainer copy(String str, boolean z, int i, int i2, int i3, int i4) {
        return new CartContainer(str, z, i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CartContainer)) {
            return false;
        }
        CartContainer cartContainer = (CartContainer) obj;
        return Intrinsics.areEqual(this.cartSchema, cartContainer.cartSchema) && this.showAddAnim == cartContainer.showAddAnim && this.locationX == cartContainer.locationX && this.locationY == cartContainer.locationY && this.destX == cartContainer.destX && this.destY == cartContainer.destY;
    }

    public int hashCode() {
        String str = this.cartSchema;
        return ((((((((((str == null ? 0 : str.hashCode()) * 31) + (this.showAddAnim ? 1231 : 1237)) * 31) + this.locationX) * 31) + this.locationY) * 31) + this.destX) * 31) + this.destY;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CartContainer(cartSchema=");
        sb.append(this.cartSchema);
        sb.append(", showAddAnim=");
        sb.append(this.showAddAnim);
        sb.append(", locationX=");
        sb.append(this.locationX);
        sb.append(", locationY=");
        sb.append(this.locationY);
        sb.append(", destX=");
        sb.append(this.destX);
        sb.append(", destY=");
        sb.append(this.destY);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCartSchema() {
        return this.cartSchema;
    }

    public final int getDestX() {
        return this.destX;
    }

    public final int getDestY() {
        return this.destY;
    }

    public final int getLocationX() {
        return this.locationX;
    }

    public final int getLocationY() {
        return this.locationY;
    }

    public final boolean getShowAddAnim() {
        return this.showAddAnim;
    }

    public CartContainer() {
        this("", false, 0, 0, 0, 0);
    }

    public CartContainer(String str, boolean z, int i, int i2, int i3, int i4) {
        this.cartSchema = str;
        this.showAddAnim = z;
        this.locationX = i;
        this.locationY = i2;
        this.destX = i3;
        this.destY = i4;
    }
}
