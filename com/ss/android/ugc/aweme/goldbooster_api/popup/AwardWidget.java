package com.ss.android.ugc.aweme.goldbooster_api.popup;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class AwardWidget extends BaseWidget {

    @SerializedName("prefix_text")
    public final Text prefixText;

    @SerializedName("tag")
    public final Tag tag;

    @SerializedName("text")
    public final Text text;

    public final Text getPrefixText() {
        return this.prefixText;
    }

    public final Tag getTag() {
        return this.tag;
    }

    public final Text getText() {
        return this.text;
    }

    public AwardWidget() {
        this(null, null, null);
    }

    public AwardWidget(Text text, Text text2, Tag tag) {
        super(null);
        this.prefixText = text;
        this.text = text2;
        this.tag = tag;
    }
}
