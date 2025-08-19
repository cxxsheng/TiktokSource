package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C14G8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes44.dex */
public class MineCommentResponse extends BaseResponse implements C14G8 {

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("comment_list")
    public List<CommentNotice> items;

    @SerializedName("last_read_time")
    public long lastReadTime;

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("max_time")
    public long maxTime;

    @SerializedName("min_time")
    public long minTime;
    public List<BaseNotice> noticeList;

    @SerializedName("total")
    public int total;

    public LogPbBean getLogPbBean() {
        return null;
    }

    public long getLastReadTime() {
        return this.lastReadTime;
    }

    public long getMaxTime() {
        return this.maxTime;
    }

    public long getMinTime() {
        return this.minTime;
    }

    public int getStatusCode() {
        return this.status_code;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    @Override // X.C14G8
    public boolean isNoticeHasMore() {
        return this.hasMore;
    }

    @Override // X.C14G8
    public List<BaseNotice> getNoticeItems() {
        return getItems();
    }

    public List<BaseNotice> getItems() {
        if (this.noticeList == null) {
            this.noticeList = new ArrayList();
            List<CommentNotice> list = this.items;
            if (list != null) {
                for (CommentNotice commentNotice : list) {
                    if (commentNotice != null) {
                        commentNotice.setMineComment(true);
                        BaseNotice baseNotice = new BaseNotice();
                        baseNotice.commentNotice = commentNotice;
                        if (commentNotice.getComment() != null) {
                            baseNotice.createTime = commentNotice.getComment().getCreateTime();
                        }
                        this.noticeList.add(baseNotice);
                    }
                }
            }
        }
        return this.noticeList;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setItems(List<CommentNotice> list) {
        this.items = list;
    }

    public void setLastReadTime(long j) {
        this.lastReadTime = j;
    }

    public void setMaxTime(long j) {
        this.maxTime = j;
    }

    public void setMinTime(long j) {
        this.minTime = j;
    }

    @Override // X.C14G8
    public void setNoticeItems(List<BaseNotice> list) {
        this.noticeList = list;
    }

    public void setStatusCode(int i) {
        this.status_code = i;
    }

    public void setTotal(int i) {
        this.total = i;
    }
}
