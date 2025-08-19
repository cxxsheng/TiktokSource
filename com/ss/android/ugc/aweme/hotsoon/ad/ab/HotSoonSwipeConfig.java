package com.ss.android.ugc.aweme.hotsoon.ad.ab;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class HotSoonSwipeConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("swipe_hand_side")
    public boolean swipe2SameSide;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.swipe2SameSide)};
    }

    public final HotSoonSwipeConfig copy(boolean z, boolean z2) {
        return new HotSoonSwipeConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HotSoonSwipeConfig) {
            return CheckNpe.checkEqual(((HotSoonSwipeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("HotSoonSwipeConfig:%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getSwipe2SameSide() {
        return this.swipe2SameSide;
    }

    public HotSoonSwipeConfig() {
        this(false, false);
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setSwipe2SameSide(boolean z) {
        this.swipe2SameSide = z;
    }

    public HotSoonSwipeConfig(boolean z, boolean z2) {
        this.enable = z;
        this.swipe2SameSide = z2;
    }
}
