package com.ss.android.ugc.aweme.lab.model.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class IdeaList extends BaseResponse {

    @SerializedName("ideas")
    public final Idea[] a;

    public final Idea[] LJJLIIIJLJLI() {
        return this.a;
    }

    public IdeaList() {
        this(null);
    }

    public IdeaList(Idea[] ideaArr) {
        this.a = ideaArr;
    }
}
