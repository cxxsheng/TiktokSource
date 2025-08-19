package com.ss.android.ugc.aweme.socialnotice.bean;

import X.C1034140cuP;
import X.C1449205f5;
import X.C14G8;
import X.C344101Fc;
import X.InterfaceC205118157x;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes37.dex */
public class NoticeResponse extends BaseResponse implements InterfaceC205118157x, C14G8 {
    public boolean allDeletedByFilter;

    @SerializedName("notice_sub_categories")
    public List<NoticeBusinessTabStruct> businessSubTabList;

    @SerializedName("can_disturb")
    public int canDisturb;

    @SerializedName("del_notice_toast")
    public String deleteNoticeToast;

    @SerializedName("disturb")
    public int disturb;

    @SerializedName("fold_status")
    public int foldStatus;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("image_url")
    public UrlModel imageUrl;
    public boolean isNormalNotice;

    @SerializedName("notice_list_v2")
    public List<BaseNotice> items;

    @SerializedName("last_read_time")
    public long lastReadTime;
    public int listVersion;

    @SerializedName("log_pb")
    public LogPbBean logPbBean;

    @SerializedName("max_time")
    public long maxTime;

    @SerializedName("min_time")
    public long minTime;

    @SerializedName("name")
    public String name;

    @SerializedName("notice_config")
    public List<NoticeConfigStruct> noticeConfigStructList;

    @SerializedName("notice_fold")
    public List<NoticeFoldStruct> noticeFoldList;

    @SerializedName("notice_option")
    public List<Object> noticeOptionList;

    @SerializedName("notice_settings")
    public C344101Fc noticeSettings;

    @SerializedName("type_list")
    public List<C1034140cuP> noticeTypeList;

    @SerializedName("pinned")
    public int pinned;
    public long preloadNoticeListGetTime;

    @SerializedName("show_setting_entrance")
    public boolean showSettingEntrance;
    public int socialCountPullType;

    @SerializedName("notice_subscribe")
    public List<NoticeSubscribeStruct> subscribeStructList;

    @SerializedName("notice_tab")
    public List<C1449205f5> tabStructList;

    @SerializedName("total")
    public int total;

    @SerializedName("vcd_merge_total")
    public int vcdMergeTotal;

    @SerializedName("vcd_toast_text")
    public String vcdToastText;

    public String getDeleteNoticeToast() {
        return this.deleteNoticeToast;
    }

    public List<BaseNotice> getItems() {
        return this.items;
    }

    public long getLastReadTime() {
        return this.lastReadTime;
    }

    @Override // X.InterfaceC205118157x
    public int getListVersion() {
        return this.listVersion;
    }

    public LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public long getMaxTime() {
        return this.maxTime;
    }

    public long getMinTime() {
        return this.minTime;
    }

    @Override // X.C14G8
    public List<BaseNotice> getNoticeItems() {
        return this.items;
    }

    public C344101Fc getNoticeSettings() {
        return this.noticeSettings;
    }

    public long getPreloadNoticeListGetTime() {
        return this.preloadNoticeListGetTime;
    }

    @Override // X.InterfaceC205118157x
    public int getSocialCountPullType() {
        return this.socialCountPullType;
    }

    public int getStatusCode() {
        return this.status_code;
    }

    public int getTotal() {
        return this.total;
    }

    public int getVcdMergeTotal() {
        return this.vcdMergeTotal;
    }

    public String getVcdToastText() {
        return this.vcdToastText;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public boolean isNormal() {
        return this.isNormalNotice;
    }

    @Override // X.C14G8
    public boolean isNoticeHasMore() {
        return this.hasMore;
    }

    public void setDeleteNoticeToast(String str) {
        this.deleteNoticeToast = str;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setIsNormal(boolean z) {
        this.isNormalNotice = z;
    }

    public void setItems(List<BaseNotice> list) {
        this.items = list;
    }

    public void setLastReadTime(long j) {
        this.lastReadTime = j;
    }

    @Override // X.InterfaceC205118157x
    public void setListVersion(int i) {
        this.listVersion = i;
    }

    public void setMaxTime(long j) {
        this.maxTime = j;
    }

    public void setMinTime(long j) {
        this.minTime = j;
    }

    @Override // X.C14G8
    public void setNoticeItems(List<BaseNotice> list) {
        this.items = list;
    }

    public void setNoticeSettings(C344101Fc c344101Fc) {
        this.noticeSettings = c344101Fc;
    }

    public void setPreloadNoticeListGetTime(long j) {
        this.preloadNoticeListGetTime = j;
    }

    public void setSocialCountPullType(int i) {
        this.socialCountPullType = i;
    }

    public void setStatusCode(int i) {
        this.status_code = i;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public void setVcdMergeTotal(int i) {
        this.vcdMergeTotal = i;
    }

    public void setVcdToastText(String str) {
        this.vcdToastText = str;
    }
}
