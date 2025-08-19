package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class NoticeTemplate implements Serializable {

    @SerializedName("lang")
    public String language;

    @SerializedName("text")
    public String text;

    public final String getLanguage() {
        return this.language;
    }

    public final String getText() {
        return this.text;
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
