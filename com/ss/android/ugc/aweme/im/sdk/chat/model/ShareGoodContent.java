package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import X.InterfaceC1745800vQF;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.Locale;

/* loaded from: classes31.dex */
public class ShareGoodContent extends BaseContent {
    public static GetShopGuideInfoResponse shopGuideInfoRecord;

    @SerializedName("avatar")
    public UrlModel avatar;

    @SerializedName("icon")
    public UrlModel brand;

    @SerializedName("push_detail")
    public String commodityType;

    @SerializedName("discount_price")
    public int discountPrice;

    @SerializedName("ecom_share_track_params")
    public String ecomShareTrackParams;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("market_price")
    public int marketPrice;

    @SerializedName("max_price")
    public int maxPrice;

    @SerializedName("min_price")
    public int minPrice;

    @SerializedName("price")
    public long price;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("request_additions")
    public String requestAdditions;

    @SerializedName("sales")
    public long saleCount;

    @SerializedName("shop_guide_id")
    public String shopGuideId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_count")
    public long userCount;

    @SerializedName("user_id")
    public String userId;

    @SerializedName("sec_user_id")
    public String secUserId = "";

    @SerializedName("enter_method")
    public String enterMethod = "click_message";

    public UrlModel getAvatar() {
        return this.avatar;
    }

    public UrlModel getBrand() {
        return this.brand;
    }

    public String getCommodityType() {
        return this.commodityType;
    }

    public int getDiscountPrice() {
        return this.discountPrice;
    }

    public String getEcomShareTrackParams() {
        return this.ecomShareTrackParams;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getItemId() {
        return this.itemId;
    }

    public int getMarketPrice() {
        return this.marketPrice;
    }

    public int getMaxPrice() {
        return this.maxPrice;
    }

    public int getMinPrice() {
        return this.minPrice;
    }

    public long getPrice() {
        return this.price;
    }

    public String getProductId() {
        return this.productId;
    }

    public String getPromotionId() {
        return this.promotionId;
    }

    public String getRequestAdditions() {
        return this.requestAdditions;
    }

    public long getSaleCount() {
        return this.saleCount;
    }

    public String getSecUserId() {
        return this.secUserId;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUserCount() {
        return this.userCount;
    }

    public String getUserId() {
        return this.userId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.format(Locale.getDefault(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f11405c), new Object[0]));
            sb.append(" ");
            sb.append(getTitle());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return String.format(Locale.getDefault(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f11405c), new Object[0]);
        }
        return String.format(Locale.getDefault(), C1740710vI2.LIZJ().getString(R.string.__res_0x7f11405b), getTitle());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("good");
        builder.LJI(getTitle());
        SharePackage sharePackage = new SharePackage(builder);
        Bundle extras = sharePackage.getExtras();
        extras.putSerializable("video_cover", getAvatar());
        extras.putString("user_id", getUserId());
        extras.putString("user_count", String.valueOf(getUserCount()));
        extras.putString("promotion_id", getPromotionId());
        extras.putString("product_id", getProductId());
        extras.putString("commodity_type", getCommodityType());
        GetShopGuideInfoResponse getShopGuideInfoResponse = shopGuideInfoRecord;
        if (getShopGuideInfoResponse != null) {
            extras.putString("shop_guide_id", getShopGuideInfoResponse.getShopGuideId());
        }
        extras.putInt("discount_price", getDiscountPrice());
        extras.putInt("market_price", getMarketPrice());
        extras.putInt("max_price", getMaxPrice());
        extras.putInt("min_price", getMinPrice());
        extras.putLong("price", this.price);
        extras.putLong("sale_count", getSaleCount());
        extras.putSerializable(Constants.PHONE_BRAND, getBrand());
        if (!TextUtils.isEmpty(getSecUserId())) {
            extras.putString("sec_user_id", getSecUserId());
        }
        extras.putString("request_additions", getRequestAdditions());
        if (this.ecomShareTrackParams != null) {
            PlatformAbility.LIZIZ.getShopping().LJJ();
            extras.putString("ecom_share_track_params", this.ecomShareTrackParams);
        }
        extras.putString("item_id", getItemId());
        extras.putString("aweme_id", getItemId());
        return sharePackage;
    }

    public void setAvatar(UrlModel urlModel) {
        this.avatar = urlModel;
    }

    public void setBrand(UrlModel urlModel) {
        this.brand = urlModel;
    }

