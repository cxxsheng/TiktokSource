package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes18.dex */
public final class ToolTipInfoStruct {

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("notification")
    public String notification;

    @SerializedName("url_schema")
    public String urlSchema;

    public final String LIZ() {
        return this.buttonText;
    }

    public final String LIZIZ() {
        return this.notification;
    }

    public final String LIZJ() {
        return this.urlSchema;
    }
}
