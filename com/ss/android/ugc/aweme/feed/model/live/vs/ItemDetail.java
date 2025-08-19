package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.feed.model.live.vs.PriceInfo;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class ItemDetail implements Parcelable {
    public static final Parcelable.Creator<ItemDetail> CREATOR = new C445510HSg(ItemDetail.class);

    @SerializedName("Description")
    public String description;

    @SerializedName("ItemIcon")
    public LiveImageModel itemIcon;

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
    public Map<String, PriceInfo> platformPriceList;

    @SerializedName("ItemSKU")
    public String skuId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.orderType);
        parcel.writeInt(this.itemType);
        parcel.writeString(this.skuId);
        parcel.writeString(this.itemId);
        parcel.writeString(this.itemTitle);
        parcel.writeString(this.itemIconUri);
        parcel.writeString(this.description);
        parcel.writeMap(this.platformPriceList);
        parcel.writeParcelable(this.markInfo, i);
        parcel.writeParcelable(this.itemIcon, i);
        parcel.writeInt(this.itemSaleType);
    }

    public ItemDetail() {
    }

    public String getRMBPriceStr() {
        PriceInfo priceInfo;
        List<PriceInfo.StandardMoney> list;
        Map<String, PriceInfo> map = this.platformPriceList;
        if (map != null && map.get("0") != null && (priceInfo = this.platformPriceList.get("0")) != null && (list = priceInfo.priceList) != null && list.size() != 0) {
            for (PriceInfo.StandardMoney standardMoney : priceInfo.priceList) {
                if (standardMoney != null && TextUtils.equals(standardMoney.currencyName, "CNY")) {
                    return String.valueOf(standardMoney.money / 100.0d);
                }
            }
        }
        return "";
    }

    public ItemDetail(Parcel parcel) {
        this.orderType = parcel.readInt();
        this.itemType = parcel.readInt();
        this.skuId = parcel.readString();
        this.itemId = parcel.readString();
        this.itemTitle = parcel.readString();
        this.itemIconUri = parcel.readString();
        this.description = parcel.readString();
        this.platformPriceList = parcel.readHashMap(ItemDetail.class.getClassLoader());
        this.markInfo = (MarkDetail) parcel.readParcelable(MarkDetail.class.getClassLoader());
        this.itemIcon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.itemSaleType = parcel.readInt();
    }
}
