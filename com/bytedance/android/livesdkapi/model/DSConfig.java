package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* loaded from: classes52.dex */
public final class DSConfig {

    @SerializedName("ds_enable")
    public final boolean LIZ = true;

    @SerializedName("right_card_opt")
    public final boolean LIZIZ = true;

    @SerializedName("count")
    public final int LIZJ = 2;

    @SerializedName("duration")
    public final long LIZLLL = PageSessionHandleDelay.DEFAULT;

    public final int getCount() {
        return this.LIZJ;
    }

    public final boolean getDsEnable() {
        return this.LIZ;
    }

    public final long getDuration() {
        return this.LIZLLL;
    }

    public final boolean getRightCardOPt() {
        return this.LIZIZ;
    }
}
