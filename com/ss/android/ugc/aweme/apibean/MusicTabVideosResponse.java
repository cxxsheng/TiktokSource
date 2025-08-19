package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class MusicTabVideosResponse extends BaseResponse {

    @SerializedName("cursor")
    public int a;

    @SerializedName("has_more")
    public boolean b = true;

    @SerializedName("aweme_list")
    public List<TagAweme> c = new ArrayList();
}
