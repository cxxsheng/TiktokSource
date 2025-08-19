package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FallbackPage implements Serializable {

    @SerializedName("icon")
    public ECUrlModel icon;

    @SerializedName("show")
    public boolean show;

    @SerializedName("text")
    public String text;

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final String getText() {
        return this.text;
    }

    public final void setIcon(ECUrlModel eCUrlModel) {
        this.icon = eCUrlModel;
    }

    public final void setShow(boolean z) {
        this.show = z;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
