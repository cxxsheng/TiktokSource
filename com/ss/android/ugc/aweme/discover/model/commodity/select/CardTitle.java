package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.TextConfig;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CardTitle implements Serializable {

    @SerializedName("pic_config")
    public final PicConfig picConfig;

    @SerializedName("text_config")
    public final TextConfig textConfig;

    public final PicConfig getPicConfig() {
        return this.picConfig;
    }

    public final TextConfig getTextConfig() {
        return this.textConfig;
    }
}
