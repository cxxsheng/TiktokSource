package com.ss.android.ugc.aweme.teen.search.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public final class TeenSearchGuessWordResponseControlGroup extends BaseResponse {

    @SerializedName("data")
    public final List<Object> a;

    @SerializedName("errno")
    public final int b;

    @SerializedName("msg")
    public final String c;

    @SerializedName("log_id")
    public final String d;

    public TeenSearchGuessWordResponseControlGroup() {
        this(null, 0, null, null);
    }

    public TeenSearchGuessWordResponseControlGroup(List<Object> list, int i, String str, String str2) {
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = str2;
    }
}
