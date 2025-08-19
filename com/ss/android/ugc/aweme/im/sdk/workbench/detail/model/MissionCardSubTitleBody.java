package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class MissionCardSubTitleBody implements Serializable {

    @SerializedName("red_text")
    public String redText;

    @SerializedName("text")
    public String text;

    public final String getRedText() {
        return this.redText;
    }

    public final String getText() {
        return this.text;
    }

    public final void setRedText(String str) {
        this.redText = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
