package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes34.dex */
public class EpisodeGroup {

    @SerializedName("info_list")
    public List<Episode> episodes;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public ReplayListExtra extra;

    @SerializedName("type_name")
    public String groupName;
}
