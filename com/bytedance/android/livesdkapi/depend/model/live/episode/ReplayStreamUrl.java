package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ReplayStreamUrl extends FlexModelBase<IReplayStreamUrl> implements IReplayStreamUrl {

    @SerializedName("default_resolution_key")
    public String defaultResolutionKey;

    @SerializedName("play_align_offset")
    public long playAlignOffset;

    @SerializedName("stream_addr_list")
    public List<StreamAddr> streamAddrList;

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class StreamAddr extends FlexModelBase<IStreamAddr> implements IStreamAddr {

        @SerializedName("resolution_key")
        public String resolutionKey;

        @SerializedName("resolution_name")
        public String resolutionName;

        @SerializedName("tsl_pull_url")
        public String tslPullUrl;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStreamAddr
        public String getResolutionKey() {
            return this.resolutionKey;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStreamAddr
        public String getResolutionName() {
            return this.resolutionName;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStreamAddr
        public String getTslPullUrl() {
            return this.tslPullUrl;
        }

        public StreamAddr() {
            super(IStreamAddr.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStreamAddr
        public void setResolutionKey(String str) {
            this.resolutionKey = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStreamAddr
        public void setResolutionName(String str) {
            this.resolutionName = str;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStreamAddr
        public void setTslPullUrl(String str) {
            this.tslPullUrl = str;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IReplayStreamUrl
    public String getDefaultResolutionKey() {
        return this.defaultResolutionKey;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IReplayStreamUrl
    public long getPlayAlignOffset() {
        return this.playAlignOffset;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IReplayStreamUrl
    public List<StreamAddr> getStreamAddrList() {
        return this.streamAddrList;
    }

    public ReplayStreamUrl() {
        super(IReplayStreamUrl.class);
    }
}
