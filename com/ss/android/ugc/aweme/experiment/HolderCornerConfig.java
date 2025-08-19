package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class HolderCornerConfig {

    @SerializedName("right_bottom_enabled")
    public boolean rightBottomEnabled;

    @SerializedName("right_top_enabled")
    public boolean rightTopEnabled;

    public final boolean getRightBottomEnabled() {
        return this.rightBottomEnabled;
    }

    public final boolean getRightTopEnabled() {
        return this.rightTopEnabled;
    }

    public final void setRightBottomEnabled(boolean z) {
        this.rightBottomEnabled = z;
    }

    public final void setRightTopEnabled(boolean z) {
        this.rightTopEnabled = z;
    }
}
