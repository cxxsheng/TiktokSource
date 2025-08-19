package com.ss.android.ugc.aweme.commercialize.coupon.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class CouponInfo extends BaseResponse implements Serializable {

    @SerializedName("abbr_condition")
    public String abbrCondition;

    @SerializedName("activity_id")
    public int activityId;

    @SerializedName("can_rate")
    public int canRate;

    @SerializedName("codabar_image_url")
    public String codabarImageUrl;

    @SerializedName("code")
    public String code;

    @SerializedName("code_id")
    public String codeId;

    @SerializedName("condition")
    public String condition;

    @SerializedName("coupon_id")
    public int couponId;

    @SerializedName("coupon_source")
    public int couponSource;

    @SerializedName("coupon_type")
    public int couponType;

    @SerializedName("create_time")
    public String createTime;

    @SerializedName("desc")
    public String desc;

    @SerializedName("detail_url")
    public String detailUrl;

    @SerializedName("group")
    public String group;

    @SerializedName("head_image_url")
    public UrlModel headImageUrl;

    @SerializedName("hint_text")
    public String hintText;

    @SerializedName("is_default_head_image")
    public boolean isDefaultHeadImage;

    @SerializedName("left_count")
    public int leftCount;

    @SerializedName("logo_image_url")
    public UrlModel logoImageUrl;

    @SerializedName("sec_uid")
    public String mSecUid;

    @SerializedName("merchant_name")
    public String merchantName;

    @SerializedName("notification")
    public String notification;

    @SerializedName("object_type")
    public int objectType;

    @SerializedName("pay_type")
    public int payType;

    @SerializedName("poi_list")
    public List<String> poiList;

    @SerializedName("qrcode_url")
    public UrlModel qrCodeUrl;

    @SerializedName("redeem_count")
    public int redeemCount;

    @SerializedName("service_tel")
    public String serviceTel;

    @SerializedName("status")
    public int status;

    @SerializedName("store_page_link")
    public String storePageLink;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("use_page_link")
    public String usePageLink;

    @SerializedName("user_id")
    public Long userId;

    @SerializedName("valid_date_text")
    public String validDateText;

    @SerializedName("valid_end")
    public String validEnd;

    @SerializedName("valid_poi_id")
    public String validPoiId;

    @SerializedName("valid_poi_name")
    public String validPoiName;

    @SerializedName("valid_start")
    public String validStart;

    @SerializedName("valid_text")
    public String validText;

    public String getAbbrCondition() {
        return this.abbrCondition;
    }

    public int getActivityId() {
        return this.activityId;
    }

    public String getCodabarImageUrl() {
        return this.codabarImageUrl;
    }

    public String getCode() {
        return this.code;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getCondition() {
        return this.condition;
    }

    public int getCouponId() {
        return this.couponId;
    }

    public int getCouponSource() {
        return this.couponSource;
    }

    public int getCouponType() {
        return this.couponType;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public String getGroup() {
        return this.group;
    }

    public UrlModel getHeadImageUrl() {
        return this.headImageUrl;
    }

    public int getLeftCount() {
        return this.leftCount;
    }

    public UrlModel getLogoImageUrl() {
        return this.logoImageUrl;
    }

    public String getMerchantName() {
        return this.merchantName;
    }

    public String getNotification() {
        return this.notification;
    }

    public int getPayType() {
        return this.payType;
    }

    public List<String> getPoiList() {
        return this.poiList;
    }

    public UrlModel getQrCodeUrl() {
        return this.qrCodeUrl;
    }

    public int getRedeemCount() {
        return this.redeemCount;
    }

    public String getSecUid() {
        return this.mSecUid;
    }

    public String getServiceTel() {
        return this.serviceTel;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStorePageLink() {
        return this.storePageLink;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUsePageLink() {
        return this.usePageLink;
    }

    public Long getUserId() {
        return this.userId;
    }

    public String getValidEnd() {
        return this.validEnd;
    }

    public String getValidStart() {
        return this.validStart;
    }

    public String getValidText() {
        return this.validText;
    }

    public boolean isDefaultHeadImage() {
        return this.isDefaultHeadImage;
    }

    public boolean canCouponRate() {
        if (this.canRate == 1 && !TextUtils.isEmpty(this.validPoiId) && !TextUtils.isEmpty(this.validPoiName)) {
            return true;
        }
        return false;
    }

    public void setAbbrCondition(String str) {
        this.abbrCondition = str;
    }

    public void setActivityId(int i) {
        this.activityId = i;
    }

    public void setCodabarImageUrl(String str) {
        this.codabarImageUrl = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setCondition(String str) {
        this.condition = str;
    }

    public void setCouponId(int i) {
        this.couponId = i;
    }

    public void setCouponSource(int i) {
        this.couponSource = i;
    }

    public void setCouponType(int i) {
        this.couponType = i;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setDefaultHeadImage(boolean z) {
        this.isDefaultHeadImage = z;
    }

    public void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public void setGroup(String str) {
        this.group = str;
    }

    public void setHeadImageUrl(UrlModel urlModel) {
        this.headImageUrl = urlModel;
    }

    public void setLeftCount(int i) {
        this.leftCount = i;
    }

    public void setLogoImageUrl(UrlModel urlModel) {
        this.logoImageUrl = urlModel;
    }

    public void setMerchantName(String str) {
        this.merchantName = str;
    }

    public void setNotification(String str) {
        this.notification = str;
    }

    public void setPoiList(List<String> list) {
        this.poiList = list;
    }

    public void setQrCodeUrl(UrlModel urlModel) {
        this.qrCodeUrl = urlModel;
    }

    public void setRedeemCount(int i) {
        this.redeemCount = i;
    }

    public void setSecUid(String str) {
        this.mSecUid = str;
    }

    public void setServiceTel(String str) {
        this.serviceTel = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setStorePageLink(String str) {
        this.storePageLink = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUsePageLink(String str) {
        this.usePageLink = str;
    }

    public void setUserId(Long l) {
        this.userId = l;
    }

    public void setValidEnd(String str) {
        this.validEnd = str;
    }

    public void setValidStart(String str) {
        this.validStart = str;
    }
}
