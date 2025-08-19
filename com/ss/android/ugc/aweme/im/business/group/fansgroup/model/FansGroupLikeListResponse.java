package com.ss.android.ugc.aweme.im.business.group.fansgroup.model;

import X.C555550Ljq;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes33.dex */
public final class FansGroupLikeListResponse extends BaseResponse {

    @SerializedName("next_cursor")
    public final long b;

    @SerializedName("total")
    public final int c;

    @SerializedName("user_list")
    public List<C555550Ljq> e;

    @SerializedName("has_more")
    public final boolean a = true;

    @SerializedName("reply_text")
    public final String d = "";

    @SerializedName("item_id")
    public String f = "";

    public final long LJJLIIIJLJLI() {
        return this.b;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final boolean getHasMore() {
        return this.a;
    }

    public final int getTotal() {
        return this.c;
    }

    public final List<C555550Ljq> getUserList() {
        return this.e;
    }
}
