package com.ss.android.ugc.aweme.im.sdk.resource;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class DynamicAcbRequest implements Serializable {

    @SerializedName("items")
    public List<ActionbarButtonConf> actionbarRequests;

    public final List<ActionbarButtonConf> getActionbarRequests() {
        return this.actionbarRequests;
    }

    public final void setActionbarRequests(List<ActionbarButtonConf> list) {
        this.actionbarRequests = list;
    }
}
