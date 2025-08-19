package com.bytedance.android.shopping.commentv3.data.interfaces;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes13.dex */
public class ICommentComponent implements Serializable {

    @SerializedName("component_type")
    public String componentType;

    @SerializedName("view_type")
    public String viewType;

    public final String getComponentType() {
        return this.componentType;
    }

    public final String getViewType() {
        return this.viewType;
    }

    public final void setComponentType(String str) {
        this.componentType = str;
    }

    public final void setViewType(String str) {
        this.viewType = str;
    }
}
