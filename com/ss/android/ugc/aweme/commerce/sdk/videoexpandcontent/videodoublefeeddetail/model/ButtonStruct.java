package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes19.dex */
public final class ButtonStruct implements Serializable {

    @SerializedName("colors")
    public final List<String> btnColors = new ArrayList();

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName("btn_url")
    public final String btnUrl;

    public final List<String> getBtnColors() {
        return this.btnColors;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getBtnUrl() {
        return this.btnUrl;
    }
}
