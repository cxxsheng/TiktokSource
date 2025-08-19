package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class ShareInfo implements Serializable {

    @SerializedName("life_share_ext")
    public String lifeShareExt;

    public String getLifeShareExt() {
        return this.lifeShareExt;
    }

    public void setLifeShareExt(String str) {
        this.lifeShareExt = str;
    }
}
