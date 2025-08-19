package com.ss.android.ugc.aweme.feed.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes42.dex */
public final class TouchOptConfig {

    @SerializedName("click_time_limit")
    public final int clickTimeLimit;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_adapt_double_click_like")
    public final boolean enableAdaptDoubleClickLike;

    @SerializedName("enable_click_in_move")
    public final boolean enableClickInMove;

    @SerializedName("enable_long_click_in_move")
    public final boolean enableLongClickInMove;

    @SerializedName("long_click_delay")
    public final int longClickDelay;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.clickTimeLimit), Integer.valueOf(this.longClickDelay), Boolean.valueOf(this.enableClickInMove), Boolean.valueOf(this.enableLongClickInMove), Boolean.valueOf(this.enableAdaptDoubleClickLike)};
    }

    public final TouchOptConfig copy(boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
        return new TouchOptConfig(z, i, i2, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TouchOptConfig) {
            return CheckNpe.checkEqual(((TouchOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TouchOptConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final int getClickTimeLimit() {
        return this.clickTimeLimit;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableAdaptDoubleClickLike() {
        return this.enableAdaptDoubleClickLike;
    }

    public final boolean getEnableClickInMove() {
        return this.enableClickInMove;
    }

    public final boolean getEnableLongClickInMove() {
        return this.enableLongClickInMove;
    }

    public final int getLongClickDelay() {
        return this.longClickDelay;
    }

    public TouchOptConfig() {
        this(false, -1, -1, true, true, false);
    }

    public TouchOptConfig(boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
        this.enable = z;
        this.clickTimeLimit = i;
        this.longClickDelay = i2;
        this.enableClickInMove = z2;
        this.enableLongClickInMove = z3;
        this.enableAdaptDoubleClickLike = z4;
    }
}
