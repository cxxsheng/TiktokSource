package com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public final class ProfileVisitorFirstListResponse extends BaseResponse implements Serializable {
    public long cacheTime;

    @SerializedName("filter_count_new")
    public Integer filterCountNew;

    @SerializedName("filter_count_old")
    public Integer filterCountOld;

    @SerializedName("filter_text")
    public String filterText;

    @SerializedName("has_more_new")
    public boolean hasMoreNew;

    @SerializedName("has_more_old")
    public boolean hasMoreOld;
    public final boolean isFailed;

    @SerializedName("visitor_new")
    public List<User> newVisitorList;

    @SerializedName("next_cursor_old")
    public Long nextCursorOld;

    @SerializedName("next_cursor_new")
    public Long nextCursorString;

    @SerializedName("visitor_old")
    public List<User> oldVisitorList;

    @SerializedName("total_new")
    public Integer totalNew;

    @SerializedName("total_old")
    public Integer totalOld;

    @SerializedName("unread_cursor")
    public Long unreadCursor;

    @SerializedName("valid_cached_uids")
    public List<String> validCachedUids;

    @SerializedName("visitor_new_timestamp")
    public List<Long> visitorNewTimestamp;

    @SerializedName("visitor_old_timestamp")
    public List<Long> visitorOldTimestamp;

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final Integer getFilterCountNew() {
        return this.filterCountNew;
    }

    public final Integer getFilterCountOld() {
        return this.filterCountOld;
    }

    public final String getFilterText() {
        return this.filterText;
    }

    public final boolean getHasMoreNew() {
        return this.hasMoreNew;
    }

    public final boolean getHasMoreOld() {
        return this.hasMoreOld;
    }

    public final List<User> getNewVisitorList() {
        return this.newVisitorList;
    }

    public final Long getNextCursorOld() {
        return this.nextCursorOld;
    }

    public final Long getNextCursorString() {
        return this.nextCursorString;
    }

    public final List<User> getOldVisitorList() {
        return this.oldVisitorList;
    }

    public final Integer getTotalNew() {
        return this.totalNew;
    }

    public final Integer getTotalOld() {
        return this.totalOld;
    }

    public final Long getUnreadCursor() {
        return this.unreadCursor;
    }

    public final List<String> getValidCachedUids() {
        return this.validCachedUids;
    }

    public final List<Long> getVisitorNewTimestamp() {
        return this.visitorNewTimestamp;
    }

    public final List<Long> getVisitorOldTimestamp() {
        return this.visitorOldTimestamp;
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    public ProfileVisitorFirstListResponse() {
        this(false);
    }

    public final void setCacheTime(long j) {
        this.cacheTime = j;
    }

    public final void setFilterCountNew(Integer num) {
        this.filterCountNew = num;
    }

    public final void setFilterCountOld(Integer num) {
        this.filterCountOld = num;
    }

    public final void setFilterText(String str) {
        this.filterText = str;
    }

    public final void setHasMoreNew(boolean z) {
        this.hasMoreNew = z;
    }

    public final void setHasMoreOld(boolean z) {
        this.hasMoreOld = z;
    }

    public final void setNewVisitorList(List<User> list) {
        this.newVisitorList = list;
    }

    public final void setNextCursorOld(Long l) {
        this.nextCursorOld = l;
    }

    public final void setNextCursorString(Long l) {
        this.nextCursorString = l;
    }

    public final void setOldVisitorList(List<User> list) {
        this.oldVisitorList = list;
    }

    public final void setTotalNew(Integer num) {
        this.totalNew = num;
    }

    public final void setTotalOld(Integer num) {
        this.totalOld = num;
    }

    public final void setUnreadCursor(Long l) {
        this.unreadCursor = l;
    }

    public final void setValidCachedUids(List<String> list) {
        this.validCachedUids = list;
    }

    public final void setVisitorNewTimestamp(List<Long> list) {
        this.visitorNewTimestamp = list;
    }

    public final void setVisitorOldTimestamp(List<Long> list) {
        this.visitorOldTimestamp = list;
    }

    public ProfileVisitorFirstListResponse(boolean z) {
        this.isFailed = z;
        this.nextCursorString = 0L;
        this.nextCursorOld = 0L;
        this.unreadCursor = 0L;
        this.totalNew = 0;
        this.totalOld = 0;
        this.filterCountNew = 0;
        this.filterCountOld = 0;
    }
}
