package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes10.dex */
public final class HDRInfo implements Serializable {

    @SerializedName("enableHDRNet")
    public boolean enableHDRNet;

    public final boolean getEnableHDRNet() {
        return this.enableHDRNet;
    }

    public final void setEnableHDRNet(boolean z) {
        this.enableHDRNet = z;
    }

    public HDRInfo(boolean z) {
        this.enableHDRNet = z;
    }
}
