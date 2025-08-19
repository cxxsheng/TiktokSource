package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes38.dex */
public final class MissionCardStyle2 extends AbsMissionCardStyle {

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("goods_cards")
    public List<SubCardInfo> goodsCard;

    @SerializedName("sub_title")
    public String subTitle;

    public final String getButtonText() {
        return this.buttonText;
    }

    public final List<SubCardInfo> getGoodsCard() {
        return this.goodsCard;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setGoodsCard(List<SubCardInfo> list) {
        this.goodsCard = list;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }
}
