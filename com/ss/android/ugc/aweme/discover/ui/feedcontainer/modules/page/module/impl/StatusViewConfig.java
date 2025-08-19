package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class StatusViewConfig implements Serializable {

    @SerializedName("empty_desc")
    public String emptyDesc;

    @SerializedName("empty_title")
    public String emptyTitle;

    @SerializedName("offset_y")
    public int offsetY;

    @SerializedName("should_clear_data")
    public boolean shouldClearData = true;

    public final String getEmptyDesc() {
        return this.emptyDesc;
    }

    public final String getEmptyTitle() {
        return this.emptyTitle;
    }

    public final int getOffsetY() {
        return this.offsetY;
    }

    public final boolean getShouldClearData() {
        return this.shouldClearData;
    }

    public final void setEmptyDesc(String str) {
        this.emptyDesc = str;
    }

    public final void setEmptyTitle(String str) {
        this.emptyTitle = str;
    }

    public final void setOffsetY(int i) {
        this.offsetY = i;
    }

    public final void setShouldClearData(boolean z) {
        this.shouldClearData = z;
    }
}
