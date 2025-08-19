package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes53.dex */
public final class GroupTransferableMembersModel extends BaseResponse {

    @SerializedName("member_id_list")
    public final List<Long> a;

    @SerializedName("tips")
    public final String b;

    public final List<Long> LJJLIIIJLJLI() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
