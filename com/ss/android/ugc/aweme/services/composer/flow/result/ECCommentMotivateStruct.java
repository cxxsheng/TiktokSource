package com.ss.android.ugc.aweme.services.composer.flow.result;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes23.dex */
public final class ECCommentMotivateStruct implements Serializable {

    @SerializedName("style")
    public ECCommentMotivateTextStyle style;

    @SerializedName("text")
    public String text;

    public final ECCommentMotivateTextStyle getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    public final void setStyle(ECCommentMotivateTextStyle eCCommentMotivateTextStyle) {
        this.style = eCCommentMotivateTextStyle;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
