package com.ss.android.ugc.aweme.im.sdk.workbench.detail;

import X.C1865270yWw;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.MissionCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.WorkBenchFitModel;
import java.util.List;

/* loaded from: classes31.dex */
public final class WorkBenchDetailModel extends BaseResponse {

    @SerializedName("mission_cell")
    public List<MissionCardBody> a;

    @SerializedName("recommend_mission")
    public List<RecommendMissionCardBody> b;

    @SerializedName("conv_cell")
    public List<ConversationCardBody> c;

    @SerializedName("has_more")
    public Boolean d;

    @SerializedName("next_cursor")
    public Long e;

    @SerializedName("mission_select")
    public WorkBenchFitModel f;

    @SerializedName("detail_unread")
    public Long g;

    @SerializedName("work_space_detail_notice_body")
    public C1865270yWw h;

    public final List<ConversationCardBody> LJJLIIIJLJLI() {
        return this.c;
    }

    public final Long LJJLIIIJLLLLLLLZ() {
        return this.g;
    }

    public final WorkBenchFitModel LJJLIIJ() {
        return this.f;
    }

    public final List<MissionCardBody> LJJLJ() {
        return this.a;
    }

    public final List<RecommendMissionCardBody> LJJLJLI() {
        return this.b;
    }

    public final C1865270yWw LJJLL() {
        return this.h;
    }

    public final Long getCursor() {
        return this.e;
    }

    public final Boolean getHasMore() {
        return this.d;
    }
}
