package com.ss.android.ugc.aweme.challenge.model;

import X.C1167510gNW;
import X.C1167560gNb;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1331780keT;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes2.dex */
public final class ChallengeAwemeList extends BaseResponse implements InterfaceC1331780keT, InterfaceC1167540gNZ {

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("aweme_list")
    public List<Aweme> items;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("has_more")
    public int mHasMore;

    @SerializedName("rid")
    public String mRequestId;

    @SerializedName("mix_list")
    public List<MixCardStruct> mixList;
    public BaseHttpRequestInfo<?> requestInfo;

    @Override // X.InterfaceC1167540gNZ
    public final /* synthetic */ C1167510gNW getRequestLog() {
        return C1167560gNb.LIZ(this);
    }

    public final List<MixCardStruct> LJJLIIIJLJLI() {
        return this.mixList;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final int getHasMore() {
        return this.mHasMore;
    }

    public final List<Aweme> getItems() {
        return this.items;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.mRequestId;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.requestInfo;
    }

    public final boolean isHasMore() {
        if (this.mHasMore == 1) {
            return true;
        }
        return false;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setHasMore(int i) {
        this.mHasMore = i;
    }

    public final void setItems(List<Aweme> list) {
        this.items = list;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.mRequestId = str;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }
}
