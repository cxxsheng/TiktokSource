package com.ss.android.ugc.aweme.im.group.api.exp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class StateConfig implements Serializable {

    @SerializedName("already_in_group")
    public final String alreadyInGroup = "已在本群";

    @SerializedName("snack_bar_content")
    public final String snackBarContent = "已私信给 %s";

    @SerializedName("snack_bar_right_text")
    public final String snackBarRightText = "捎句话";

    public final String getAlreadyInGroup() {
        return this.alreadyInGroup;
    }

    public final String getSnackBarContent() {
        return this.snackBarContent;
    }

    public final String getSnackBarRightText() {
        return this.snackBarRightText;
    }
}
