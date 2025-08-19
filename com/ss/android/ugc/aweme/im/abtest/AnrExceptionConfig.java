package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes37.dex */
public final class AnrExceptionConfig implements Serializable {

    @SerializedName("anr_level")
    public int anrLevel = 5;

    @SerializedName("anr_report_internal")
    public long anrReportInternal = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    public final int getAnrLevel() {
        return this.anrLevel;
    }

    public final long getAnrReportInternal() {
        return this.anrReportInternal;
    }

    public final void setAnrLevel(int i) {
        this.anrLevel = i;
    }

    public final void setAnrReportInternal(long j) {
        this.anrReportInternal = j;
    }
}
