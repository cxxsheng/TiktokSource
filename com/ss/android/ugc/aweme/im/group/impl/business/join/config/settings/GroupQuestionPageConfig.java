package com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupQuestionPageConfig implements Serializable {

    @SerializedName("cancel_btn_text")
    public String cancelBtnText;

    @SerializedName("confirm_btn_text")
    public String confirmBtnText;

    @SerializedName("main_title")
    public String mainTitle;

    @SerializedName("max_input_length")
    public Integer maxInputLength;

    @SerializedName("place_holder_text")
    public String placeHolderText;

    public final String getCancelBtnText() {
        return this.cancelBtnText;
    }

    public final String getConfirmBtnText() {
        return this.confirmBtnText;
    }

    public final String getMainTitle() {
        return this.mainTitle;
    }

    public final Integer getMaxInputLength() {
        return this.maxInputLength;
    }

    public final String getPlaceHolderText() {
        return this.placeHolderText;
    }

    public final void setCancelBtnText(String str) {
        this.cancelBtnText = str;
    }

    public final void setConfirmBtnText(String str) {
        this.confirmBtnText = str;
    }

    public final void setMainTitle(String str) {
        this.mainTitle = str;
    }

    public final void setMaxInputLength(Integer num) {
        this.maxInputLength = num;
    }

    public final void setPlaceHolderText(String str) {
        this.placeHolderText = str;
    }
}
