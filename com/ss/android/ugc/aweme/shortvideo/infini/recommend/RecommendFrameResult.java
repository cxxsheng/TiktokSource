package com.ss.android.ugc.aweme.shortvideo.infini.recommend;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes10.dex */
public final class RecommendFrameResult implements Serializable {

    @SerializedName("cloud_feature")
    public String cloudFeature;

    @SerializedName("content_understanding_key")
    public String contentUnderstandingKey;

    @SerializedName("local_algorithm_uri")
    public String localAlgorithmUri;

    @SerializedName("local_feature")
    public String localFeature;

    @SerializedName("server_algorithm_uri")
    public String serverAlgorithmUri;

    public final String getCloudFeature() {
        return this.cloudFeature;
    }

    public final String getContentUnderstandingKey() {
        return this.contentUnderstandingKey;
    }

    public final String getLocalAlgorithmUri() {
        return this.localAlgorithmUri;
    }

    public final String getLocalFeature() {
        return this.localFeature;
    }

    public final String getServerAlgorithmUri() {
        return this.serverAlgorithmUri;
    }

    public final void setCloudFeature(String str) {
        this.cloudFeature = str;
    }

    public final void setContentUnderstandingKey(String str) {
        this.contentUnderstandingKey = str;
    }

    public final void setLocalAlgorithmUri(String str) {
        this.localAlgorithmUri = str;
    }

    public final void setLocalFeature(String str) {
        this.localFeature = str;
    }

    public final void setServerAlgorithmUri(String str) {
        this.serverAlgorithmUri = str;
    }
}
