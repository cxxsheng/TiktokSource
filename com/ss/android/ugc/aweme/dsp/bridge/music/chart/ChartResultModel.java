package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ChartResultModel {

    @SerializedName("cacheList")
    public List<ChartAwemeModel> cacheList;

    @SerializedName("cacheMusic")
    public ChartMusicModel cacheMusic;

    @SerializedName("hasMore")
    public Boolean hasMore;

    @SerializedName("sessionId")
    public String sessionId;

    @SerializedName("version")
    public String version;

    public final ChartResultModel copy(String str, ChartMusicModel chartMusicModel, List<ChartAwemeModel> list, Boolean bool, String str2) {
        return new ChartResultModel(str, chartMusicModel, list, bool, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChartResultModel)) {
            return false;
        }
        ChartResultModel chartResultModel = (ChartResultModel) obj;
        return Intrinsics.areEqual(this.sessionId, chartResultModel.sessionId) && Intrinsics.areEqual(this.cacheMusic, chartResultModel.cacheMusic) && Intrinsics.areEqual(this.cacheList, chartResultModel.cacheList) && Intrinsics.areEqual(this.hasMore, chartResultModel.hasMore) && Intrinsics.areEqual(this.version, chartResultModel.version);
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ChartMusicModel chartMusicModel = this.cacheMusic;
        int iHashCode2 = (iHashCode + (chartMusicModel == null ? 0 : chartMusicModel.hashCode())) * 31;
        List<ChartAwemeModel> list = this.cacheList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.hasMore;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.version;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChartResultModel(sessionId=");
        sb.append(this.sessionId);
        sb.append(", cacheMusic=");
        sb.append(this.cacheMusic);
        sb.append(", cacheList=");
        sb.append(this.cacheList);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ChartAwemeModel> getCacheList() {
        return this.cacheList;
    }

    public final ChartMusicModel getCacheMusic() {
        return this.cacheMusic;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setCacheList(List<ChartAwemeModel> list) {
        this.cacheList = list;
    }

    public final void setCacheMusic(ChartMusicModel chartMusicModel) {
        this.cacheMusic = chartMusicModel;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public ChartResultModel(String str, ChartMusicModel chartMusicModel, List<ChartAwemeModel> list, Boolean bool, String str2) {
        this.sessionId = str;
        this.cacheMusic = chartMusicModel;
        this.cacheList = list;
        this.hasMore = bool;
        this.version = str2;
    }
}
