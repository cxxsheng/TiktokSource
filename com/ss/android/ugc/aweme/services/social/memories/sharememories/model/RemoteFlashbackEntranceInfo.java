package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class RemoteFlashbackEntranceInfo extends BaseResponse {

    @SerializedName("cover_uri")
    public final String coverUrl;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("topic_list")
    public final ArrayList<MemoriesThemeVideoServerInfo> themeVideoInfo;

    @SerializedName("version")
    public final Integer version;

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final ArrayList<MemoriesThemeVideoServerInfo> getThemeVideoInfo() {
        return this.themeVideoInfo;
    }

    public final Integer getVersion() {
        return this.version;
    }
}
