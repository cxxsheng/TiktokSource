package com.bytedance.ies.ugc.aweme.slides.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class PhotosFlowAnchorWeakIcons {

    @SerializedName("poi_normal")
    public final Icon poiNormal;

    @SerializedName("poi_under_name")
    public final Icon poiUnderName;

    @SerializedName("shop_cart")
    public final Icon shopCart;

    @SerializedName("shop_store")
    public final Icon shopStore;

    @SerializedName("sticker")
    public final Icon sticker;

    public final PhotosFlowAnchorWeakIcons copy(Icon icon, Icon icon2, Icon icon3, Icon icon4, Icon icon5) {
        return new PhotosFlowAnchorWeakIcons(icon, icon2, icon3, icon4, icon5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhotosFlowAnchorWeakIcons)) {
            return false;
        }
        PhotosFlowAnchorWeakIcons photosFlowAnchorWeakIcons = (PhotosFlowAnchorWeakIcons) obj;
        return Intrinsics.areEqual(this.poiNormal, photosFlowAnchorWeakIcons.poiNormal) && Intrinsics.areEqual(this.poiUnderName, photosFlowAnchorWeakIcons.poiUnderName) && Intrinsics.areEqual(this.sticker, photosFlowAnchorWeakIcons.sticker) && Intrinsics.areEqual(this.shopCart, photosFlowAnchorWeakIcons.shopCart) && Intrinsics.areEqual(this.shopStore, photosFlowAnchorWeakIcons.shopStore);
    }

    public int hashCode() {
        Icon icon = this.poiNormal;
        int iHashCode = (icon == null ? 0 : icon.hashCode()) * 31;
        Icon icon2 = this.poiUnderName;
        int iHashCode2 = (iHashCode + (icon2 == null ? 0 : icon2.hashCode())) * 31;
        Icon icon3 = this.sticker;
        int iHashCode3 = (iHashCode2 + (icon3 == null ? 0 : icon3.hashCode())) * 31;
        Icon icon4 = this.shopCart;
        int iHashCode4 = (iHashCode3 + (icon4 == null ? 0 : icon4.hashCode())) * 31;
        Icon icon5 = this.shopStore;
        return iHashCode4 + (icon5 != null ? icon5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotosFlowAnchorWeakIcons(poiNormal=");
        sb.append(this.poiNormal);
        sb.append(", poiUnderName=");
        sb.append(this.poiUnderName);
        sb.append(", sticker=");
        sb.append(this.sticker);
        sb.append(", shopCart=");
        sb.append(this.shopCart);
        sb.append(", shopStore=");
        sb.append(this.shopStore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Icon {

        @SerializedName("dark")
        public String dark;

        @SerializedName("light")
        public String light;

        public final Icon copy(String str, String str2) {
            return new Icon(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.areEqual(this.light, icon.light) && Intrinsics.areEqual(this.dark, icon.dark);
        }

        public int hashCode() {
            String str = this.light;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.dark;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Icon(light=");
            sb.append(this.light);
            sb.append(", dark=");
            sb.append(this.dark);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getDark() {
            return this.dark;
        }

        public final String getLight() {
            return this.light;
        }

        public Icon() {
            this(null, null);
        }

        public final void setDark(String str) {
            this.dark = str;
        }

        public final void setLight(String str) {
            this.light = str;
        }

        public final String get(boolean z) {
            if (z) {
                return this.dark;
            }
            return this.light;
        }

        public Icon(String str, String str2) {
            this.light = str;
            this.dark = str2;
        }
    }

    public final Icon getPoiNormal() {
        return this.poiNormal;
    }

    public final Icon getPoiUnderName() {
        return this.poiUnderName;
    }

    public final Icon getShopCart() {
        return this.shopCart;
    }

    public final Icon getShopStore() {
        return this.shopStore;
    }

    public final Icon getSticker() {
        return this.sticker;
    }

    public PhotosFlowAnchorWeakIcons() {
        this(null, null, null, null, null);
    }

    public PhotosFlowAnchorWeakIcons(Icon icon, Icon icon2, Icon icon3, Icon icon4, Icon icon5) {
        this.poiNormal = icon;
        this.poiUnderName = icon2;
        this.sticker = icon3;
        this.shopCart = icon4;
        this.shopStore = icon5;
    }
}
