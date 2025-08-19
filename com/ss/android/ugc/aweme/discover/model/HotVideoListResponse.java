package com.ss.android.ugc.aweme.discover.model;

import X.InterfaceC1331780keT;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public class HotVideoListResponse extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("banner_dark")
    public UrlModel bannerDark;

    @SerializedName("banner_light")
    public UrlModel bannerLight;

    @SerializedName("active_time")
    public String lastUpdateTime;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("aweme_list")
    public List<HotVideoItem> mHotVideoItemList;
    public String requestId;

    @SerializedName("share_info")
    public ShareInfo shareInfo;

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.requestId;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotVideoListResponse{mHotVideoItemList=");
        sb.append(this.mHotVideoItemList);
        sb.append(", lastUpdateTime='");
        sb.append(this.lastUpdateTime);
        sb.append('\'');
        sb.append(", logPb=");
        sb.append(this.logPb);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        Aweme aweme;
        this.requestId = str;
        if (!CollectionUtils.isEmpty(this.mHotVideoItemList)) {
            for (int i = 0; i < this.mHotVideoItemList.size(); i++) {
                HotVideoItem hotVideoItem = this.mHotVideoItemList.get(i);
                if (hotVideoItem != null && (aweme = hotVideoItem.getAweme()) != null) {
                    aweme.setRequestId(str);
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(aweme.getAid());
                    sb.append(13);
                    iRequestIdServiceLJ.LIZJ(i, StringBuilderCache.release(sb), str);
                }
            }
        }
    }
}
