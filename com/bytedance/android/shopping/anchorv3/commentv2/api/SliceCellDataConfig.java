package com.bytedance.android.shopping.anchorv3.commentv2.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SliceCellDataConfig implements Serializable {

    @SerializedName("height")
    public int height;

    @SerializedName("url")
    public String url = "";

    @SerializedName("name")
    public String name = "";

    public final int getHeight() {
        return this.height;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SliceCellDataConfig)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        SliceCellDataConfig sliceCellDataConfig = (SliceCellDataConfig) obj;
        if (this.height != sliceCellDataConfig.height || !Intrinsics.areEqual(this.url, sliceCellDataConfig.url) || !Intrinsics.areEqual(this.name, sliceCellDataConfig.name)) {
            return false;
        }
        return true;
    }
}
