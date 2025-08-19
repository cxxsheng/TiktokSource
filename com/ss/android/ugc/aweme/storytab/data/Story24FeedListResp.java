package com.ss.android.ugc.aweme.storytab.data;

import X.C01NC;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.UserItem;
import com.ss.android.ugc.aweme.useritem.bean.UserItemResponse;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes17.dex */
public final class Story24FeedListResp extends BaseResponse {

    @SerializedName("data")
    public List<? extends Aweme> a;

    @SerializedName("has_more")
    public boolean b;

    @SerializedName("max_timestamp")
    public long c;

    @SerializedName("min_timestamp")
    public long d;

    @SerializedName("level")
    public Integer e = 0;
    public UserItemResponse f;

    public final long LJJLIIIJLJLI() {
        return this.d;
    }

    public final List<Aweme> getAwemeList() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public final List<UserItem> LJJLIIIJLLLLLLLZ() {
        List<C01NC> listLJJLIIIJLJLI;
        C01NC c01nc;
        List<UserItem> listLIZ;
        UserItemResponse userItemResponse = this.f;
        if (userItemResponse != null && (listLJJLIIIJLJLI = userItemResponse.LJJLIIIJLJLI()) != null && (c01nc = (C01NC) CollectionsKt___CollectionsKt.firstOrNull((List) listLJJLIIIJLJLI)) != null && (listLIZ = c01nc.LIZ()) != null) {
            return CollectionsKt___CollectionsKt.filterNotNull(listLIZ);
        }
        return null;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.a = list;
    }

    public final void setHasMore(boolean z) {
        this.b = false;
    }
}
