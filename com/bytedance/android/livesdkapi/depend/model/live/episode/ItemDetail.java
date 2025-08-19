package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ItemDetail extends FlexModelBase<IItemDetail> implements IItemDetail {

    @SerializedName("Description")
    public String description;

    @SerializedName("ItemIcon")
    public IImageModel itemIcon;

    @SerializedName("ItemIconUri")
    public String itemIconUri;

    @SerializedName("ItemID")
    public String itemId;

    @SerializedName("ItemSaleType")
    public int itemSaleType;

    @SerializedName("ItemTitle")
    public String itemTitle;

    @SerializedName("ItemType")
    public int itemType;

    @SerializedName("MarkInfo")
    public MarkDetail markInfo;

    @SerializedName("OrderType")
    public int orderType;

    @SerializedName("platformPriceList")
    public Map<Integer, PriceInfo> platformPriceList;

    @SerializedName("ItemSKU")
    public String skuId;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public String getDescription() {
        return this.description;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public IImageModel getItemIcon() {
        return this.itemIcon;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public String getItemIconUri() {
        return this.itemIconUri;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public String getItemId() {
        return this.itemId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public int getItemSaleType() {
        return this.itemSaleType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public String getItemTitle() {
        return this.itemTitle;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public int getItemType() {
        return this.itemType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public MarkDetail getMarkInfo() {
        return this.markInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public int getOrderType() {
        return this.orderType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public Map<Integer, PriceInfo> getPlatformPriceList() {
        return this.platformPriceList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IItemDetail
    public String getSkuId() {
        return this.skuId;
    }

    public ItemDetail() {
        super(IItemDetail.class);
    }
}
