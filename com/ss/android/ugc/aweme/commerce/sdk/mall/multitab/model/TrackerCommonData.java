package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class TrackerCommonData implements Serializable {

    @SerializedName("module_id")
    public String moduleId;

    @SerializedName("page_name")
    public String pageName;

    @SerializedName("previous_page")
    public String previousPage;

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final void setModuleId(String str) {
        this.moduleId = str;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setPreviousPage(String str) {
        this.previousPage = str;
    }
}
