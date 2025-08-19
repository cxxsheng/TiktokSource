package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class Sug {

    @SerializedName("sug_words")
    public final String sugWords;

    public final String getSugWords() {
        return this.sugWords;
    }

    public Sug() {
        this(null);
    }

    public Sug(String str) {
        this.sugWords = str;
    }
}
