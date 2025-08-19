package com.ss.android.ugc.aweme.sticker.prop.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes22.dex */
public class StickerPropAwemeList extends BaseResponse {

    @SerializedName("aweme_list")
    public List<Aweme> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public int c;

    @SerializedName("rid")
    public String d;

    @SerializedName("log_pb")
    public LogPbBean e;

    @SerializedName("is_top")
    public boolean f;

    public final long getCursor() {
        return this.b;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final List<Aweme> getItems() {
        return this.a;
    }
}
