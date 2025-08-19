package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class TimeBean {
    public final long date;
    public final int times;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.date), Integer.valueOf(this.times)};
    }

    public final TimeBean copy(long j, int i) {
        return new TimeBean(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TimeBean) {
            return CheckNpe.checkEqual(((TimeBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TimeBean:%s,%s", getObjects());
    }

    public final long getDate() {
        return this.date;
    }

    public final int getTimes() {
        return this.times;
    }

    public TimeBean() {
        this(0L, 0);
    }

    public TimeBean(long j, int i) {
        this.date = j;
        this.times = i;
    }
}
