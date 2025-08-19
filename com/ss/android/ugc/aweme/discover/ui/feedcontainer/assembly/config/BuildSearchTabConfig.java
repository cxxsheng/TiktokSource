package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class BuildSearchTabConfig implements Serializable {

    @SerializedName("empty_desc")
    public String emptyDesc;

    @SerializedName("empty_title")
    public String emptyTitle;

    @SerializedName("error_desc")
    public String errorDesc;

    @SerializedName("error_title")
    public String errorTitle;

    @SerializedName("place_holder")
    public String placeHolder = "";

    @SerializedName("tab_name")
    public String tabName;

    @SerializedName("tab_type")
    public String tabType;

    public final String getEmptyDesc() {
        return this.emptyDesc;
    }

    public final String getEmptyTitle() {
        return this.emptyTitle;
    }

    public final String getErrorDesc() {
        return this.errorDesc;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final String getPlaceHolder() {
        return this.placeHolder;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final String getTabType() {
        return this.tabType;
    }

    public final void setEmptyDesc(String str) {
        this.emptyDesc = str;
    }

    public final void setEmptyTitle(String str) {
        this.emptyTitle = str;
    }

    public final void setErrorDesc(String str) {
        this.errorDesc = str;
    }

    public final void setErrorTitle(String str) {
        this.errorTitle = str;
    }

    public final void setPlaceHolder(String str) {
        this.placeHolder = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public final void setTabType(String str) {
        this.tabType = str;
    }
}
