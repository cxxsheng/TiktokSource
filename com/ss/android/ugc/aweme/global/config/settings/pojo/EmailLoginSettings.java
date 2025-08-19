package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EmailLoginSettings {

    @SerializedName("domain_recommendation")
    public List<String> domainRecommendation = new ArrayList();

    public List<String> getDomainRecommendation() {
        return this.domainRecommendation;
    }
}
