package com.bytedance.ies.ugc.aweme.learning.model;

import X.C413990G5a;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes2.dex */
public class CommonResponse extends BaseResponse {
    public static final C413990G5a Companion = new Object() { // from class: X.0G5a
    };

    @SerializedName("log_pb")
    public LogPbBean logPB;

    public boolean needCheckValid() {
        return true;
    }

    public final LogPbBean getLogPB() {
        return this.logPB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker
    public <T> T checkValid() {
        if (needCheckValid()) {
            super.checkValid();
            return this;
        }
        return this;
    }

    public final void setLogPB(LogPbBean logPbBean) {
        this.logPB = logPbBean;
    }
}
