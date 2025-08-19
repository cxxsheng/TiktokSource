package com.ss.android.ugc.aweme.im.service.model.mango;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class MangoClickInfo implements Serializable {

    @SerializedName("after_click_button_text")
    public String afterClickButtonText;

    @SerializedName("clicked_button_disable")
    public String clickedButtonDisable;

    @SerializedName("close_page")
    public boolean closePage;

    @SerializedName("no_snack_bar")
    public boolean hideSnackBar;

    @SerializedName("is_lynx_update_button")
    public String isLynxUpdateButton;

    @SerializedName("lynx_update_verify_key")
    public String lynxUpdateVerifyKey;

    @SerializedName("need_half_float")
    public boolean needHalfFloat;

    @SerializedName("need_with_text")
    public boolean needWithText;

    @SerializedName("request")
    public String request;

    @SerializedName("request_extra")
    public String requestExtra;

    @SerializedName("request_scene")
    public String requestScene;

    @SerializedName("open_schema")
    public String schema;

    @SerializedName("need_enter_con")
    public boolean needEnter = true;

    @SerializedName("with_text_click_enter_half")
    public boolean needHalfFloatAfterSendMessage = true;

    public final String getAfterClickButtonText() {
        return this.afterClickButtonText;
    }

    public final String getClickedButtonDisable() {
        return this.clickedButtonDisable;
    }

    public final boolean getClosePage() {
        return this.closePage;
    }

    public final boolean getHideSnackBar() {
        return this.hideSnackBar;
    }

    public final String getLynxUpdateVerifyKey() {
        return this.lynxUpdateVerifyKey;
    }

    public final boolean getNeedEnter() {
        return this.needEnter;
    }

    public final boolean getNeedHalfFloat() {
        return this.needHalfFloat;
    }

    public final boolean getNeedHalfFloatAfterSendMessage() {
        return this.needHalfFloatAfterSendMessage;
    }

    public final boolean getNeedWithText() {
        return this.needWithText;
    }

    public final String getRequest() {
        return this.request;
    }

    public final String getRequestExtra() {
        return this.requestExtra;
    }

    public final String getRequestScene() {
        return this.requestScene;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String isLynxUpdateButton() {
        return this.isLynxUpdateButton;
    }

    public final void setAfterClickButtonText(String str) {
        this.afterClickButtonText = str;
    }

    public final void setClickedButtonDisable(String str) {
        this.clickedButtonDisable = str;
    }

    public final void setClosePage(boolean z) {
        this.closePage = z;
    }

    public final void setHideSnackBar(boolean z) {
        this.hideSnackBar = z;
    }

    public final void setLynxUpdateButton(String str) {
        this.isLynxUpdateButton = str;
    }

    public final void setLynxUpdateVerifyKey(String str) {
        this.lynxUpdateVerifyKey = str;
    }

    public final void setNeedEnter(boolean z) {
        this.needEnter = z;
    }

    public final void setNeedHalfFloat(boolean z) {
        this.needHalfFloat = z;
    }

    public final void setNeedHalfFloatAfterSendMessage(boolean z) {
        this.needHalfFloatAfterSendMessage = z;
    }

    public final void setNeedWithText(boolean z) {
        this.needWithText = z;
    }

    public final void setRequest(String str) {
        this.request = str;
    }

    public final void setRequestExtra(String str) {
        this.requestExtra = str;
    }

    public final void setRequestScene(String str) {
        this.requestScene = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
