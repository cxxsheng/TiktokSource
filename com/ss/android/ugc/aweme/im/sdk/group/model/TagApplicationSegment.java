package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes29.dex */
public final class TagApplicationSegment implements Serializable {

    @SerializedName("applications")
    public final List<TagApplication> applications;

    @SerializedName("category")
    public final String category;

    public final List<TagApplication> getApplications() {
        return this.applications;
    }

    public final String getCategory() {
        return this.category;
    }
}
