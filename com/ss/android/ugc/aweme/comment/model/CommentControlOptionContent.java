package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class CommentControlOptionContent implements Serializable {

    @SerializedName("button_content")
    public String buttonContent;

    @SerializedName("window_content")
    public String windowContent;

    @SerializedName("window_title")
    public String windowTitle;

    public final String getButtonContent() {
        return this.buttonContent;
    }

    public final String getWindowContent() {
        return this.windowContent;
    }

    public final String getWindowTitle() {
        return this.windowTitle;
    }

    public final void setButtonContent(String str) {
        this.buttonContent = str;
    }

    public final void setWindowContent(String str) {
        this.windowContent = str;
    }

    public final void setWindowTitle(String str) {
        this.windowTitle = str;
    }
}
