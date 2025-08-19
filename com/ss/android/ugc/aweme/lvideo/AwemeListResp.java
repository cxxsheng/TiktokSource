package com.ss.android.ugc.aweme.lvideo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes14.dex */
public final class AwemeListResp extends PageResponse {

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }
}
