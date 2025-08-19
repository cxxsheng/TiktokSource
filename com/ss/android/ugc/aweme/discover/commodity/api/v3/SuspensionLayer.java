package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.MarketingComponent;
import com.ss.android.ugc.aweme.discover.commodity.api.SuspensionItemsSection;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.CartContainer;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeelGoodInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.ToastInfo;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SuspensionLayer implements Serializable {

    @SerializedName("ai_input_box")
    public Object aiInputBox;

    @SerializedName("cart_container")
    public CartContainer cartContainer;

    @SerializedName("chatbot")
    public PushTimeLynxFeedOutData chatBot;

    @SerializedName("feelgood_msg")
    public FeelGoodInfo feelgoodInfo;

    @SerializedName("marketing_component_container")
    public MarketingComponent marketingComponent;

    @SerializedName("shopping_cart")
    public ShoppingCart shoppingCart;

    @SerializedName("popup")
    public SuspensionItemsSection suspensionItemsSection;

    @SerializedName("toast_info")
    public ToastInfo toastInfo;

    public final Object getAiInputBox() {
        return this.aiInputBox;
    }

    public final CartContainer getCartContainer() {
        return this.cartContainer;
    }

    public final PushTimeLynxFeedOutData getChatBot() {
        return this.chatBot;
    }

    public final FeelGoodInfo getFeelgoodInfo() {
        return this.feelgoodInfo;
    }

    public final MarketingComponent getMarketingComponent() {
        return this.marketingComponent;
    }

    public final ShoppingCart getShoppingCart() {
        return this.shoppingCart;
    }

    public final SuspensionItemsSection getSuspensionItemsSection() {
        return this.suspensionItemsSection;
    }

    public final ToastInfo getToastInfo() {
        return this.toastInfo;
    }

    public final void setAiInputBox(Object obj) {
        this.aiInputBox = obj;
    }

    public final void setCartContainer(CartContainer cartContainer) {
        this.cartContainer = cartContainer;
    }

    public final void setChatBot(PushTimeLynxFeedOutData pushTimeLynxFeedOutData) {
        this.chatBot = pushTimeLynxFeedOutData;
    }

    public final void setFeelgoodInfo(FeelGoodInfo feelGoodInfo) {
        this.feelgoodInfo = feelGoodInfo;
    }

    public final void setMarketingComponent(MarketingComponent marketingComponent) {
        this.marketingComponent = marketingComponent;
    }

    public final void setShoppingCart(ShoppingCart shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public final void setSuspensionItemsSection(SuspensionItemsSection suspensionItemsSection) {
        this.suspensionItemsSection = suspensionItemsSection;
    }

    public final void setToastInfo(ToastInfo toastInfo) {
        this.toastInfo = toastInfo;
    }
}
