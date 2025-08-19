package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes.dex */
public final class ThirdWebUrlJsLoadModel {

    @SerializedName("enable")
    public Boolean enable = Boolean.TRUE;

    @SerializedName("host_block_list")
    public List<String> hostBlockList;

    public final Boolean getEnable() {
        return this.enable;
    }

    public final List<String> getHostBlockList() {
        return this.hostBlockList;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setHostBlockList(List<String> list) {
        this.hostBlockList = list;
    }
}
