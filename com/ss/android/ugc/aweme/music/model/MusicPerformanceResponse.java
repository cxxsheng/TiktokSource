package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public final class MusicPerformanceResponse extends BaseResponse {

    @SerializedName("cursor")
    public String cursor;

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("performance_info_list")
    public List<MusicPerformanceStruct> list;

    public final String LJJLIIIJLJLI() {
        return this.cursor;
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final List<MusicPerformanceStruct> getList() {
        return this.list;
    }

    public final boolean hasMore() {
        Integer num = this.hasMore;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void LJJLIIIJLLLLLLLZ(String str) {
        this.cursor = str;
    }

    public final void setHasMore(boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        this.hasMore = Integer.valueOf(i);
    }
}
