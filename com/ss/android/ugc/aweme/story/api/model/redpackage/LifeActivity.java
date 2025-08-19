package com.ss.android.ugc.aweme.story.api.model.redpackage;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.story.api.model.redpackage.common.AdStruct;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class LifeActivity implements Serializable {

    @SerializedName("ad")
    public AdStruct ad;

    @SerializedName("card")
    public int cardType;

    public AdStruct getAd() {
        return this.ad;
    }

    public int getCardType() {
        return this.cardType;
    }

    public void setAd(AdStruct adStruct) {
        this.ad = adStruct;
    }

    public void setCardType(int i) {
        this.cardType = i;
    }
}
