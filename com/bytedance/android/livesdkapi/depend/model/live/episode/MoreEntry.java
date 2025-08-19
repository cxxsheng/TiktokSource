package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes51.dex */
public class MoreEntry {

    @SerializedName("batch_size")
    public long batchSize;

    @SerializedName("background_colors")
    public List<String> colors;

    @SerializedName("desc")
    public String desc;

    @SerializedName("display_type")
    public long displayType;

    @SerializedName("episode_ids")
    public List<Long> episodeIds;

    @SerializedName("episode_ids_str")
    public List<String> episodeIdsStr;

    @SerializedName("episodes")
    public List<AlbumItem> episodes;

    @SerializedName("extension_type")
    public long extensionType;

    @SerializedName("second_title")
    public String secondTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("total")
    public long total;
}
