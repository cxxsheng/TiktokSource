package com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.module.status;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class BuildStatusViewConfig implements Serializable {

    @SerializedName("empty_desc")
    public String emptyDesc;

    @SerializedName("empty_title")
    public String emptyTitle;

    @SerializedName("error_text")
    public String errorText;

    @SerializedName("load_more_status_style")
    public int loadMoreStatusStyle;

    public final String getEmptyDesc() {
        return this.emptyDesc;
    }

    public final String getEmptyTitle() {
        return this.emptyTitle;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final int getLoadMoreStatusStyle() {
        return this.loadMoreStatusStyle;
    }

    public final void setEmptyDesc(String str) {
        this.emptyDesc = str;
    }

    public final void setEmptyTitle(String str) {
        this.emptyTitle = str;
    }

    public final void setErrorText(String str) {
        this.errorText = str;
    }

    public final void setLoadMoreStatusStyle(int i) {
        this.loadMoreStatusStyle = i;
    }
}
