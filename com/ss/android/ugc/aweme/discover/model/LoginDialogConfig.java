package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class LoginDialogConfig implements Serializable {

    @SerializedName("button_text")
    public String buttonText = "";

    @SerializedName("title_text")
    public String titleText = "";

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final void setButtonText(String str) {
        this.buttonText = str;
    }

    public final void setTitleText(String str) {
        this.titleText = str;
    }
}
