package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NewStickerItemList extends BaseResponse {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("cursor_from")
    public int cursorFrom;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("effect")
    public List<NewFaceSticker> stickers;

    public final NewStickerItemList copy(long j, int i, List<NewFaceSticker> list, LogPbBean logPbBean, int i2) {
        return new NewStickerItemList(j, i, list, logPbBean, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewStickerItemList)) {
            return false;
        }
        NewStickerItemList newStickerItemList = (NewStickerItemList) obj;
        return this.cursor == newStickerItemList.cursor && this.hasMore == newStickerItemList.hasMore && Intrinsics.areEqual(this.stickers, newStickerItemList.stickers) && Intrinsics.areEqual(this.logPb, newStickerItemList.logPb) && this.cursorFrom == newStickerItemList.cursorFrom;
    }

    public int hashCode() {
        long j = this.cursor;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.hasMore) * 31;
        List<NewFaceSticker> list = this.stickers;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        return ((iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0)) * 31) + this.cursorFrom;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStickerItemList(cursor=");
        sb.append(this.cursor);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", stickers=");
        sb.append(this.stickers);
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append(", cursorFrom=");
        sb.append(this.cursorFrom);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getCursorFrom() {
        return this.cursorFrom;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final List<NewFaceSticker> getStickers() {
        return this.stickers;
    }

    public NewStickerItemList() {
        this(0L, 0, null, null, 0);
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setCursorFrom(int i) {
        this.cursorFrom = i;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setStickers(List<NewFaceSticker> list) {
        this.stickers = list;
    }

    public NewStickerItemList(long j, int i, List<NewFaceSticker> list, LogPbBean logPbBean, int i2) {
        this.cursor = j;
        this.hasMore = i;
        this.stickers = list;
        this.logPb = logPbBean;
        this.cursorFrom = i2;
    }
}
