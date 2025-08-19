package com.ss.android.ugc.aweme.detail.olympics;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;

/* loaded from: classes2.dex */
public final class OlympicStruct extends BatchDetailList {

    @SerializedName("offset")
    public Integer a = 0;

    @SerializedName("has_more")
    public Boolean b = Boolean.TRUE;

    public final Boolean getHasMore() {
        return this.b;
    }

    public final Integer getOffset() {
        return this.a;
    }

    public final void setHasMore(Boolean bool) {
        this.b = bool;
    }

    public final void setOffset(Integer num) {
        this.a = num;
    }
}
