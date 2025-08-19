package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public final class PoiTradeGoodsCommentAnchorTags implements Serializable {

    @SerializedName("btm_stand_data")
    public final String btmStandData;

    @SerializedName("entry")
    public final CommentEntryStruct commentEntry;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("minor_tags")
    public final List<PoiAnchorContentStruct> minorTags;

    @SerializedName("anchor_suffix")
    public final PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix;

    public final String getBtmStandData() {
        return this.btmStandData;
    }

    public final CommentEntryStruct getCommentEntry() {
        return this.commentEntry;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final List<PoiAnchorContentStruct> getMinorTags() {
        return this.minorTags;
    }

    public final PoiTradeGoodsLifeCommentAnchorSuffix getTradeGoodsCommentAnchorSuffix() {
        return this.tradeGoodsCommentAnchorSuffix;
    }

    public PoiTradeGoodsCommentAnchorTags() {
        this(null, null, null, null, null);
    }

    public PoiTradeGoodsCommentAnchorTags(List<PoiAnchorContentStruct> list, CommentEntryStruct commentEntryStruct, String str, PoiTradeGoodsLifeCommentAnchorSuffix poiTradeGoodsLifeCommentAnchorSuffix, String str2) {
        this.minorTags = list;
        this.commentEntry = commentEntryStruct;
        this.logExtra = str;
        this.tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeCommentAnchorSuffix;
        this.btmStandData = str2;
    }
}
