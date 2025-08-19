package com.ss.android.ugc.aweme.lvideo.theater.model;

import X.InterfaceC2383809Fp;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes45.dex */
public class BlockBeanInfo implements InterfaceC2383809Fp {

    @SerializedName("block_id")
    public final String blockId;

    @SerializedName("name")
    public final String blockName;

    @SerializedName("block_style")
    public final int blockStyle;

    @SerializedName("block_type")
    public final int blockType;

    @SerializedName("history_has_more")
    public final boolean historyHasMore;

    @SerializedName("block_item_list")
    public final List<BlockItem> items;
    public LogPbBean logPb;

    @SerializedName("lynx_info")
    public LynxInfo lynxInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("use_lynx")
    public final Boolean useLynx;

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getBlockName() {
        return this.blockName;
    }

    public final int getBlockStyle() {
        return this.blockStyle;
    }

    public final int getBlockType() {
        return this.blockType;
    }

    public final boolean getHistoryHasMore() {
        return this.historyHasMore;
    }

    public final List<BlockItem> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final LynxInfo getLynxInfo() {
        return this.lynxInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getUseLynx() {
        return this.useLynx;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setLynxInfo(LynxInfo lynxInfo) {
        this.lynxInfo = lynxInfo;
    }
}
