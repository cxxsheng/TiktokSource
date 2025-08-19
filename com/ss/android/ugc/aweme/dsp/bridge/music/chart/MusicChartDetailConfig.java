package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MusicChartDetailConfig {

    @SerializedName("enterFrom")
    public final String enterFrom;

    @SerializedName("style")
    public final int style;

    private Object[] getObjects() {
        return new Object[]{this.enterFrom, Integer.valueOf(this.style)};
    }

    public final MusicChartDetailConfig copy(String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new MusicChartDetailConfig(enterFrom, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MusicChartDetailConfig) {
            return CheckNpe.checkEqual(((MusicChartDetailConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MusicChartDetailConfig:%s,%s", getObjects());
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final int getStyle() {
        return this.style;
    }

    public MusicChartDetailConfig(String enterFrom, int i) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.enterFrom = enterFrom;
        this.style = i;
    }
}
