package com.ss.android.ugc.aweme.discover.mixfeed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class RiskWarning implements Serializable {

    @SerializedName("text")
    public String text;

    public final String getText() {
        return this.text;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
