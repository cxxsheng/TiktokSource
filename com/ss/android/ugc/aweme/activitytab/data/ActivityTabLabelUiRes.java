package com.ss.android.ugc.aweme.activitytab.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class ActivityTabLabelUiRes extends TimeRes {

    @SerializedName("bottom_offset")
    public int bottomOffset;

    @SerializedName("badge_text")
    public String labelText = "";

    @SerializedName("leading_offset")
    public int leadingOffset;

    public final int getBottomOffset() {
        return this.bottomOffset;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final int getLeadingOffset() {
        return this.leadingOffset;
    }

    public final void setBottomOffset(int i) {
        this.bottomOffset = i;
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }

    public final void setLeadingOffset(int i) {
        this.leadingOffset = i;
    }
}
