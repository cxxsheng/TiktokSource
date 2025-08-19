package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes51.dex */
public class MoreSpectacular {

    @SerializedName("background_colors")
    public List<String> colors;

    @SerializedName("desc")
    public String desc;

    @SerializedName("episodes")
    public List<AlbumItem> episodes;

    @SerializedName("extension_type")
    public long extensionType;

    @SerializedName("more_entry_list")
    public List<MoreEntry> moreEntryList;

    @SerializedName("more_seasons")
    public MoreSeason moreSeason;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("total")
    public long total;
}
