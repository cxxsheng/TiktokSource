package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.GoodsCardFrameStruct;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class CardConfig implements Serializable {

    @SerializedName("goods_card_frame_struct")
    public GoodsCardFrameStruct goodsCardFrameStruct;

    public final GoodsCardFrameStruct getGoodsCardFrameStruct() {
        return this.goodsCardFrameStruct;
    }

    public final void setGoodsCardFrameStruct(GoodsCardFrameStruct goodsCardFrameStruct) {
        this.goodsCardFrameStruct = goodsCardFrameStruct;
    }
}
