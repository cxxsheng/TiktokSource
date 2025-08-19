package com.bytedance.ies.ugc.aweme.book.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes33.dex */
public final class InterestLabelFetchResponse extends CommonResponse {

    @SerializedName("labels")
    public List<Object> a;

    public InterestLabelFetchResponse() {
        this(new ArrayList());
    }

    public InterestLabelFetchResponse(List<Object> list) {
        this.a = list;
    }
}
