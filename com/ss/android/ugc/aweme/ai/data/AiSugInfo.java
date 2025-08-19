package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes45.dex */
public final class AiSugInfo {

    @SerializedName("sug_list")
    public final List<Sug> sugList;

    public final List<Sug> getSugList() {
        return this.sugList;
    }

    public AiSugInfo() {
        this(null);
    }

    public AiSugInfo(List<Sug> list) {
        this.sugList = list;
    }
}
