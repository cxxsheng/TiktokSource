package com.ss.android.ugc.aweme.search.smart.common.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class PitayaCommonFeature implements Serializable {

    @SerializedName("doc_feature")
    public List<PitayaDocFeature> docFeature;

    @SerializedName("session_feature")
    public String sessionFeature;

    public final List<PitayaDocFeature> getDocFeature() {
        return this.docFeature;
    }

    public final String getSessionFeature() {
        return this.sessionFeature;
    }

    public final void setDocFeature(List<PitayaDocFeature> list) {
        this.docFeature = list;
    }

    public final void setSessionFeature(String str) {
        this.sessionFeature = str;
    }
}
