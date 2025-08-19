package com.ss.android.ugc.aweme.privacy.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes22.dex */
public final class DontShareAndRelationListBean extends BaseResponse {

    @SerializedName("dont_share_list")
    public List<String> a;

    @SerializedName("relative_list")
    public List<String> b;

    public final List<String> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<String> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
