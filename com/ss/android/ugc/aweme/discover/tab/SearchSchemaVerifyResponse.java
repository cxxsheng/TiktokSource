package com.ss.android.ugc.aweme.discover.tab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;

/* loaded from: classes20.dex */
public final class SearchSchemaVerifyResponse extends SearchApiResult {

    @SerializedName("code")
    public int a;

    @SerializedName("msg")
    public String b;

    @SerializedName("feedback_schema")
    public String c;

    public final int getCode() {
        return this.a;
    }

    public final String getFeedbackSchema() {
        return this.c;
    }

    public final String getMsg() {
        return this.b;
    }
}
