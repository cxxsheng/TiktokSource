package com.ss.android.ugc.aweme.lvideo.filter.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import com.ss.ugc.aweme.AlbumInfoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes45.dex */
public final class FilterResultResponse extends LVTBaseResponse {

    @SerializedName("album_list")
    public List<AlbumInfoStruct> a = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("offset")
    public Integer b = 0;

    @SerializedName("ma_offset")
    public Integer c = 0;

    @SerializedName("has_more")
    public Boolean d = Boolean.FALSE;

    public final Integer LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<AlbumInfoStruct> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final Boolean getHasMore() {
        return this.d;
    }

    public final Integer getOffset() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse
    public final int getDataCount() {
        List<AlbumInfoStruct> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
