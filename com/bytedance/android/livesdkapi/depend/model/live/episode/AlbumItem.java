package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class AlbumItem {

    @SerializedName("episode")
    public Episode episode;

    @SerializedName("is_hide")
    public boolean isHide;

    @SerializedName("is_playing")
    public boolean isPlaying;

    @SerializedName("room")
    public IRoom room;

    @SerializedName("item_type")
    public int type;
}
