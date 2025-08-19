package com.ss.android.ugc.aweme.playable.feed.settings;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PlayableLynxStuckCheckInfo {

    @SerializedName("android_threshold")
    public final int android_threshold;

    @SerializedName("ios_auto_threshold")
    public final int ios_auto_threshold;

    @SerializedName("ios_manual_threshold")
    public final int ios_manual_threshold;

    @SerializedName("lynx_blank_detect_enable")
    public final boolean lynx_blank_enable;

    @SerializedName("stuck_detect_enable")
    public final boolean stuck_detect_enable;

    @SerializedName("web_blank_detect_enable")
    public final boolean web_blank_enable;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.stuck_detect_enable), Integer.valueOf(this.android_threshold), Boolean.valueOf(this.web_blank_enable), Boolean.valueOf(this.lynx_blank_enable), Integer.valueOf(this.ios_manual_threshold), Integer.valueOf(this.ios_auto_threshold)};
    }

    public final PlayableLynxStuckCheckInfo copy(boolean z, int i, boolean z2, boolean z3, int i2, int i3) {
        return new PlayableLynxStuckCheckInfo(z, i, z2, z3, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlayableLynxStuckCheckInfo) {
            return CheckNpe.checkEqual(((PlayableLynxStuckCheckInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlayableLynxStuckCheckInfo:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getAndroid_threshold() {
        return this.android_threshold;
    }

    public final int getIos_auto_threshold() {
        return this.ios_auto_threshold;
    }

    public final int getIos_manual_threshold() {
        return this.ios_manual_threshold;
    }

    public final boolean getLynx_blank_enable() {
        return this.lynx_blank_enable;
    }

    public final boolean getStuck_detect_enable() {
        return this.stuck_detect_enable;
    }

    public final boolean getWeb_blank_enable() {
        return this.web_blank_enable;
    }

    public PlayableLynxStuckCheckInfo() {
        this(true, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, true, true, 1000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    public PlayableLynxStuckCheckInfo(boolean z, int i, boolean z2, boolean z3, int i2, int i3) {
        this.stuck_detect_enable = z;
        this.android_threshold = i;
        this.web_blank_enable = z2;
        this.lynx_blank_enable = z3;
        this.ios_manual_threshold = i2;
        this.ios_auto_threshold = i3;
    }
}
