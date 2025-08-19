package com.bytedance.android.shopping.store.repository.dto;

import X.C614780NxB;
import X.C614820NxF;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.store.search.repository.dto.LogPbDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes7.dex */
public final class StoreSearchSugResponseDTO extends CommerceBaseResponse {

    @SerializedName("log_pb")
    public final LogPbDTO logPb;

    @SerializedName("sug_list")
    public final List<C614780NxB> sugList;

    @SerializedName("words_query_record")
    public final C614820NxF wordsQueryRecord;

    public final LogPbDTO getLogPb() {
        return this.logPb;
    }

    public final List<C614780NxB> getSugList() {
        return this.sugList;
    }

    public final C614820NxF getWordsQueryRecord() {
        return this.wordsQueryRecord;
    }
}
