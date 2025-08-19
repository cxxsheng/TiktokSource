package com.ss.android.ugc.aweme.dsp.common.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DspSearchMusicResponse extends LunaBaseResponse {

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public final int hasMore;

    @SerializedName("search_result")
    public final List<SearchResultStruct> searchResultStruct;

    public final DspSearchMusicResponse copy(long j, int i, List<SearchResultStruct> list) {
        return new DspSearchMusicResponse(j, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DspSearchMusicResponse)) {
            return false;
        }
        DspSearchMusicResponse dspSearchMusicResponse = (DspSearchMusicResponse) obj;
        return this.cursor == dspSearchMusicResponse.cursor && this.hasMore == dspSearchMusicResponse.hasMore && Intrinsics.areEqual(this.searchResultStruct, dspSearchMusicResponse.searchResultStruct);
    }

    public int hashCode() {
        long j = this.cursor;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.hasMore) * 31;
        List<SearchResultStruct> list = this.searchResultStruct;
        return i + (list == null ? 0 : list.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DspSearchMusicResponse(cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", searchResultStruct=");
        sb.append(this.searchResultStruct);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final List<SearchResultStruct> getSearchResultStruct() {
        return this.searchResultStruct;
    }

    public DspSearchMusicResponse() {
        this(0L, 0, null);
    }

    public DspSearchMusicResponse(long j, int i, List<SearchResultStruct> list) {
        this.cursor = j;
        this.hasMore = i;
        this.searchResultStruct = list;
    }
}
