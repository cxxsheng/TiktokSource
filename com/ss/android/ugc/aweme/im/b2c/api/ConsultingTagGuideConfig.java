package com.ss.android.ugc.aweme.im.b2c.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class ConsultingTagGuideConfig implements Serializable {

    @SerializedName("tag_tip_gif_url")
    public String gifUrl;

    public final String getGifUrl() {
        return this.gifUrl;
    }

    public final void setGifUrl(String str) {
        this.gifUrl = str;
    }
}
