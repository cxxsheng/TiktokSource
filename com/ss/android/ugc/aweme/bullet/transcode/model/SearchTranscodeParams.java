package com.ss.android.ugc.aweme.bullet.transcode.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class SearchTranscodeParams implements Serializable {

    @SerializedName("pd")
    public String pd = "";

    @SerializedName("search_id")
    public String searchId = "";

    @SerializedName("search_result_id")
    public String searchResultId = "";

    public final String getPd() {
        return this.pd;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSearchResultId() {
        return this.searchResultId;
    }

    public String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setPd(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pd = str;
    }

    public final void setSearchId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchId = str;
    }

    public final void setSearchResultId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchResultId = str;
    }
}
