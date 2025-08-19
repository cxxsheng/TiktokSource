package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchPageConfig implements Serializable {

    @SerializedName("tab_status")
    public Integer tabStatus;

    public final Integer getTabStatus() {
        return this.tabStatus;
    }

    public final void setTabStatus(Integer num) {
        this.tabStatus = num;
    }
}
