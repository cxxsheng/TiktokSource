package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes29.dex */
public final class RecommendQuestion implements Serializable {

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("question")
    public String question;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("type")
    public Integer type;

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setQuestion(String str) {
        this.question = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }
}
