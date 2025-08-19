package com.ss.android.ugc.aweme.usercenter.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes30.dex */
public final class UserCenterReportParams implements Serializable {

    @SerializedName("color_ring")
    public ColorRingIdlModel colorRing;

    public final ColorRingIdlModel getColorRing() {
        return this.colorRing;
    }

    public UserCenterReportParams() {
        this(null);
    }

    public final void setColorRing(ColorRingIdlModel colorRingIdlModel) {
        this.colorRing = colorRingIdlModel;
    }

    public UserCenterReportParams(ColorRingIdlModel colorRingIdlModel) {
        this.colorRing = colorRingIdlModel;
    }
}
