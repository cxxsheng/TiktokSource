package com.ss.android.ugc.aweme.discover.hotspot.detail;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;

/* loaded from: classes2.dex */
public final class ArticleStruct extends BaseResponse {

    @SerializedName("author_avatar")
    public UrlStruct c;

    @SerializedName("img_urls")
    public List<UrlStruct> e;

    @SerializedName("group_id")
    public String a = "";

    @SerializedName("author_name")
    public String b = "";

    @SerializedName("text")
    public String d = "";
}
