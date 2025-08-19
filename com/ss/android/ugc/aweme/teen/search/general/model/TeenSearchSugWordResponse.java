package com.ss.android.ugc.aweme.teen.search.general.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSearchSugWordResponse extends TeenSearchApiResult {

    @SerializedName("word_list")
    public final List<TeenSugWord> sugWordList;

    public final TeenSearchSugWordResponse copy(List<TeenSugWord> list) {
        return new TeenSearchSugWordResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TeenSearchSugWordResponse) && Intrinsics.areEqual(this.sugWordList, ((TeenSearchSugWordResponse) obj).sugWordList);
    }

    public int hashCode() {
        List<TeenSugWord> list = this.sugWordList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenSearchSugWordResponse(sugWordList=");
        sb.append(this.sugWordList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenSugWord> getSugWordList() {
        return this.sugWordList;
    }

    public TeenSearchSugWordResponse() {
        this(null);
    }

    public TeenSearchSugWordResponse(List<TeenSugWord> list) {
        this.sugWordList = list;
    }
}
