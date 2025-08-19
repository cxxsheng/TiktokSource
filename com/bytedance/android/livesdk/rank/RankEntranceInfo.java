package com.bytedance.android.livesdk.rank;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.RankEnterInfo")
/* loaded from: classes51.dex */
public class RankEntranceInfo {

    @SerializedName("default_rank_infos")
    public List<RankEntranceSingleInfo> defaultPages;

    @SerializedName("customized_default_rank_infos")
    public List<RankEntranceSingleInfo> defaultPagesNoShop;

    @SerializedName("period_remaining_second")
    public long deltaTime;

    @SerializedName("display_ktv_rank")
    public boolean displayKtv;

    @SerializedName("hidden_enter")
    public boolean hiddenEntrance;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("rank_infos")
    public List<RankEntranceSingleInfo> rankPages;

    @SerializedName("rank_infos_without_shop")
    public List<RankEntranceSingleInfo> rankPagesNoShop;

    public List<RankEntranceSingleInfo> getDefaultPages() {
        return this.defaultPages;
    }

    public long getDeltaTime() {
        return this.deltaTime;
    }

    public ImageModel getIcon() {
        return this.icon;
    }

    public List<RankEntranceSingleInfo> getRankPages() {
        return this.rankPages;
    }

    public List<RankEntranceSingleInfo> getRankPagesNoShop() {
        return this.rankPagesNoShop;
    }

    public boolean isDisplayKtv() {
        return this.displayKtv;
    }

    public boolean isHiddenEntrance() {
        return this.hiddenEntrance;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankEntranceInfo{rankPages=");
        sb.append(this.rankPages);
        sb.append(", rankPagesNoShop=");
        sb.append(this.rankPagesNoShop);
        sb.append(", defaultPages=");
        sb.append(this.defaultPages);
        sb.append(", deltaTime=");
        sb.append(this.deltaTime);
        sb.append(", hiddenEntrance=");
        sb.append(this.hiddenEntrance);
        sb.append(", displayKtv=");
        sb.append(this.displayKtv);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDefaultPages(List<RankEntranceSingleInfo> list) {
        this.defaultPages = list;
    }

    public void setDeltaTime(long j) {
        this.deltaTime = j;
    }

    public void setDisplayKtv(boolean z) {
        this.displayKtv = z;
    }

    public void setHiddenEntrance(boolean z) {
        this.hiddenEntrance = z;
    }

    public void setIcon(ImageModel imageModel) {
        this.icon = imageModel;
    }

    public void setRankPages(List<RankEntranceSingleInfo> list) {
        this.rankPages = list;
    }

    public void setRankPagesNoShop(List<RankEntranceSingleInfo> list) {
        this.rankPagesNoShop = list;
    }
}
