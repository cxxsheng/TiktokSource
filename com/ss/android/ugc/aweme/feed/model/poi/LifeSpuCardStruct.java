package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class LifeSpuCardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeSpuCardStruct> CREATOR = new C445510HSg(LifeSpuCardStruct.class);

    @SerializedName("activity_image")
    public UrlModel activityImage;

    @SerializedName("background")
    public LifeFeedSpuBackground background;

    @SerializedName("card_type")
    public Integer cardType;

    @SerializedName("client_event")
    public LifeFeedSpuCardEvent clientEvent;

    @SerializedName("head_image")
    public List<? extends UrlModel> headImage;

    @SerializedName("group_buying_schema")
    public String merchantProductPageSchema;

    @SerializedName("merchant_user_info")
    public LifeFeedMerchantInfo merchantUserInfo;

    @SerializedName("music_url")
    public String musicUrl;

    @SerializedName("poi_count")
    public Integer poiCount;

    @SerializedName("nearest_poi_info")
    public SpuPoiInfo poiInfo;

    @SerializedName("product_mode")
    public Integer productMode;

    @SerializedName("promotion_image")
    public UrlModel promotionImage;

    @SerializedName("share_info")
    public LifeFeedSpuCardShareInfo shareInfo;

    @SerializedName("spu_card_tag")
    public Integer spuCardTag;

    @SerializedName("spu_infos")
    public List<LifeFeedSpu> spuInfos;

    @SerializedName("theme")
    public String theme;

    public final LifeSpuCardStruct copy(LifeFeedMerchantInfo lifeFeedMerchantInfo, String str, Integer num, Integer num2, List<LifeFeedSpu> list, String str2, SpuPoiInfo spuPoiInfo, Integer num3, String str3, LifeFeedSpuCardShareInfo lifeFeedSpuCardShareInfo, UrlModel urlModel, UrlModel urlModel2, LifeFeedSpuCardEvent lifeFeedSpuCardEvent, Integer num4, LifeFeedSpuBackground lifeFeedSpuBackground, List<? extends UrlModel> list2) {
        return new LifeSpuCardStruct(lifeFeedMerchantInfo, str, num, num2, list, str2, spuPoiInfo, num3, str3, lifeFeedSpuCardShareInfo, urlModel, urlModel2, lifeFeedSpuCardEvent, num4, lifeFeedSpuBackground, list2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeSpuCardStruct)) {
            return false;
        }
        LifeSpuCardStruct lifeSpuCardStruct = (LifeSpuCardStruct) obj;
        return Intrinsics.areEqual(this.merchantUserInfo, lifeSpuCardStruct.merchantUserInfo) && Intrinsics.areEqual(this.theme, lifeSpuCardStruct.theme) && Intrinsics.areEqual(this.spuCardTag, lifeSpuCardStruct.spuCardTag) && Intrinsics.areEqual(this.productMode, lifeSpuCardStruct.productMode) && Intrinsics.areEqual(this.spuInfos, lifeSpuCardStruct.spuInfos) && Intrinsics.areEqual(this.musicUrl, lifeSpuCardStruct.musicUrl) && Intrinsics.areEqual(this.poiInfo, lifeSpuCardStruct.poiInfo) && Intrinsics.areEqual(this.poiCount, lifeSpuCardStruct.poiCount) && Intrinsics.areEqual(this.merchantProductPageSchema, lifeSpuCardStruct.merchantProductPageSchema) && Intrinsics.areEqual(this.shareInfo, lifeSpuCardStruct.shareInfo) && Intrinsics.areEqual(this.activityImage, lifeSpuCardStruct.activityImage) && Intrinsics.areEqual(this.promotionImage, lifeSpuCardStruct.promotionImage) && Intrinsics.areEqual(this.clientEvent, lifeSpuCardStruct.clientEvent) && Intrinsics.areEqual(this.cardType, lifeSpuCardStruct.cardType) && Intrinsics.areEqual(this.background, lifeSpuCardStruct.background) && Intrinsics.areEqual(this.headImage, lifeSpuCardStruct.headImage);
    }

    public int hashCode() {
        LifeFeedMerchantInfo lifeFeedMerchantInfo = this.merchantUserInfo;
        int iHashCode = (lifeFeedMerchantInfo == null ? 0 : lifeFeedMerchantInfo.hashCode()) * 31;
        String str = this.theme;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.spuCardTag;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.productMode;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<LifeFeedSpu> list = this.spuInfos;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.musicUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SpuPoiInfo spuPoiInfo = this.poiInfo;
        int iHashCode7 = (iHashCode6 + (spuPoiInfo == null ? 0 : spuPoiInfo.hashCode())) * 31;
        Integer num3 = this.poiCount;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.merchantProductPageSchema;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LifeFeedSpuCardShareInfo lifeFeedSpuCardShareInfo = this.shareInfo;
        int iHashCode10 = (iHashCode9 + (lifeFeedSpuCardShareInfo == null ? 0 : lifeFeedSpuCardShareInfo.hashCode())) * 31;
        UrlModel urlModel = this.activityImage;
        int iHashCode11 = (iHashCode10 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.promotionImage;
        int iHashCode12 = (iHashCode11 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        LifeFeedSpuCardEvent lifeFeedSpuCardEvent = this.clientEvent;
        int iHashCode13 = (iHashCode12 + (lifeFeedSpuCardEvent == null ? 0 : lifeFeedSpuCardEvent.hashCode())) * 31;
        Integer num4 = this.cardType;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        LifeFeedSpuBackground lifeFeedSpuBackground = this.background;
        int iHashCode15 = (iHashCode14 + (lifeFeedSpuBackground == null ? 0 : lifeFeedSpuBackground.hashCode())) * 31;
        List<? extends UrlModel> list2 = this.headImage;
        return iHashCode15 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "LifeSpuCardStruct(merchantUserInfo=" + this.merchantUserInfo + ", theme=" + this.theme + ", spuCardTag=" + this.spuCardTag + ", productMode=" + this.productMode + ", spuInfos=" + this.spuInfos + ", musicUrl=" + this.musicUrl + ", poiInfo=" + this.poiInfo + ", poiCount=" + this.poiCount + ", merchantProductPageSchema=" + this.merchantProductPageSchema + ", shareInfo=" + this.shareInfo + ", activityImage=" + this.activityImage + ", promotionImage=" + this.promotionImage + ", clientEvent=" + this.clientEvent + ", cardType=" + this.cardType + ", background=" + this.background + ", headImage=" + this.headImage + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.merchantUserInfo, i);
        parcel.writeString(this.theme);
        if (this.spuCardTag == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.spuCardTag.intValue());
        }
        if (this.productMode == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.productMode.intValue());
        }
        parcel.writeTypedList(this.spuInfos);
        parcel.writeString(this.musicUrl);
        parcel.writeParcelable(this.poiInfo, i);
        if (this.poiCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.poiCount.intValue());
        }
        parcel.writeString(this.merchantProductPageSchema);
        parcel.writeParcelable(this.shareInfo, i);
        parcel.writeParcelable(this.activityImage, i);
        parcel.writeParcelable(this.promotionImage, i);
        parcel.writeParcelable(this.clientEvent, i);
        if (this.cardType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cardType.intValue());
        }
        parcel.writeParcelable(this.background, i);
        parcel.writeTypedList(this.headImage);
    }

    public final UrlModel getActivityImage() {
        return this.activityImage;
    }

    public final LifeFeedSpuBackground getBackground() {
        return this.background;
    }

    public final Integer getCardType() {
        return this.cardType;
    }

    public final LifeFeedSpuCardEvent getClientEvent() {
        return this.clientEvent;
    }

    public final List<UrlModel> getHeadImage() {
        return this.headImage;
    }

    public final String getMerchantProductPageSchema() {
        return this.merchantProductPageSchema;
    }

    public final LifeFeedMerchantInfo getMerchantUserInfo() {
        return this.merchantUserInfo;
    }

    public final String getMusicUrl() {
        return this.musicUrl;
    }

    public final Integer getPoiCount() {
        return this.poiCount;
    }

    public final SpuPoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final Integer getProductMode() {
        return this.productMode;
    }

    public final UrlModel getPromotionImage() {
        return this.promotionImage;
    }

    public final LifeFeedSpuCardShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public final Integer getSpuCardTag() {
        return this.spuCardTag;
    }

    public final List<LifeFeedSpu> getSpuInfos() {
        return this.spuInfos;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getPoiId() {
        SpuPoiInfo spuPoiInfo = this.poiInfo;
        if (spuPoiInfo != null) {
            return spuPoiInfo.getId();
        }
        return null;
    }

    public final String getReqId() {
        LifeFeedSpuCardEvent lifeFeedSpuCardEvent = this.clientEvent;
        if (lifeFeedSpuCardEvent != null) {
            return lifeFeedSpuCardEvent.getReqId();
        }
        return null;
    }

    public final String getSortId() {
        LifeFeedSpuCardEvent lifeFeedSpuCardEvent = this.clientEvent;
        if (lifeFeedSpuCardEvent != null) {
            return lifeFeedSpuCardEvent.getSortId();
        }
        return null;
    }

    public final boolean isMultyGoods() {
        Integer num = this.productMode;
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isNewGoods() {
        Integer num = this.spuCardTag;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public LifeSpuCardStruct() {
        this(null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null);
    }

    public final List<Long> getProductIdList() {
        List<LifeFeedSpu> list = this.spuInfos;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LifeFeedSpu) it.next()).getId());
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final String buildChatShareScheme() {
        String schema;
        String str;
        Long userId;
        String str2;
        String string;
        Long userId2;
        Long userId3;
        LifeFeedSpuCardShareInfo lifeFeedSpuCardShareInfo = this.shareInfo;
        String string2 = null;
        if (lifeFeedSpuCardShareInfo == null || (schema = lifeFeedSpuCardShareInfo.getSchema()) == null) {
            schema = "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        if (!isMultyGoods()) {
            builderBuildUpon.appendQueryParameter("detail_enter_page", "chat");
            if (isNewGoods()) {
                str2 = "single_product_new";
            } else {
                str2 = "single_product_sale";
            }
            builderBuildUpon.appendQueryParameter("detail_enter_method", str2);
            LifeFeedMerchantInfo lifeFeedMerchantInfo = this.merchantUserInfo;
            if (lifeFeedMerchantInfo != null && (userId3 = lifeFeedMerchantInfo.getUserId()) != null) {
                string = userId3.toString();
            } else {
                string = null;
            }
            builderBuildUpon.appendQueryParameter("author_id", string);
            LifeFeedMerchantInfo lifeFeedMerchantInfo2 = this.merchantUserInfo;
            if (lifeFeedMerchantInfo2 != null && (userId2 = lifeFeedMerchantInfo2.getUserId()) != null) {
                string2 = userId2.toString();
            }
            builderBuildUpon.appendQueryParameter("merchant_user_id", string2);
        } else {
            builderBuildUpon.appendQueryParameter("enter_from", "chat");
            builderBuildUpon.appendQueryParameter("enter_method", "product_card_link");
            Integer num = this.poiCount;
            if (num != null && num.intValue() > 1) {
                str = "multiple";
            } else {
                str = "single";
            }
            builderBuildUpon.appendQueryParameter("page_type", str);
            LifeFeedMerchantInfo lifeFeedMerchantInfo3 = this.merchantUserInfo;
            if (lifeFeedMerchantInfo3 != null && (userId = lifeFeedMerchantInfo3.getUserId()) != null) {
                string2 = userId.toString();
            }
            builderBuildUpon.appendQueryParameter("merchant_user_id", string2);
        }
        String string3 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public final void setActivityImage(UrlModel urlModel) {
        this.activityImage = urlModel;
    }

    public final void setBackground(LifeFeedSpuBackground lifeFeedSpuBackground) {
        this.background = lifeFeedSpuBackground;
    }

    public final void setCardType(Integer num) {
        this.cardType = num;
    }

    public final void setClientEvent(LifeFeedSpuCardEvent lifeFeedSpuCardEvent) {
        this.clientEvent = lifeFeedSpuCardEvent;
    }

    public final void setHeadImage(List<? extends UrlModel> list) {
        this.headImage = list;
    }

    public final void setMerchantProductPageSchema(String str) {
        this.merchantProductPageSchema = str;
    }

    public final void setMerchantUserInfo(LifeFeedMerchantInfo lifeFeedMerchantInfo) {
        this.merchantUserInfo = lifeFeedMerchantInfo;
    }

    public final void setMusicUrl(String str) {
        this.musicUrl = str;
    }

    public final void setPoiCount(Integer num) {
        this.poiCount = num;
    }

    public final void setPoiInfo(SpuPoiInfo spuPoiInfo) {
        this.poiInfo = spuPoiInfo;
    }

    public final void setProductMode(Integer num) {
        this.productMode = num;
    }

    public final void setPromotionImage(UrlModel urlModel) {
        this.promotionImage = urlModel;
    }

    public final void setShareInfo(LifeFeedSpuCardShareInfo lifeFeedSpuCardShareInfo) {
        this.shareInfo = lifeFeedSpuCardShareInfo;
    }

    public final void setSpuCardTag(Integer num) {
        this.spuCardTag = num;
    }

    public final void setSpuInfos(List<LifeFeedSpu> list) {
        this.spuInfos = list;
    }

    public final void setTheme(String str) {
        this.theme = str;
    }

    public LifeSpuCardStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null);
        this.merchantUserInfo = (LifeFeedMerchantInfo) parcel.readParcelable(LifeFeedMerchantInfo.class.getClassLoader());
        this.theme = parcel.readString();
        if (parcel.readByte() == 0) {
            this.spuCardTag = null;
        } else {
            this.spuCardTag = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.productMode = null;
        } else {
            this.productMode = Integer.valueOf(parcel.readInt());
        }
        this.spuInfos = parcel.createTypedArrayList(LifeFeedSpu.CREATOR);
        this.musicUrl = parcel.readString();
        this.poiInfo = (SpuPoiInfo) parcel.readParcelable(SpuPoiInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.poiCount = null;
        } else {
            this.poiCount = Integer.valueOf(parcel.readInt());
        }
        this.merchantProductPageSchema = parcel.readString();
        this.shareInfo = (LifeFeedSpuCardShareInfo) parcel.readParcelable(LifeFeedSpuCardShareInfo.class.getClassLoader());
        this.activityImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.promotionImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.clientEvent = (LifeFeedSpuCardEvent) parcel.readParcelable(LifeFeedSpuCardEvent.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.cardType = null;
        } else {
            this.cardType = Integer.valueOf(parcel.readInt());
        }
        this.background = (LifeFeedSpuBackground) parcel.readParcelable(LifeFeedSpuBackground.class.getClassLoader());
        this.headImage = parcel.createTypedArrayList(UrlModel.CREATOR);
    }

    public LifeSpuCardStruct(LifeFeedMerchantInfo lifeFeedMerchantInfo, String str, Integer num, Integer num2, List<LifeFeedSpu> list, String str2, SpuPoiInfo spuPoiInfo, Integer num3, String str3, LifeFeedSpuCardShareInfo lifeFeedSpuCardShareInfo, UrlModel urlModel, UrlModel urlModel2, LifeFeedSpuCardEvent lifeFeedSpuCardEvent, Integer num4, LifeFeedSpuBackground lifeFeedSpuBackground, List<? extends UrlModel> list2) {
        this.merchantUserInfo = lifeFeedMerchantInfo;
        this.theme = str;
        this.spuCardTag = num;
        this.productMode = num2;
        this.spuInfos = list;
        this.musicUrl = str2;
        this.poiInfo = spuPoiInfo;
        this.poiCount = num3;
        this.merchantProductPageSchema = str3;
        this.shareInfo = lifeFeedSpuCardShareInfo;
        this.activityImage = urlModel;
        this.promotionImage = urlModel2;
        this.clientEvent = lifeFeedSpuCardEvent;
        this.cardType = num4;
        this.background = lifeFeedSpuBackground;
        this.headImage = list2;
    }
}
