package com.bytedance.ies.ugc.aweme.dito.view;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes32.dex */
public final class DitoViewPagerConfig implements Serializable {

    @SerializedName("default_page_id")
    public final String defaultPageID;
    public final String defaultPageKey;

    public final String getDefaultPageID() {
        return this.defaultPageID;
    }

    public final String getDefaultPageKey() {
        return this.defaultPageKey;
    }

    public DitoViewPagerConfig() {
        this("", null);
    }

    public DitoViewPagerConfig(String str, String str2) {
        this.defaultPageID = str;
        this.defaultPageKey = str2;
    }
}
