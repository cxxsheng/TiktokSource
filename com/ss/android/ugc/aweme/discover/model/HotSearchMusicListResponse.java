package com.ss.android.ugc.aweme.discover.model;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.hotsearch.model.BillboardWeeklyInfo;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class HotSearchMusicListResponse extends BaseResponse {

    @SerializedName("banner_url")
    public UrlModel bannerUrl;

    @SerializedName("active_time")
    public String lastUpdateTime;

    @SerializedName("music_list")
    public List<HotSearchMusicItem> list;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @SerializedName("weekly_bill_info")
    public BillboardWeeklyInfo weeklyBillInfo;

    public UrlModel getBannerUrl() {
        return this.bannerUrl;
    }

    public String getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public List<HotSearchMusicItem> getList() {
        return this.list;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public ShareInfo getShareInfo() {
        return this.shareInfo;
    }

    public BillboardWeeklyInfo getWeeklyBillInfo() {
        return this.weeklyBillInfo;
    }

    public boolean isValid() {
        if (!CollectionUtils.isEmpty(this.list) && !TextUtils.isEmpty(this.lastUpdateTime)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSearchMusicListResponse{list=");
        sb.append(this.list);
        sb.append(", lastUpdateTime='");
        sb.append(this.lastUpdateTime);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBannerUrl(UrlModel urlModel) {
        this.bannerUrl = urlModel;
    }

    public void setLastUpdateTime(String str) {
        this.lastUpdateTime = str;
    }

    public void setList(List<HotSearchMusicItem> list) {
        this.list = list;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setShareInfo(ShareInfo shareInfo) {
        this.shareInfo = shareInfo;
    }

    public void setWeeklyBillInfo(BillboardWeeklyInfo billboardWeeklyInfo) {
        this.weeklyBillInfo = billboardWeeklyInfo;
    }

    public void setEditionUid(String str) {
        if (CollectionUtils.isEmpty(this.list)) {
            return;
        }
        Iterator<HotSearchMusicItem> it = this.list.iterator();
        while (it.hasNext()) {
            it.next().setEditionUid(str);
        }
    }
}
