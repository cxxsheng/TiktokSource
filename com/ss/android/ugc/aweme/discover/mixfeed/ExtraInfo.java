package com.ss.android.ugc.aweme.discover.mixfeed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ExtraInfo implements Serializable {

    @SerializedName("hide_words")
    public String hideWords;

    public final String getHideWords() {
        return this.hideWords;
    }

    public final void setHideWords(String str) {
        this.hideWords = str;
    }
}
