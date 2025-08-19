package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;

/* loaded from: classes50.dex */
public final class AutoPlayLifeScrollStrategyConfig implements Serializable {

    @SerializedName("open")
    public boolean open;

    @SerializedName("speed_limit")
    public int speedLimit = UserPublishActiveness.INVALID_VALUE;

    public final boolean getOpen() {
        return this.open;
    }

    public final int getSpeedLimit() {
        return this.speedLimit;
    }

    public final void setOpen(boolean z) {
        this.open = z;
    }

    public final void setSpeedLimit(int i) {
        this.speedLimit = i;
    }
}
