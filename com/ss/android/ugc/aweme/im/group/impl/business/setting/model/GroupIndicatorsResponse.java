package com.ss.android.ugc.aweme.im.group.impl.business.setting.model;

import X.C1832070xfO;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class GroupIndicatorsResponse extends BaseResponse {

    @SerializedName("group_visit_indicators")
    public final C1832070xfO a;

    public final C1832070xfO LJJLIIIJLJLI() {
        return this.a;
    }

    public GroupIndicatorsResponse() {
        this(null);
    }

    public GroupIndicatorsResponse(C1832070xfO c1832070xfO) {
        this.a = c1832070xfO;
    }
}
