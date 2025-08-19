package com.bytedance.ies.ugc.aweme.learning.model;

import X.C0X6E;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class InterestLabelFetchResponse extends CommonResponse {

    @SerializedName("labels")
    public List<C0X6E> a;

    public final List<C0X6E> LJJLIIIJLJLI() {
        return this.a;
    }

    public InterestLabelFetchResponse() {
        this(new ArrayList());
    }

    public InterestLabelFetchResponse(List<C0X6E> list) {
        this.a = list;
    }
}
