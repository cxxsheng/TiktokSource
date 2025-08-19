package com.ss.android.ugc.aweme.search.tag.network.model.request;

import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class SearchLongpressTagRequest implements Serializable {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("gid")
    public String awemeId;

    @SerializedName("frame_time")
    public Integer frameTime;

    @SerializedName("image")
    public TypedOutput imageBytes;
}
