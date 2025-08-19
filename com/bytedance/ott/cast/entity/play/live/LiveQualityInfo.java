package com.bytedance.ott.cast.entity.play.live;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes34.dex */
public final class LiveQualityInfo {

    @SerializedName("support_quality_list")
    public List<LiveQualityDetail> LIZ = new ArrayList();

    @SerializedName("target_quality_key")
    public String LIZIZ = "";

    public final List<LiveQualityDetail> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ(List<LiveQualityDetail> list) {
        this.LIZ = list;
    }

    public final void setTargetQualityKey(String str) {
        this.LIZIZ = str;
    }
}