    public void setCommodityType(String str) {
        this.commodityType = str;
    }

    public void setDiscountPrice(int i) {
        this.discountPrice = i;
    }

    public void setEcomShareTrackParams(String str) {
        this.ecomShareTrackParams = str;
    }

    public void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public void setMarketPrice(int i) {
        this.marketPrice = i;
    }

    public void setMaxPrice(int i) {
        this.maxPrice = i;
    }

    public void setMinPrice(int i) {
        this.minPrice = i;
    }

    public void setPrice(long j) {
        this.price = j;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setPromotionId(String str) {
        this.promotionId = str;
    }

    public void setRequestAdditions(String str) {
        this.requestAdditions = str;
    }

    public void setSaleCount(long j) {
        this.saleCount = j;
    }

    public void setSecUserId(String str) {
        this.secUserId = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserCount(long j) {
        this.userCount = j;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void requestShopGuideId(final InterfaceC1745800vQF interfaceC1745800vQF) {
        CommonNetApiUtil.LIZ.requestShopGuideInfo().subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<GetShopGuideInfoResponse>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent.1
            @Override // io.reactivex.functions.Consumer
            public void accept(GetShopGuideInfoResponse getShopGuideInfoResponse) {
                int i = getShopGuideInfoResponse.status_code;
                if (i == 0) {
                    ShareGoodContent.shopGuideInfoRecord = getShopGuideInfoResponse;
                    interfaceC1745800vQF.LIZ(getShopGuideInfoResponse, 0, null);
                } else {
                    interfaceC1745800vQF.LIZ(null, Integer.valueOf(i), null);
                }
            }
        }, new Consumer<Throwable>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent.2
            @Override // io.reactivex.functions.Consumer
            public void accept(Throwable th) {
                interfaceC1745800vQF.LIZ(null, null, th);
            }
        });
    }

    public static ShareGoodContent fromSharePackage(SharePackage sharePackage) {
        ShareGoodContent shareGoodContent = new ShareGoodContent();
        shareGoodContent.title = sharePackage.getTitle();
        Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
        if (serializable instanceof UrlModel) {
            shareGoodContent.avatar = (UrlModel) serializable;
        }
        String string = sharePackage.getExtras().getString("user_id");
        String string2 = sharePackage.getExtras().getString("sec_user_id");
        int i = sharePackage.getExtras().getInt("user_count");
        String string3 = sharePackage.getExtras().getString("promotion_id");
        String string4 = sharePackage.getExtras().getString("product_id");
        String string5 = sharePackage.getExtras().getString("commodity_type");
        int i2 = sharePackage.getExtras().getInt("discount_price");
        int i3 = sharePackage.getExtras().getInt("market_price");
        int i4 = sharePackage.getExtras().getInt("max_price");
        int i5 = sharePackage.getExtras().getInt("min_price");
        String string6 = sharePackage.getExtras().getString("request_additions");
        String string7 = sharePackage.getExtras().getString("shop_guide_id");
        shareGoodContent.userId = string;
        if (!TextUtils.isEmpty(string2)) {
            shareGoodContent.secUserId = string2;
        }
        shareGoodContent.userCount = i;
        shareGoodContent.promotionId = string3;
        shareGoodContent.productId = string4;
        shareGoodContent.commodityType = string5;
        shareGoodContent.type = 0;
        shareGoodContent.discountPrice = i2;
        shareGoodContent.marketPrice = i3;
        shareGoodContent.maxPrice = i4;
        shareGoodContent.minPrice = i5;
        shareGoodContent.price = sharePackage.getExtras().getLong("price");
        shareGoodContent.requestAdditions = string6;
        Bundle extras = sharePackage.getExtras();
        PlatformAbility.LIZIZ.getShopping().LJJ();
        shareGoodContent.ecomShareTrackParams = extras.getString("ecom_share_track_params");
        shareGoodContent.itemId = sharePackage.getExtras().getString("aweme_id");
        Serializable serializable2 = sharePackage.getExtras().getSerializable(Constants.PHONE_BRAND);
        if (serializable2 instanceof UrlModel) {
            shareGoodContent.brand = (UrlModel) serializable2;
        }
        shareGoodContent.saleCount = sharePackage.getExtras().getLong("sale_count");
        shareGoodContent.shopGuideId = string7;
        return shareGoodContent;
    }
}
