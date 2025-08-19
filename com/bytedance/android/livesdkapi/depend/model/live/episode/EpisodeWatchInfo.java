package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EpisodeWatchInfo extends FlexModelBase<IEpisodeWatchInfo> implements IEpisodeWatchInfo {

    @SerializedName("count")
    public String count;

    @SerializedName("count_with_backup")
    public String countWithBackup;

    @SerializedName("desc")
    public String desc;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeWatchInfo
    public String getCount() {
        return this.count;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeWatchInfo
    public String getCountWithBackup() {
        return this.countWithBackup;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeWatchInfo
    public String getDesc() {
        return this.desc;
    }

    public EpisodeWatchInfo() {
        super(IEpisodeWatchInfo.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"desc\":\"");
        sb.append(this.desc);
        sb.append("\", \"count\":\"");
        sb.append(this.count);
        sb.append("\"}");
        return StringBuilderCache.release(sb);
    }

    public void setCount(String str) {
        this.count = str;
    }

    public void setCountWithBackup(String str) {
        this.countWithBackup = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }
}
