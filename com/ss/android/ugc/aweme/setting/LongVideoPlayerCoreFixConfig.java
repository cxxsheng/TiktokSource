package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class LongVideoPlayerCoreFixConfig {

    @SerializedName("player_stop_fix_enable")
    public final boolean playerStopFixEnable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.playerStopFixEnable)};
    }

    public final LongVideoPlayerCoreFixConfig copy(boolean z) {
        return new LongVideoPlayerCoreFixConfig(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LongVideoPlayerCoreFixConfig) {
            return CheckNpe.checkEqual(((LongVideoPlayerCoreFixConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LongVideoPlayerCoreFixConfig:%s", getObjects());
    }

    public final boolean getPlayerStopFixEnable() {
        return this.playerStopFixEnable;
    }

    public LongVideoPlayerCoreFixConfig() {
        this(true);
    }

    public LongVideoPlayerCoreFixConfig(boolean z) {
        this.playerStopFixEnable = z;
    }
}
