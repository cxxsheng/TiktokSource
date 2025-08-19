package com.ss.android.ugc.aweme.search.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class TranscodeInfo implements Serializable {

    @SerializedName("pattern")
    public final String pattern;

    @SerializedName("url")
    public final String url;

    @SerializedName("xpath")
    public final String xpath;

    public final String getPattern() {
        return this.pattern;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getXpath() {
        return this.xpath;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
