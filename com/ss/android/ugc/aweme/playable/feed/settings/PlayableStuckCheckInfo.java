package com.ss.android.ugc.aweme.playable.feed.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PlayableStuckCheckInfo {

    @SerializedName("auto_threshold")
    public final int autoThreshold;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("manual_threshold")
    public final int manualThreshold;

    @SerializedName("threshold")
    public final int threshold;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.threshold), Integer.valueOf(this.manualThreshold), Integer.valueOf(this.autoThreshold)};
    }

    public final PlayableStuckCheckInfo copy(boolean z, int i, int i2, int i3) {
        return new PlayableStuckCheckInfo(z, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayableStuckCheckInfo) {
            return CheckNpe.checkEqual(((PlayableStuckCheckInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayableStuckCheckInfo:%s,%s,%s,%s", getObjects());
    }

    public final int getAutoThreshold() {
        return this.autoThreshold;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getManualThreshold() {
        return this.manualThreshold;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public PlayableStuckCheckInfo() {
        this(true, 700, 1000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public PlayableStuckCheckInfo(boolean z, int i, int i2, int i3) {
        this.enable = z;
        this.threshold = i;
        this.manualThreshold = i2;
        this.autoThreshold = i3;
    }
}
