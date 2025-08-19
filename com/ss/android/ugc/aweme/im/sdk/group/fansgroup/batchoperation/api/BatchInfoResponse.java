package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.api;

import X.C01QA;
import X.C1833130xh6;
import X.C1IQW;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class BatchInfoResponse extends BaseResponse {

    @SerializedName("group_info_list")
    public List<GroupInfoStruct> a;

    @SerializedName("group_total_count")
    public final Integer b;

    @SerializedName("group_member_total_count")
    public final Integer c;

    @SerializedName("show_group_total_count")
    public final Integer d;

    @SerializedName("show_group_member_total_count")
    public final Integer e;

    @SerializedName("group_contribution")
    public final C01QA f;

    @SerializedName("introduce_info")
    public C1IQW g;

    @SerializedName("create_info")
    public C1833130xh6 h;

    @SerializedName("commerce_permission")
    public final boolean i;

    public final boolean LJJLIIIJLJLI() {
        return this.i;
    }

    public final C1833130xh6 LJJLIIIJLLLLLLLZ() {
        return this.h;
    }

    public final C01QA LJJLIIJ() {
        return this.f;
    }

    public final List<GroupInfoStruct> LJJLJ() {
        return this.a;
    }

    public final Integer LJJLJLI() {
        return this.c;
    }

    public final Integer LJJLL() {
        return this.b;
    }

    public final C1IQW LJJZ() {
        return this.g;
    }

    public final Integer LJJZZI() {
        return this.e;
    }

    public final Integer LJJZZIII() {
        return this.d;
    }
}
