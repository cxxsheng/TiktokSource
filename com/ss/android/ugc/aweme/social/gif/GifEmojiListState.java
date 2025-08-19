package com.ss.android.ugc.aweme.social.gif;

import X.C0DWW;
import X.InterfaceC2361011HNo;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GifEmojiListState implements State {
    public final String awemeId;
    public final String awemeText;
    public final String awemeTitle;
    public final String awemeUid;
    public final String commentId;
    public final String commentText;
    public final String commentUid;
    public final int cursor;
    public final boolean hasMore;
    public final String keyword;
    public final ListState<GifEmoji, Payload> listState;
    public final LogPbBean logPb;
    public final List<GifEmoji> refreshGifEmojiList;
    public final InterfaceC2361011HNo requestProxy;
    public final String source;

    public final GifEmojiListState copy(String keyword, String awemeId, String source, InterfaceC2361011HNo interfaceC2361011HNo, String awemeUid, String awemeTitle, String awemeText, List<GifEmoji> refreshGifEmojiList, boolean z, LogPbBean logPbBean, int i, String commentId, String commentUid, String commentText, ListState<GifEmoji, Payload> listState) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(awemeUid, "awemeUid");
        Intrinsics.checkNotNullParameter(awemeTitle, "awemeTitle");
        Intrinsics.checkNotNullParameter(awemeText, "awemeText");
        Intrinsics.checkNotNullParameter(refreshGifEmojiList, "refreshGifEmojiList");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentUid, "commentUid");
        Intrinsics.checkNotNullParameter(commentText, "commentText");
        Intrinsics.checkNotNullParameter(listState, "listState");
        return new GifEmojiListState(keyword, awemeId, source, interfaceC2361011HNo, awemeUid, awemeTitle, awemeText, refreshGifEmojiList, z, logPbBean, i, commentId, commentUid, commentText, listState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GifEmojiListState)) {
            return false;
        }
        GifEmojiListState gifEmojiListState = (GifEmojiListState) obj;
        return Intrinsics.areEqual(this.keyword, gifEmojiListState.keyword) && Intrinsics.areEqual(this.awemeId, gifEmojiListState.awemeId) && Intrinsics.areEqual(this.source, gifEmojiListState.source) && Intrinsics.areEqual(this.requestProxy, gifEmojiListState.requestProxy) && Intrinsics.areEqual(this.awemeUid, gifEmojiListState.awemeUid) && Intrinsics.areEqual(this.awemeTitle, gifEmojiListState.awemeTitle) && Intrinsics.areEqual(this.awemeText, gifEmojiListState.awemeText) && Intrinsics.areEqual(this.refreshGifEmojiList, gifEmojiListState.refreshGifEmojiList) && this.hasMore == gifEmojiListState.hasMore && Intrinsics.areEqual(this.logPb, gifEmojiListState.logPb) && this.cursor == gifEmojiListState.cursor && Intrinsics.areEqual(this.commentId, gifEmojiListState.commentId) && Intrinsics.areEqual(this.commentUid, gifEmojiListState.commentUid) && Intrinsics.areEqual(this.commentText, gifEmojiListState.commentText) && Intrinsics.areEqual(this.listState, gifEmojiListState.listState);
    }

    public int hashCode() {
        int iHashCode = ((((this.keyword.hashCode() * 31) + this.awemeId.hashCode()) * 31) + this.source.hashCode()) * 31;
        InterfaceC2361011HNo interfaceC2361011HNo = this.requestProxy;
        int iHashCode2 = (((((((((((iHashCode + (interfaceC2361011HNo == null ? 0 : interfaceC2361011HNo.hashCode())) * 31) + this.awemeUid.hashCode()) * 31) + this.awemeTitle.hashCode()) * 31) + this.awemeText.hashCode()) * 31) + this.refreshGifEmojiList.hashCode()) * 31) + (this.hasMore ? 1231 : 1237)) * 31;
        LogPbBean logPbBean = this.logPb;
        return ((((((((((iHashCode2 + (logPbBean != null ? logPbBean.hashCode() : 0)) * 31) + this.cursor) * 31) + this.commentId.hashCode()) * 31) + this.commentUid.hashCode()) * 31) + this.commentText.hashCode()) * 31) + this.listState.hashCode();
    }

    public String toString() {
        return "GifEmojiListState(keyword=" + this.keyword + ", awemeId=" + this.awemeId + ", source=" + this.source + ", requestProxy=" + this.requestProxy + ", awemeUid=" + this.awemeUid + ", awemeTitle=" + this.awemeTitle + ", awemeText=" + this.awemeText + ", refreshGifEmojiList=" + this.refreshGifEmojiList + ", hasMore=" + this.hasMore + ", logPb=" + this.logPb + ", cursor=" + this.cursor + ", commentId=" + this.commentId + ", commentUid=" + this.commentUid + ", commentText=" + this.commentText + ", listState=" + this.listState + ')';
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getAwemeText() {
        return this.awemeText;
    }

    public final String getAwemeTitle() {
        return this.awemeTitle;
    }

    public final String getAwemeUid() {
        return this.awemeUid;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentText() {
        return this.commentText;
    }

    public final String getCommentUid() {
        return this.commentUid;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final ListState<GifEmoji, Payload> getListState() {
        return this.listState;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final List<GifEmoji> getRefreshGifEmojiList() {
        return this.refreshGifEmojiList;
    }

    public final InterfaceC2361011HNo getRequestProxy() {
        return this.requestProxy;
    }

    public final String getSource() {
        return this.source;
    }

    public GifEmojiListState() {
        this("", "", "", null, "", "", "", new ArrayList(), false, null, 0, "", "", "", new ListState(new Payload(true, 0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public GifEmojiListState(String keyword, String awemeId, String source, InterfaceC2361011HNo interfaceC2361011HNo, String awemeUid, String awemeTitle, String awemeText, List<GifEmoji> refreshGifEmojiList, boolean z, LogPbBean logPbBean, int i, String commentId, String commentUid, String commentText, ListState<GifEmoji, Payload> listState) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(awemeUid, "awemeUid");
        Intrinsics.checkNotNullParameter(awemeTitle, "awemeTitle");
        Intrinsics.checkNotNullParameter(awemeText, "awemeText");
        Intrinsics.checkNotNullParameter(refreshGifEmojiList, "refreshGifEmojiList");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(commentUid, "commentUid");
        Intrinsics.checkNotNullParameter(commentText, "commentText");
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.keyword = keyword;
        this.awemeId = awemeId;
        this.source = source;
        this.requestProxy = interfaceC2361011HNo;
        this.awemeUid = awemeUid;
        this.awemeTitle = awemeTitle;
        this.awemeText = awemeText;
        this.refreshGifEmojiList = refreshGifEmojiList;
        this.hasMore = z;
        this.logPb = logPbBean;
        this.cursor = i;
        this.commentId = commentId;
        this.commentUid = commentUid;
        this.commentText = commentText;
        this.listState = listState;
    }
}
