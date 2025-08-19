package com.ss.android.ugc.aweme.poi.model.feed;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public class PoiBannerExtraStruct implements Serializable {

    @SerializedName("wuhan_epidemic_extra")
    public PoiBannerWuHanEpidemicExtraStruct wuhanEpidemicExtra;

    public PoiBannerWuHanEpidemicExtraStruct getWuhanEpidemicExtra() {
        return this.wuhanEpidemicExtra;
    }

    public void setWuhanEpidemicExtra(PoiBannerWuHanEpidemicExtraStruct poiBannerWuHanEpidemicExtraStruct) {
        this.wuhanEpidemicExtra = poiBannerWuHanEpidemicExtraStruct;
    }
}
