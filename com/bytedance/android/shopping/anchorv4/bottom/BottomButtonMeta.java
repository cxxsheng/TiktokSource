package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomButtonMeta implements Serializable {

    @SerializedName("add_cart")
    public final AddCartMeta addCartMeta;

    @SerializedName("appointment_meta")
    public final AppointmentMeta appointMeta;

    @SerializedName("buy")
    public final BuyMeta buyMeta;

    @SerializedName("enter_cart")
    public final EnterCartMeta enterCartMeta;

    @SerializedName("enter_shop")
    public final EnterShopMeta enterShopMeta;

    @SerializedName("im")
    public final IMMeta imMeta;

    @SerializedName("sku")
    public final SkuMeta skuMeta;

    @SerializedName("tip_meta")
    public final BottomTipMeta tipMeta;

    public final BottomButtonMeta copy(SkuMeta skuMeta, BuyMeta buyMeta, AddCartMeta addCartMeta, IMMeta iMMeta, EnterShopMeta enterShopMeta, EnterCartMeta enterCartMeta, BottomTipMeta bottomTipMeta, AppointmentMeta appointmentMeta) {
        return new BottomButtonMeta(skuMeta, buyMeta, addCartMeta, iMMeta, enterShopMeta, enterCartMeta, bottomTipMeta, appointmentMeta);
    }

    public final void doNothing() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomButtonMeta)) {
            return false;
        }
        BottomButtonMeta bottomButtonMeta = (BottomButtonMeta) obj;
        return Intrinsics.areEqual(this.skuMeta, bottomButtonMeta.skuMeta) && Intrinsics.areEqual(this.buyMeta, bottomButtonMeta.buyMeta) && Intrinsics.areEqual(this.addCartMeta, bottomButtonMeta.addCartMeta) && Intrinsics.areEqual(this.imMeta, bottomButtonMeta.imMeta) && Intrinsics.areEqual(this.enterShopMeta, bottomButtonMeta.enterShopMeta) && Intrinsics.areEqual(this.enterCartMeta, bottomButtonMeta.enterCartMeta) && Intrinsics.areEqual(this.tipMeta, bottomButtonMeta.tipMeta) && Intrinsics.areEqual(this.appointMeta, bottomButtonMeta.appointMeta);
    }

    public int hashCode() {
        SkuMeta skuMeta = this.skuMeta;
        int iHashCode = (skuMeta == null ? 0 : skuMeta.hashCode()) * 31;
        BuyMeta buyMeta = this.buyMeta;
        int iHashCode2 = (iHashCode + (buyMeta == null ? 0 : buyMeta.hashCode())) * 31;
        AddCartMeta addCartMeta = this.addCartMeta;
        int iHashCode3 = (iHashCode2 + (addCartMeta == null ? 0 : addCartMeta.hashCode())) * 31;
        IMMeta iMMeta = this.imMeta;
        int iHashCode4 = (iHashCode3 + (iMMeta == null ? 0 : iMMeta.hashCode())) * 31;
        EnterShopMeta enterShopMeta = this.enterShopMeta;
        int iHashCode5 = (iHashCode4 + (enterShopMeta == null ? 0 : enterShopMeta.hashCode())) * 31;
        EnterCartMeta enterCartMeta = this.enterCartMeta;
        int iHashCode6 = (iHashCode5 + (enterCartMeta == null ? 0 : enterCartMeta.hashCode())) * 31;
        BottomTipMeta bottomTipMeta = this.tipMeta;
        int iHashCode7 = (iHashCode6 + (bottomTipMeta == null ? 0 : bottomTipMeta.hashCode())) * 31;
        AppointmentMeta appointmentMeta = this.appointMeta;
        return iHashCode7 + (appointmentMeta != null ? appointmentMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomButtonMeta(skuMeta=");
        sb.append(this.skuMeta);
        sb.append(", buyMeta=");
        sb.append(this.buyMeta);
        sb.append(", addCartMeta=");
        sb.append(this.addCartMeta);
        sb.append(", imMeta=");
        sb.append(this.imMeta);
        sb.append(", enterShopMeta=");
        sb.append(this.enterShopMeta);
        sb.append(", enterCartMeta=");
        sb.append(this.enterCartMeta);
        sb.append(", tipMeta=");
        sb.append(this.tipMeta);
        sb.append(", appointMeta=");
        sb.append(this.appointMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AddCartMeta getAddCartMeta() {
        return this.addCartMeta;
    }

    public final AppointmentMeta getAppointMeta() {
        return this.appointMeta;
    }

    public final BuyMeta getBuyMeta() {
        return this.buyMeta;
    }

    public final EnterCartMeta getEnterCartMeta() {
        return this.enterCartMeta;
    }

    public final EnterShopMeta getEnterShopMeta() {
        return this.enterShopMeta;
    }

    public final IMMeta getImMeta() {
        return this.imMeta;
    }

    public final SkuMeta getSkuMeta() {
        return this.skuMeta;
    }

    public final BottomTipMeta getTipMeta() {
        return this.tipMeta;
    }

    public BottomButtonMeta() {
        this(null, null, null, null, null, null, null, null);
    }

    public BottomButtonMeta(SkuMeta skuMeta, BuyMeta buyMeta, AddCartMeta addCartMeta, IMMeta iMMeta, EnterShopMeta enterShopMeta, EnterCartMeta enterCartMeta, BottomTipMeta bottomTipMeta, AppointmentMeta appointmentMeta) {
        this.skuMeta = skuMeta;
        this.buyMeta = buyMeta;
        this.addCartMeta = addCartMeta;
        this.imMeta = iMMeta;
        this.enterShopMeta = enterShopMeta;
        this.enterCartMeta = enterCartMeta;
        this.tipMeta = bottomTipMeta;
        this.appointMeta = appointmentMeta;
    }
}
