package com.ss.android.ugc.aweme.lvideo;

import X.InterfaceC2383809Fp;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.longvideo.TheaterGuide;
import java.util.List;

/* loaded from: classes45.dex */
public final class EntTheaterBlockStruct implements InterfaceC2383809Fp {

    @SerializedName("block_id")
    public String blockId;

    @SerializedName("block_title")
    public String blockTitle;

    @SerializedName("block_type")
    public Integer blockType;

    @SerializedName("history_has_more")
    public boolean historyHasMore;

    @SerializedName("item_list")
    public List<EntItemStruct> itemList;
    public LogPbBean logPb;

    @SerializedName("theater_guide")
    public final TheaterGuide theaterGuide;

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getBlockTitle() {
        return this.blockTitle;
    }

    public final Integer getBlockType() {
        return this.blockType;
    }

    public final boolean getHistoryHasMore() {
        return this.historyHasMore;
    }

    public final List<EntItemStruct> getItemList() {
        return this.itemList;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final TheaterGuide getTheaterGuide() {
        return this.theaterGuide;
    }

    public final void setBlockId(String str) {
        this.blockId = str;
    }

    public final void setBlockTitle(String str) {
        this.blockTitle = str;
    }

    public final void setBlockType(Integer num) {
        this.blockType = num;
    }

    public final void setHistoryHasMore(boolean z) {
        this.historyHasMore = z;
    }

    public final void setItemList(List<EntItemStruct> list) {
        this.itemList = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }
}
