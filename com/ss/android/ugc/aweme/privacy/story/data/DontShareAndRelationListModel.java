package com.ss.android.ugc.aweme.privacy.story.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes.dex */
public final class DontShareAndRelationListModel extends BaseResponse {

    @SerializedName("dont_share_list")
    public final List<String> a;

    @SerializedName("relative_list")
    public List<String> b;

    public DontShareAndRelationListModel() {
        this(null, null);
    }

    public DontShareAndRelationListModel(List<String> list, List<String> list2) {
        this.a = list;
        this.b = list2;
    }
}
