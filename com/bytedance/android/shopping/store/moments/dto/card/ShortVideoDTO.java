package com.bytedance.android.shopping.store.moments.dto.card;

import X.C604900NhF;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ShortVideoDTO implements Serializable, QModel {

    @SerializedName("biz_extra")
    public Map<String, String> bizExtra;

    @SerializedName("feed_data")
    public String feedData;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("moment_id_str")
    public String momentIdStr;

    @SerializedName("moment_time")
    public String momentTime;

    @SerializedName("moment_type")
    public int momentType;

    @SerializedName("product")
    public C604900NhF product;

    @SerializedName("title_text")
    public String titleText;
    public final int momentId = hashCode();

    @SerializedName("auto_play")
    public boolean autoPlay = true;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 1;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final Map<String, String> getBizExtra() {
        return this.bizExtra;
    }

    public final String getFeedData() {
        return this.feedData;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final int getMomentId() {
        return this.momentId;
    }

    public final String getMomentIdStr() {
        return this.momentIdStr;
    }

    public final String getMomentTime() {
        return this.momentTime;
    }

    public final int getMomentType() {
        return this.momentType;
    }

    public final C604900NhF getProduct() {
        return this.product;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setBizExtra(Map<String, String> map) {
        this.bizExtra = map;
    }

    public final void setFeedData(String str) {
        this.feedData = str;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setMomentIdStr(String str) {
        this.momentIdStr = str;
    }

    public final void setMomentTime(String str) {
        this.momentTime = str;
    }

    public final void setMomentType(int i) {
        this.momentType = i;
    }

    public final void setProduct(C604900NhF c604900NhF) {
        this.product = c604900NhF;
    }

    public final void setTitleText(String str) {
        this.titleText = str;
    }
}
