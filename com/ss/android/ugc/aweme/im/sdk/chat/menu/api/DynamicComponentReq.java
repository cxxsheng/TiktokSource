package com.ss.android.ugc.aweme.im.sdk.chat.menu.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class DynamicComponentReq implements Serializable {

    @SerializedName("component_group")
    public String componentGroup;

    @SerializedName("component_id")
    public String componentId;

    public final String getComponentGroup() {
        return this.componentGroup;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final void setComponentGroup(String str) {
        this.componentGroup = str;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }
}
