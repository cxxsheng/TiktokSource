package com.ss.android.ugc.aweme.music.network.bean;

import X.C2259151DNu;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicCollectionFeedResponse extends BaseResponse {

    @SerializedName("mcf_list")
    public List<C2259151DNu> a;

    @SerializedName("cursor")
    public int b;

    @SerializedName("has_more")
    public int c;

    public final List<C2259151DNu> LJJLIIIJLJLI() {
        return this.a;
    }

    public final int getCursor() {
        return this.b;
    }

    public final boolean isHasMore() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }
}
