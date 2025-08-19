package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class TabPreBindConfig implements Serializable {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("pre_render_number")
    public int preBindCount = 6;

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getPreBindCount() {
        return this.preBindCount;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setPreBindCount(int i) {
        this.preBindCount = i;
    }
}
