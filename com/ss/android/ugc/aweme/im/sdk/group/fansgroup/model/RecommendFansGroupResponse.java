package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C1836580xmf;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes45.dex */
public final class RecommendFansGroupResponse extends BaseResponse {

    @SerializedName("recommend_group_list")
    public final List<C1836580xmf> a;

    public final List<C1836580xmf> getGroupList() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list ");
        sb.append(this.a);
        sb.append(' ');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
