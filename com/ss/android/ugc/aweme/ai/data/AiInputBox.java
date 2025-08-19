package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes45.dex */
public final class AiInputBox {

    @SerializedName("place_holder_words")
    public final String placeHolderWords;

    @SerializedName("show_status")
    public final Integer showStatus;

    public final String getPlaceHolderWords() {
        return this.placeHolderWords;
    }

    public final Integer getShowStatus() {
        return this.showStatus;
    }

    public AiInputBox() {
        this(null, null);
    }

    public AiInputBox(Integer num, String str) {
        this.showStatus = num;
        this.placeHolderWords = str;
    }
}
