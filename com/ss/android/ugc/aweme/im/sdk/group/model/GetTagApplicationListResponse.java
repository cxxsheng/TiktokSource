package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes45.dex */
public final class GetTagApplicationListResponse extends BaseResponse {

    @SerializedName("tag_application_list")
    public final List<TagApplicationSegment> a;

    public final List<TagApplicationSegment> getList() {
        return this.a;
    }
}
