package com.bytedance.bdp.service.plug.event.applog.timeline;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BizPathModel {

    @SerializedName("default_get_params")
    public Set<String> defaultGetParams;

    @SerializedName("default_match_params")
    public JSONObject defaultMatchParams;

    @SerializedName("use_high_sample")
    public boolean useHighSample;

    @SerializedName("valid_time_duration")
    public long validTimeDuration = 900000;

    @SerializedName("client_sample_rate")
    public double clientSampleRate = 1.0d;

    @SerializedName("match_type")
    public String matchType = MatchType.ORDER.getValue();

    @SerializedName("default_index_params")
    public Set<String> defaultIndexParams = new HashSet();

    @SerializedName("additional_common_params")
    public Set<String> additionalCommonParams = SetsKt__SetsKt.emptySet();

    @SerializedName("stages")
    public ArrayList<StagesModel> stages = new ArrayList<>();

    public final Set<String> getAdditionalCommonParams() {
        return this.additionalCommonParams;
    }

    public final double getClientSampleRate() {
        return this.clientSampleRate;
    }

    public final Set<String> getDefaultGetParams() {
        return this.defaultGetParams;
    }

    public final Set<String> getDefaultIndexParams() {
        return this.defaultIndexParams;
    }

    public final JSONObject getDefaultMatchParams() {
        return this.defaultMatchParams;
    }

    public final String getMatchType() {
        return this.matchType;
    }

    public final ArrayList<StagesModel> getStages() {
        return this.stages;
    }

    public final boolean getUseHighSample() {
        return this.useHighSample;
    }

    public final long getValidTimeDuration() {
        return this.validTimeDuration;
    }

    public final void setClientSampleRate(double d) {
        this.clientSampleRate = d;
    }

    public final void setDefaultGetParams(Set<String> set) {
        this.defaultGetParams = set;
    }

    public final void setDefaultMatchParams(JSONObject jSONObject) {
        this.defaultMatchParams = jSONObject;
    }

    public final void setUseHighSample(boolean z) {
        this.useHighSample = z;
    }

    public final void setValidTimeDuration(long j) {
        this.validTimeDuration = j;
    }

    public final void setAdditionalCommonParams(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.additionalCommonParams = set;
    }

    public final void setDefaultIndexParams(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.defaultIndexParams = set;
    }

    public final void setMatchType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.matchType = str;
    }

    public final void setStages(ArrayList<StagesModel> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.stages = arrayList;
    }
}
