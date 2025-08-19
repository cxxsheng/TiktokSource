package com.ss.android.ugc.aweme.choosemusic.model;

import X.C1DMJ;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public final class MusicSearchSuggestWordsResponse extends BaseResponse {

    @SerializedName("errno")
    public final int a;

    @SerializedName("msg")
    public final String b;

    @SerializedName("data")
    public final List<C1DMJ> c;

    @SerializedName("log_id")
    public final String d;

    public final List<C1DMJ> getData() {
        return this.c;
    }
}
