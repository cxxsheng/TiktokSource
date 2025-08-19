package com.ss.android.ugc.aweme.helper.imagex;

import X.C1886750z5a;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public final class ImageUrlTransformConfig implements Serializable {
    public static final C1886750z5a Companion = new Object() { // from class: X.0z5a
    };
    public static final long serialVersionUID = 1;

    @SerializedName("rules")
    public List<ImageUrlTransformRule> rules;

    @SerializedName("rules_version")
    public String rulesVersion;

    public final List<ImageUrlTransformRule> getRules() {
        return this.rules;
    }

    public final String getRulesVersion() {
        return this.rulesVersion;
    }

    public final void setRules(List<ImageUrlTransformRule> list) {
        this.rules = list;
    }

    public final void setRulesVersion(String str) {
        this.rulesVersion = str;
    }
}
