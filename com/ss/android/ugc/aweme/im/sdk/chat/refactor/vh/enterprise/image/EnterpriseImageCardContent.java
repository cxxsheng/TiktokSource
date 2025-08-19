package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.image;

import X.C575730MbI;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.image.MicroAppInfoModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public final class EnterpriseImageCardContent extends EnterpriseIMBaseContent {

    @SerializedName("awe_type")
    public int aweType;

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("cover_url")
    public String coveUrl;

    @SerializedName("link_url")
    public String linkUrl;

    @SerializedName("micro_app_info")
    public MicroAppInfoModel microAppInfo;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final int getAweType() {
        return this.aweType;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final String getCoveUrl() {
        return this.coveUrl;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final MicroAppInfoModel getMicroAppInfo() {
        return this.microAppInfo;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.pushDetail;
        if (str == null) {
            return "";
        }
        return str;
    }

    public EnterpriseImageCardContent() {
        this(0, null, null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent
    public C575730MbI fromIMContent() {
        return new C575730MbI(this.title, this.coveUrl, this.linkUrl, this.microAppInfo);
    }

    public final void setAweType(int i) {
        this.aweType = i;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setCoveUrl(String str) {
        this.coveUrl = str;
    }

    public final void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public final void setMicroAppInfo(MicroAppInfoModel microAppInfoModel) {
        this.microAppInfo = microAppInfoModel;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public EnterpriseImageCardContent(int i, String str, String str2, String str3, String str4, String str5, MicroAppInfoModel microAppInfoModel) {
        this.aweType = i;
        this.pushDetail = str;
        this.title = str2;
        this.coveUrl = str3;
        this.linkUrl = str4;
        this.cardId = str5;
        this.microAppInfo = microAppInfoModel;
    }
}
