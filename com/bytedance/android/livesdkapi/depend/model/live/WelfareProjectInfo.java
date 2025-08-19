package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A1M;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.WelfareProjectInfo")
/* loaded from: classes51.dex */
public class WelfareProjectInfo implements C0A1M {

    @SerializedName("container_card_url")
    public String containerCardUrl;

    @SerializedName("project_id")
    public long projectId;

    @SerializedName("show_frequency")
    public long showFrequency;

    @SerializedName("welfare_detail_page_url")
    public String welfareDetailPageUrl;

    @Override // X.C0A1M
    public long getProjectId() {
        return this.projectId;
    }

    public boolean isValid() {
        if (this.projectId > 0) {
            return true;
        }
        return false;
    }
}
