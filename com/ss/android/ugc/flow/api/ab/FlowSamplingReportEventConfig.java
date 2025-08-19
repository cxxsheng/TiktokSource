package com.ss.android.ugc.flow.api.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FlowSamplingReportEventConfig {

    @SerializedName("close_report_event_set")
    public final List<String> closeReportEvents;

    @SerializedName("enable_close_frequent_event_report")
    public final boolean enableCloseFrequentlyReportEvent;

    @SerializedName("enable_sampling_report")
    public final boolean enableSamplingReport;

    @SerializedName("preset_sampling_event_set")
    public final List<String> presetSamplingEvents;

    @SerializedName("sampling_rate")
    public final int presetSamplingRate;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.enableSamplingReport), Boolean.valueOf(this.enableCloseFrequentlyReportEvent), Integer.valueOf(this.presetSamplingRate), this.presetSamplingEvents, this.closeReportEvents};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlowSamplingReportEventConfig) {
            return CheckNpe.checkEqual(((FlowSamplingReportEventConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlowSamplingReportEventConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final List<String> getCloseReportEvents() {
        return this.closeReportEvents;
    }

    public final boolean getEnableCloseFrequentlyReportEvent() {
        return this.enableCloseFrequentlyReportEvent;
    }

    public final boolean getEnableSamplingReport() {
        return this.enableSamplingReport;
    }

    public final List<String> getPresetSamplingEvents() {
        return this.presetSamplingEvents;
    }

    public final int getPresetSamplingRate() {
        return this.presetSamplingRate;
    }

    public FlowSamplingReportEventConfig() {
        this(false, false, 0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public FlowSamplingReportEventConfig(boolean z, boolean z2, int i, List<String> presetSamplingEvents, List<String> closeReportEvents) {
        Intrinsics.checkNotNullParameter(presetSamplingEvents, "presetSamplingEvents");
        Intrinsics.checkNotNullParameter(closeReportEvents, "closeReportEvents");
        this.enableSamplingReport = z;
        this.enableCloseFrequentlyReportEvent = z2;
        this.presetSamplingRate = i;
        this.presetSamplingEvents = presetSamplingEvents;
        this.closeReportEvents = closeReportEvents;
    }
}
