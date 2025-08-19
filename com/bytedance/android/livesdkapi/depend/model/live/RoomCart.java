package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AFY;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;

@ProtoMessage("webcast.data.RoomCart")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomCart extends FlexModelBase<IRoomCart> implements IRoomCart {

    @SerializedName("cart_icon")
    public String cartIcon;

    @SerializedName("contain_cart")
    public boolean containCart;

    @SerializedName("flash_total")
    public int flashTotal;

    @SerializedName("horizontal")
    public RoomCartStateHorizontal horizontal;

    @SerializedName("global_custom_icons")
    public RoomCartIcons roomCartIcons;

    @SerializedName("show_cart")
    public int showCart;

    @SerializedName("total")
    public int total;

    @SerializedName("vertical")
    public RoomCartStateVertical vertical;

    @ProtoMessage("webcast.data.GlobalCustomIcons")
    public static class RoomCartIcons {

        @SerializedName("animated_common_icon_url")
        public String animatedCommonIconUrl;

        @SerializedName("animated_icon_url")
        public String animatedIconUrl;

        @SerializedName("static_icon_url")
        public String staticIconUrl;
    }

    @ProtoMessage("webcast.data.CartHorizontal")
    public static class RoomCartStateHorizontal extends C0AFY {
    }

    @ProtoMessage("webcast.data.CartVertical")
    public static class RoomCartStateVertical extends C0AFY {
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomCart
    public String getCartIcon() {
        return this.cartIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomCart
    public boolean getContainCart() {
        return this.containCart;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomCart
    public int getFlashTotal() {
        return this.flashTotal;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomCart
    public int getShowCartExt() {
        return this.showCart;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomCart
    public int getTotal() {
        return this.total;
    }

    public RoomCart() {
        super(IRoomCart.class);
    }

    public HashMap<String, Serializable> getHorizontalMap() {
        HashMap<String, Serializable> map = new HashMap<>();
        RoomCartStateHorizontal roomCartStateHorizontal = this.horizontal;
        if (roomCartStateHorizontal != null) {
            map.put("allow_show_cart", Boolean.valueOf(roomCartStateHorizontal.allowShowCart));
        }
        return map;
    }

    public HashMap<String, Serializable> getVerticalMap() {
        HashMap<String, Serializable> map = new HashMap<>();
        RoomCartStateVertical roomCartStateVertical = this.vertical;
        if (roomCartStateVertical != null) {
            map.put("allow_show_cart", Boolean.valueOf(roomCartStateVertical.allowShowCart));
        }
        return map;
    }

    public HashMap<String, Serializable> getCartStyleMap() {
        HashMap<String, Serializable> map = new HashMap<>();
        RoomCartIcons roomCartIcons = this.roomCartIcons;
        if (roomCartIcons != null) {
            map.put("static_icon_url", roomCartIcons.staticIconUrl);
            map.put("animated_icon_url", this.roomCartIcons.animatedIconUrl);
            map.put("animated_common_icon_url", this.roomCartIcons.animatedCommonIconUrl);
        }
        return map;
    }
}
