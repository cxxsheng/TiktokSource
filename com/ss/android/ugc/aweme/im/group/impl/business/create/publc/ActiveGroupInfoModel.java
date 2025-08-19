package com.ss.android.ugc.aweme.im.group.impl.business.create.publc;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes23.dex */
public final class ActiveGroupInfoModel extends BaseResponse {

    @SerializedName("active_group_list")
    public List<ActiveGroupItemModel> a;

    @SerializedName("inactive_group_list")
    public List<ActiveGroupItemModel> b;

    public final List<ActiveGroupItemModel> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<ActiveGroupItemModel> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
