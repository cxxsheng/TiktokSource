package com.ss.android.ugc.aweme.ml.feature.producer.time_series;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeatureConfig {

    @SerializedName("producer_name")
    public String producerName = "static";

    @SerializedName("feature_name_list")
    public List<String> featureList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("need_report")
    public boolean needReport = true;

    public final List<String> getFeatureList() {
        return this.featureList;
    }

    public final boolean getNeedReport() {
        return this.needReport;
    }

    public final String getProducerName() {
        return this.producerName;
    }

    public String toString() {
        return super.toString();
    }

    public final void setNeedReport(boolean z) {
        this.needReport = z;
    }

    public final void setFeatureList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.featureList = list;
    }

    public final void setProducerName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.producerName = str;
    }
}
