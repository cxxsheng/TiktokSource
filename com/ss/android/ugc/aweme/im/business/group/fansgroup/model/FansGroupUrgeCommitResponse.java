package com.ss.android.ugc.aweme.im.business.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* loaded from: classes54.dex */
public final class FansGroupUrgeCommitResponse extends BaseResponse {

    @SerializedName("index")
    public int a;

    @SerializedName("texts")
    public List<String> b;

    @SerializedName("avatar_thumb")
    public UrlModel e;

    @SerializedName("urge_member_count")
    public final int g;

    @SerializedName("index_text")
    public String c = "";

    @SerializedName("cur_urge_cycle_id")
    public String d = "";

    @SerializedName("subtitle_text")
    public String f = "";
}
