package com.bytedance.android.livesdk.livecommerce.network.monitor;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class ECMonitorPathWhiteList implements Serializable {

    @SerializedName("paths")
    public List<String> paths;

    public final List<String> getPaths() {
        return this.paths;
    }

    public final void setPaths(List<String> list) {
        this.paths = list;
    }
}
