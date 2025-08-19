package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.animation.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class DiamondAnimationBean {

    @SerializedName("date")
    public final long date;

    @SerializedName("type")
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Long.valueOf(this.date)};
    }

    public final DiamondAnimationBean copy(int i, long j) {
        return new DiamondAnimationBean(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DiamondAnimationBean) {
            return CheckNpe.checkEqual(((DiamondAnimationBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DiamondAnimationBean:%s,%s", getObjects());
    }

    public final long getDate() {
        return this.date;
    }

    public final int getType() {
        return this.type;
    }

    public DiamondAnimationBean() {
        this(0, 0L);
    }

    public DiamondAnimationBean(int i, long j) {
        this.type = i;
        this.date = j;
    }
}
