package com.ss.android.ugc.aweme.video.local;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;

/* loaded from: classes47.dex */
public class LocalVideoUrlModel extends VideoUrlModel {

    @SerializedName("author_id")
    public String authorId;

    @SerializedName("create_time_2")
    public long createTime2 = System.currentTimeMillis();

    @SerializedName("local_path")
    public String localPath;

    public String getLocalPath() {
        return this.localPath;
    }

    public LocalVideoUrlModel() {
    }

    public LocalVideoUrlModel(String str) {
        setSourceId(str);
    }
}
