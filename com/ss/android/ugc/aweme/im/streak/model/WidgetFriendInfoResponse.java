package com.ss.android.ugc.aweme.im.streak.model;

import X.C552500Lev;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes6.dex */
public final class WidgetFriendInfoResponse extends BaseResponse {

    @SerializedName("data")
    public List<C552500Lev> a;

    public final List<C552500Lev> getData() {
        return this.a;
    }
}
