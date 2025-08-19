package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class UpdateRenderInfo implements Serializable {

    @SerializedName("component")
    public RenderItem component;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public List<Integer> path;

    public final RenderItem getComponent() {
        return this.component;
    }

    public final List<Integer> getPath() {
        return this.path;
    }

    public final void setComponent(RenderItem renderItem) {
        this.component = renderItem;
    }

    public final void setPath(List<Integer> list) {
        this.path = list;
    }
}
