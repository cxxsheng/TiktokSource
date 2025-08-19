package com.ss.android.ugc.aweme.tools.external.recentdelete.network;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RecentDeleteAwemeList extends BaseResponse {

    @SerializedName("total_count")
    public int a;

    @SerializedName("aweme_list")
    public List<Aweme> b;

    @SerializedName("id_expire_map")
    public Map<String, Long> c;

    @SerializedName("has_more")
    public Integer d;

    @SerializedName("next_cursor")
    public String e = "";

    public final List<Aweme> getAwemeList() {
        return this.b;
    }

    public final Integer getHasMore() {
        return this.d;
    }

    public final String getNextCursor() {
        return this.e;
    }

    public final int getTotalCount() {
        return this.a;
    }

    public final boolean isHasMore() {
        Integer num = this.d;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.b = list;
    }

    public final void setHasMore(Integer num) {
        this.d = num;
    }

    public final void setTotalCount(int i) {
        this.a = i;
    }

    public final void setNextCursor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }
}
