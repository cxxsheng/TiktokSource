package com.ss.android.ugc.aweme.commerce.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SimplePromotion extends CommerceBaseResponse implements Serializable {
    public static final Parcelable.Creator<SimplePromotion> CREATOR = new C445510HSg(SimplePromotion.class);

    @SerializedName("anchor_content")
    public String anchorContent;

    @SerializedName("anchor_benefit_config")
    public AnchorBenefitConfig benefitConfig;

    @SerializedName("card_display_after_times")
    public final Integer cardDisplayAfterTimes;

    @SerializedName("card_url")
    public String cardUrl;

    @SerializedName("category")
    public final CategoryDetail categoryDetail;

    @SerializedName("comment_area")
    public String commentArea;

    @SerializedName("comment_count")
    public long commentCount;
    public boolean directShowShopDetail;

    @SerializedName("elastic_images")
    public List<? extends UrlModel> elasticImages;

    @SerializedName("elastic_title")
    public String elasticTitle;

    @SerializedName("enable_image_anchor_zoom")
    public final boolean enableImageAnchorZoom;

    @SerializedName("exposed_comment")
    public ExposedComment exposedComment;
    public Map<String, String> extraLog;

    @SerializedName("front_category_id")
    public final Long frontCategoryId;

    @SerializedName("front_category_name")
    public final String frontCategoryName;

    @SerializedName("jump_to_url")
    public boolean jumpToUrl;

    @SerializedName("label")
    public List<String> labels;

    @SerializedName("meta_param")
    public String metaParam;

    @SerializedName("personal_infos")
    public List<? extends HashMap<String, String>> personalInfoList;

    @SerializedName("price")
    public long price;

    @SerializedName("price_info")
    public PriceInfo priceInfo;

    @SerializedName("product_detail_schema")
    public String productDetailSchema;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("promotion_source")
    public int promotionSource;

    @SerializedName("resource_id")
    public Long resourceId;

    @SerializedName("sales")
    public int sales;

    @SerializedName("schema")
    public String schema;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("style_type")
    public final int styleType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("track_param")
    public String trackParam;

    @SerializedName("visitor")
    public PromotionVisitor visitor;

    @Override // com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.commerce.model.CommerceBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.promotionId);
        parcel.writeString(this.productId);
        parcel.writeString(this.title);
        parcel.writeString(this.elasticTitle);
        parcel.writeString(this.cardUrl);
        parcel.writeLong(this.price);
        parcel.writeInt(this.sales);
        parcel.writeInt(this.promotionSource);
        parcel.writeTypedList(this.elasticImages);
        parcel.writeStringList(this.labels);
        parcel.writeParcelable(this.visitor, i);
        parcel.writeByte(this.jumpToUrl ? (byte) 1 : (byte) 0);
        parcel.writeString(this.commentArea);
        parcel.writeString(this.metaParam);
        parcel.writeString(this.schema);
        parcel.writeParcelable(this.exposedComment, i);
        parcel.writeString(this.shopId);
        if (this.cardDisplayAfterTimes == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.cardDisplayAfterTimes.intValue());
        }
        parcel.writeLong(this.commentCount);
        parcel.writeParcelable(this.benefitConfig, i);
        parcel.writeByte(this.enableImageAnchorZoom ? (byte) 1 : (byte) 0);
        parcel.writeString(this.anchorContent);
        parcel.writeList(this.personalInfoList);
        if (this.resourceId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.resourceId.longValue());
        }
        parcel.writeString(this.productDetailSchema);
        parcel.writeParcelable(this.priceInfo, i);
        if (this.frontCategoryId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.frontCategoryId.longValue());
        }
        parcel.writeString(this.frontCategoryName);
        parcel.writeParcelable(this.categoryDetail, i);
        parcel.writeInt(this.styleType);
        parcel.writeString(this.trackParam);
        parcel.writeByte(this.directShowShopDetail ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.extraLog);
    }

    public final String getAnchorContent() {
        return this.anchorContent;
    }

    public final AnchorBenefitConfig getBenefitConfig() {
        return this.benefitConfig;
    }

    public final Integer getCardDisplayAfterTimes() {
        return this.cardDisplayAfterTimes;
    }

    public final String getCardUrl() {
        return this.cardUrl;
    }

    public final CategoryDetail getCategoryDetail() {
        return this.categoryDetail;
    }

    public final String getCommentArea() {
        return this.commentArea;
    }

    public final long getCommentCount() {
        return this.commentCount;
    }

    public final boolean getDirectShowShopDetail() {
        return this.directShowShopDetail;
    }

    public final List<UrlModel> getElasticImages() {
        return this.elasticImages;
    }

    public final String getElasticTitle() {
        return this.elasticTitle;
    }

    public final boolean getEnableImageAnchorZoom() {
        return this.enableImageAnchorZoom;
    }

    public final ExposedComment getExposedComment() {
        return this.exposedComment;
    }

    public final Map<String, String> getExtraLog() {
        return this.extraLog;
    }

    public final Long getFrontCategoryId() {
        return this.frontCategoryId;
    }

    public final String getFrontCategoryName() {
        return this.frontCategoryName;
    }

    public final boolean getJumpToUrl() {
        return this.jumpToUrl;
    }

    public final List<String> getLabels() {
        return this.labels;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final List<HashMap<String, String>> getPersonalInfoList() {
        return this.personalInfoList;
    }

    public final long getPrice() {
        return this.price;
    }

    public final PriceInfo getPriceInfo() {
        return this.priceInfo;
    }

    public final String getProductDetailSchema() {
        return this.productDetailSchema;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final int getPromotionSource() {
        return this.promotionSource;
    }

    public final Long getResourceId() {
        return this.resourceId;
    }

    public final int getSales() {
        return this.sales;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrackParam() {
        return this.trackParam;
    }

    public final PromotionVisitor getVisitor() {
        return this.visitor;
    }

    public final String getLongTitle() {
        if (!TextUtils.isEmpty(this.title)) {
            return this.title;
        }
        return this.elasticTitle;
    }

    public final String getShortTitle() {
        if (TextUtils.isEmpty(this.elasticTitle)) {
            return this.title;
        }
        return this.elasticTitle;
    }

    public SimplePromotion() {
        this.promotionId = "";
        this.productId = "";
        this.title = "";
        this.elasticTitle = "";
        this.cardUrl = "";
        this.elasticImages = CollectionsKt__CollectionsKt.emptyList();
        this.labels = CollectionsKt__CollectionsKt.emptyList();
    }

    public final HashMap<String, String> getPriceTrackerParam() {
        HashMap<String, String> map = new HashMap<>();
        PriceInfo priceInfo = this.priceInfo;
        if (priceInfo != null) {
            map.put("cost_price", String.valueOf(priceInfo.getEffectiveMinPrice()));
            map.put("real_price", String.valueOf(priceInfo.getPrice()));
            map.put("min_sku_price", String.valueOf(priceInfo.getEffectiveMinPrice()));
            map.put("max_sku_price", String.valueOf(priceInfo.getEffectiveMaxPrice()));
        }
        return map;
    }

    public final String getSellingPtInfoStr() throws JSONException {
        List<? extends HashMap<String, String>> list = this.personalInfoList;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                HashMap map = (HashMap) it.next();
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            return arrayList.toString();
        }
        return null;
    }

    public final void setAnchorContent(String str) {
        this.anchorContent = str;
    }

    public final void setBenefitConfig(AnchorBenefitConfig anchorBenefitConfig) {
        this.benefitConfig = anchorBenefitConfig;
    }

    public final void setCardUrl(String str) {
        this.cardUrl = str;
    }

    public final void setCommentArea(String str) {
        this.commentArea = str;
    }

    public final void setCommentCount(long j) {
        this.commentCount = j;
    }

    public final void setDirectShowShopDetail(boolean z) {
        this.directShowShopDetail = z;
    }

    public final void setElasticImages(List<? extends UrlModel> list) {
        this.elasticImages = list;
    }

    public final void setElasticTitle(String str) {
        this.elasticTitle = str;
    }

    public final void setExposedComment(ExposedComment exposedComment) {
        this.exposedComment = exposedComment;
    }

    public final void setExtraLog(Map<String, String> map) {
        this.extraLog = map;
    }

    public final void setJumpToUrl(boolean z) {
        this.jumpToUrl = z;
    }

    public final void setLabels(List<String> list) {
        this.labels = list;
    }

    public final void setMetaParam(String str) {
        this.metaParam = str;
    }

    public final void setPersonalInfoList(List<? extends HashMap<String, String>> list) {
        this.personalInfoList = list;
    }

    public final void setPrice(long j) {
        this.price = j;
    }

    public final void setPriceInfo(PriceInfo priceInfo) {
        this.priceInfo = priceInfo;
    }

    public final void setProductDetailSchema(String str) {
        this.productDetailSchema = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPromotionSource(int i) {
        this.promotionSource = i;
    }

    public final void setResourceId(Long l) {
        this.resourceId = l;
    }

    public final void setSales(int i) {
        this.sales = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTrackParam(String str) {
        this.trackParam = str;
    }

    public final void setVisitor(PromotionVisitor promotionVisitor) {
        this.visitor = promotionVisitor;
    }

    public SimplePromotion(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.promotionId = "";
        this.productId = "";
        this.title = "";
        this.elasticTitle = "";
        this.cardUrl = "";
        this.elasticImages = CollectionsKt__CollectionsKt.emptyList();
        this.labels = CollectionsKt__CollectionsKt.emptyList();
        this.promotionId = parcel.readString();
        this.productId = parcel.readString();
        this.title = parcel.readString();
        this.elasticTitle = parcel.readString();
        this.cardUrl = parcel.readString();
        this.price = parcel.readLong();
        this.sales = parcel.readInt();
        this.promotionSource = parcel.readInt();
        this.elasticImages = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.labels = parcel.createStringArrayList();
        this.visitor = (PromotionVisitor) parcel.readParcelable(PromotionVisitor.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.jumpToUrl = z;
        this.commentArea = parcel.readString();
        this.metaParam = parcel.readString();
        this.schema = parcel.readString();
        this.exposedComment = (ExposedComment) parcel.readParcelable(ExposedComment.class.getClassLoader());
        this.shopId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.cardDisplayAfterTimes = null;
        } else {
            this.cardDisplayAfterTimes = Integer.valueOf(parcel.readInt());
        }
        this.commentCount = parcel.readLong();
        this.benefitConfig = (AnchorBenefitConfig) parcel.readParcelable(AnchorBenefitConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableImageAnchorZoom = z2;
        this.anchorContent = parcel.readString();
        this.personalInfoList = parcel.readArrayList(SimplePromotion.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.resourceId = null;
        } else {
            this.resourceId = Long.valueOf(parcel.readLong());
        }
        this.productDetailSchema = parcel.readString();
        this.priceInfo = (PriceInfo) parcel.readParcelable(PriceInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.frontCategoryId = null;
        } else {
            this.frontCategoryId = Long.valueOf(parcel.readLong());
        }
        this.frontCategoryName = parcel.readString();
        this.categoryDetail = (CategoryDetail) parcel.readParcelable(CategoryDetail.class.getClassLoader());
        this.styleType = parcel.readInt();
        this.trackParam = parcel.readString();
        this.directShowShopDetail = parcel.readByte() != 0;
        this.extraLog = parcel.readHashMap(SimplePromotion.class.getClassLoader());
    }
}
