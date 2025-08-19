package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class EcomInfo implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("breath_info")
    public final BreathInfo breathInfo;

    @SerializedName("btn_background_color")
    public String btnBackgroundColor;

    @SerializedName("btn_color")
    public String btnColor;

    @SerializedName("ecom_live_pass_through_params")
    public Map<String, ? extends Object> ecomLivePassThroughParams;

    @SerializedName("enter_color")
    public String enterColor;

    @SerializedName("enter_text")
    public String enterText;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, ? extends Object> extra;

    @SerializedName("grade")
    public String grade;

    @SerializedName("is_live")
    public final Boolean isLive;

    @SerializedName("jump_type")
    public int jumpType;

    @SerializedName("live_bcm_params")
    public Map<String, String> liveBcmParams;

    @SerializedName("live_window_style")
    public int liveWindowStyle;

    @SerializedName("log_info")
    public Map<String, String> logInfo;

    @SerializedName("recommend_info")
    public String recommendInfo;

    @SerializedName("recommend_text_ellipsis_index")
    public int recommendTextEllipsisIndex = -1;

    @SerializedName("related_user")
    public RelatedUser relateUser;

    @SerializedName("sales_text")
    public String scalesText;

    @SerializedName("schema")
    public String schema;

    @SerializedName("score")
    public Float score;

    @SerializedName("tags")
    public List<ScoreTags> scoreTags;

    @SerializedName("score_text")
    public String scoreText;

    @SerializedName("shop_area_bcm_params")
    public Map<String, String> shopAreaBcmParams;

    @SerializedName("shop_id")
    public String shopId;

    @SerializedName("shop_logo")
    public UrlModel shopLogo;

    @SerializedName("shop_tags")
    public List<? extends UrlModel> shopTags;

    @SerializedName("shop_text")
    public String shopText;

    @SerializedName("shop_type")
    public int shopType;

    @SerializedName("user_identity")
    public int userIdentity;

    @SerializedName("user_service_info")
    public List<UserService> userServiceInfo;

    public static final class Companion {
    }

    public static final class BreathInfo implements Serializable {

        @SerializedName("icon")
        public final String icon;

        @SerializedName("line_color")
        public final String lineColor;

        @SerializedName("schema")
        public final String schema;

        public final BreathInfo copy(String str, String str2, String str3) {
            return new BreathInfo(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BreathInfo)) {
                return false;
            }
            BreathInfo breathInfo = (BreathInfo) obj;
            return Intrinsics.areEqual(this.icon, breathInfo.icon) && Intrinsics.areEqual(this.lineColor, breathInfo.lineColor) && Intrinsics.areEqual(this.schema, breathInfo.schema);
        }

        public int hashCode() {
            String str = this.icon;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.lineColor;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.schema;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BreathInfo(icon=");
            sb.append(this.icon);
            sb.append(", lineColor=");
            sb.append(this.lineColor);
            sb.append(", schema=");
            sb.append(this.schema);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getIcon() {
            return this.icon;
        }

        public final String getLineColor() {
            return this.lineColor;
        }

        public final String getSchema() {
            return this.schema;
        }

        public BreathInfo(String str, String str2, String str3) {
            this.icon = str;
            this.lineColor = str2;
            this.schema = str3;
        }
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final BreathInfo getBreathInfo() {
        return this.breathInfo;
    }

    public final String getBtnBackgroundColor() {
        return this.btnBackgroundColor;
    }

    public final String getBtnColor() {
        return this.btnColor;
    }

    public final Map<String, Object> getEcomLivePassThroughParams() {
        return this.ecomLivePassThroughParams;
    }

    public final String getEnterColor() {
        return this.enterColor;
    }

    public final String getEnterText() {
        return this.enterText;
    }

    public final Map<String, Object> getExtra() {
        return this.extra;
    }

    public final String getGrade() {
        return this.grade;
    }

    public final int getJumpType() {
        return this.jumpType;
    }

    public final Map<String, String> getLiveBcmParams() {
        return this.liveBcmParams;
    }

    public final int getLiveWindowStyle() {
        return this.liveWindowStyle;
    }

    public final Map<String, String> getLogInfo() {
        return this.logInfo;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final int getRecommendTextEllipsisIndex() {
        return this.recommendTextEllipsisIndex;
    }

    public final RelatedUser getRelateUser() {
        return this.relateUser;
    }

    public final String getScalesText() {
        return this.scalesText;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final Float getScore() {
        return this.score;
    }

    public final List<ScoreTags> getScoreTags() {
        return this.scoreTags;
    }

    public final String getScoreText() {
        return this.scoreText;
    }

    public final Map<String, String> getShopAreaBcmParams() {
        return this.shopAreaBcmParams;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final UrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final List<UrlModel> getShopTags() {
        return this.shopTags;
    }

    public final String getShopText() {
        return this.shopText;
    }

    public final int getShopType() {
        return this.shopType;
    }

    public final int getUserIdentity() {
        return this.userIdentity;
    }

    public final List<UserService> getUserServiceInfo() {
        return this.userServiceInfo;
    }

    public final Boolean isLive() {
        return this.isLive;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setBtnBackgroundColor(String str) {
        this.btnBackgroundColor = str;
    }

    public final void setBtnColor(String str) {
        this.btnColor = str;
    }

    public final void setEcomLivePassThroughParams(Map<String, ? extends Object> map) {
        this.ecomLivePassThroughParams = map;
    }

    public final void setEnterColor(String str) {
        this.enterColor = str;
    }

    public final void setEnterText(String str) {
        this.enterText = str;
    }

    public final void setExtra(Map<String, ? extends Object> map) {
        this.extra = map;
    }

    public final void setGrade(String str) {
        this.grade = str;
    }

    public final void setJumpType(int i) {
        this.jumpType = i;
    }

    public final void setLiveBcmParams(Map<String, String> map) {
        this.liveBcmParams = map;
    }

    public final void setLiveWindowStyle(int i) {
        this.liveWindowStyle = i;
    }

    public final void setLogInfo(Map<String, String> map) {
        this.logInfo = map;
    }

    public final void setRecommendInfo(String str) {
        this.recommendInfo = str;
    }

    public final void setRecommendTextEllipsisIndex(int i) {
        this.recommendTextEllipsisIndex = i;
    }

    public final void setRelateUser(RelatedUser relatedUser) {
        this.relateUser = relatedUser;
    }

    public final void setScalesText(String str) {
        this.scalesText = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setScore(Float f) {
        this.score = f;
    }

    public final void setScoreTags(List<ScoreTags> list) {
        this.scoreTags = list;
    }

    public final void setScoreText(String str) {
        this.scoreText = str;
    }

    public final void setShopAreaBcmParams(Map<String, String> map) {
        this.shopAreaBcmParams = map;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setShopLogo(UrlModel urlModel) {
        this.shopLogo = urlModel;
    }

    public final void setShopTags(List<? extends UrlModel> list) {
        this.shopTags = list;
    }

    public final void setShopText(String str) {
        this.shopText = str;
    }

    public final void setShopType(int i) {
        this.shopType = i;
    }

    public final void setUserIdentity(int i) {
        this.userIdentity = i;
    }

    public final void setUserServiceInfo(List<UserService> list) {
        this.userServiceInfo = list;
    }
}
