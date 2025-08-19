package com.ss.android.ugc.aweme.shortvideo.edit;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes30.dex */
public class MicroAppModel implements Serializable {

    @SerializedName("appId")
    public String appId;

    @SerializedName("appName")
    public String appName;

    @SerializedName("appTitle")
    public String appTitle;

    @SerializedName("appUrl")
    public String appUrl;

    @SerializedName("businessType")
    public int businessType;

    @SerializedName("canMoveMiniAppToFront")
    public boolean canMoveMiniAppToFront;

    @SerializedName("cardCode")
    public String cardCode;

    @SerializedName("cardImage")
    public String cardImage;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("enterPosition")
    public String enterPosition;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("schema")
    public String schema;

    public String getAnchorTitle() {
        return this.appTitle;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getAppTitle() {
        return this.appTitle;
    }

    public String getAppUrl() {
        return this.appUrl;
    }

    public int getBusinessType() {
        return this.businessType;
    }

    public String getCardCode() {
        return this.cardCode;
    }

    public String getCardImage() {
        return this.cardImage;
    }

    public String getDescription() {
        return this.description;
    }

    public String getEnterPosition() {
        return this.enterPosition;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getSchema() {
        return this.schema;
    }

    public boolean isCanMoveMiniAppToFront() {
        return this.canMoveMiniAppToFront;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setAppTitle(String str) {
        this.appTitle = str;
    }

    public void setAppUrl(String str) {
        this.appUrl = str;
    }

    public void setBusinessType(int i) {
        this.businessType = i;
    }

    public void setCanMoveMiniAppToFront(boolean z) {
        this.canMoveMiniAppToFront = z;
    }

    public void setCardCode(String str) {
        this.cardCode = str;
    }

    public void setCardImage(String str) {
        this.cardImage = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setEnterPosition(String str) {
        this.enterPosition = str;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setSchema(String str) {
        this.schema = str;
    }
}
