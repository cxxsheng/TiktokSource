package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class AutoReleaseRule {

    @SerializedName("idleTime")
    public final int idleTime;

    @SerializedName("playState")
    public final int playState;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.playState), Integer.valueOf(this.idleTime)};
    }

    public final AutoReleaseRule copy(int i, int i2) {
        return new AutoReleaseRule(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AutoReleaseRule) {
            return CheckNpe.checkEqual(((AutoReleaseRule) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AutoReleaseRule:%s,%s", getObjects());
    }

    public final int getIdleTime() {
        return this.idleTime;
    }

    public final int getPlayState() {
        return this.playState;
    }

    public AutoReleaseRule() {
        this(-1, -1);
    }

    public AutoReleaseRule(int i, int i2) {
        this.playState = i;
        this.idleTime = i2;
    }
}
