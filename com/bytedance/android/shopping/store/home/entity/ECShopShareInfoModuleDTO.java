package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECShopShareInfoModuleDTO implements Serializable {

    @SerializedName("animation_style")
    public Integer animationStyle;

    @SerializedName("bubble_dismiss_time")
    public Long bubbleDismissTime;

    @SerializedName("bubble_max_show_times")
    public Long bubbleMaxShowTimes;

    @SerializedName("bubble_text")
    public String bubbleText;

    @SerializedName("icon")
    public ECUrlModel icon;

    @SerializedName("share_qr_code_style")
    public Integer shareQrCodeStyle;

    public final Integer getAnimationStyle() {
        return this.animationStyle;
    }

    public final Long getBubbleDismissTime() {
        return this.bubbleDismissTime;
    }

    public final Long getBubbleMaxShowTimes() {
        return this.bubbleMaxShowTimes;
    }

    public final String getBubbleText() {
        return this.bubbleText;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final Integer getShareQrCodeStyle() {
        return this.shareQrCodeStyle;
    }

    public final void setAnimationStyle(Integer num) {
        this.animationStyle = num;
    }

    public final void setBubbleDismissTime(Long l) {
        this.bubbleDismissTime = l;
    }

    public final void setBubbleMaxShowTimes(Long l) {
        this.bubbleMaxShowTimes = l;
    }

    public final void setBubbleText(String str) {
        this.bubbleText = str;
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setShareQrCodeStyle(Integer num) {
        this.shareQrCodeStyle = num;
    }
}
