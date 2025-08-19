package com.ss.android.ugc.aweme.teen.detailfeed.model;

import X.C407350FrO;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class TeenDetailAwemeResponse extends BaseResponse {
    public static final C407350FrO Companion = new Object() { // from class: X.0FrO
    };

    @SerializedName("aweme_list")
    public ArrayList<Aweme> awemeList;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    public final ArrayList<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final void setAwemeRequestId() {
        String imprId;
        LogPbBean logPbBean = this.logPb;
        String imprId2 = null;
        if (logPbBean != null && (imprId = logPbBean.getImprId()) != null && imprId.length() != 0) {
            LogPbBean logPbBean2 = this.logPb;
            if (logPbBean2 != null) {
                imprId2 = logPbBean2.getImprId();
            }
            ArrayList<Aweme> arrayList = this.awemeList;
            if (arrayList != null) {
                Iterator<Aweme> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().setRequestId(imprId2);
                }
            }
        }
    }

    public final void setAwemeList(ArrayList<Aweme> arrayList) {
        this.awemeList = arrayList;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }
}
