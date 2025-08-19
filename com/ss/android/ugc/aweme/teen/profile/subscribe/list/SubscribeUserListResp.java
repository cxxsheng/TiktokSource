package com.ss.android.ugc.aweme.teen.profile.subscribe.list;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes45.dex */
public final class SubscribeUserListResp extends BaseResponse {

    @SerializedName("subscribing_list")
    public ArrayList<User> a;

    @SerializedName("cursor")
    public long b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("log_pb")
    public LogPbBean d;

    public final long getCursor() {
        return this.b;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    public final ArrayList<User> getUserList() {
        return this.a;
    }

    public final void setUserListRequestId() {
        String imprId;
        LogPbBean logPbBean = this.d;
        String imprId2 = null;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (TextUtils.isEmpty(imprId)) {
            return;
        }
        LogPbBean logPbBean2 = this.d;
        if (logPbBean2 != null) {
            imprId2 = logPbBean2.getImprId();
        }
        ArrayList<User> arrayList = this.a;
        if (arrayList != null) {
            Iterator<User> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setRequestId(imprId2);
            }
        }
    }
}
