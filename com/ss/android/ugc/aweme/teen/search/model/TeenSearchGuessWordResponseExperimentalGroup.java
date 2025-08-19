package com.ss.android.ugc.aweme.teen.search.model;

import X.C0BKD;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import java.util.List;

/* loaded from: classes22.dex */
public final class TeenSearchGuessWordResponseExperimentalGroup extends TeenSearchApiResult {

    @SerializedName("word_list")
    public final List<C0BKD> a;

    public final List<C0BKD> getWordList() {
        return this.a;
    }

    public TeenSearchGuessWordResponseExperimentalGroup() {
        this(null);
    }

    public TeenSearchGuessWordResponseExperimentalGroup(List<C0BKD> list) {
        this.a = list;
    }
}
