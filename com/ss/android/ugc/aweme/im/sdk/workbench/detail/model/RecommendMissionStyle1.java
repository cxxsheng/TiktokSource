package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes18.dex */
public final class RecommendMissionStyle1 implements Serializable {

    @SerializedName("attribute_title")
    public String attributeTitle;

    @SerializedName("attribute_value")
    public String attributeValue;

    @SerializedName("button_name")
    public String buttonName;

    @SerializedName("desc")
    public String desc;

    @SerializedName("jump_schema")
    public String jumpSchema;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getAttributeTitle() {
        return this.attributeTitle;
    }

    public final String getAttributeValue() {
        return this.attributeValue;
    }

    public final String getButtonName() {
        return this.buttonName;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getJumpSchema() {
        return this.jumpSchema;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAttributeTitle(String str) {
        this.attributeTitle = str;
    }

    public final void setAttributeValue(String str) {
        this.attributeValue = str;
    }

    public final void setButtonName(String str) {
        this.buttonName = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setJumpSchema(String str) {
        this.jumpSchema = str;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
