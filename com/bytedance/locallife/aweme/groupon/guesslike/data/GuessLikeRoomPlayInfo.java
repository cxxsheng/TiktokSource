package com.bytedance.locallife.aweme.groupon.guesslike.data;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.LiveStringJsonAdapterFactory;

/* loaded from: classes17.dex */
public final class GuessLikeRoomPlayInfo {

    @SerializedName("live_rawdata")
    @JsonAdapter(LiveStringJsonAdapterFactory.class)
    public IRoom liveRawdata;

    public final IRoom getLiveRawdata() {
        return this.liveRawdata;
    }

    public final void setLiveRawdata(IRoom iRoom) {
        this.liveRawdata = iRoom;
    }
}
