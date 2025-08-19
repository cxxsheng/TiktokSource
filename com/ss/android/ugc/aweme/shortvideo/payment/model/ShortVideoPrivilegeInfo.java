package com.ss.android.ugc.aweme.shortvideo.payment.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class ShortVideoPrivilegeInfo implements Serializable {

    @SerializedName("has_privilege")
    public final boolean hasPrivilege;

    @SerializedName("is_open")
    public final boolean isVipOpen;

    @SerializedName("month_price")
    public final long monthPrice;

    @SerializedName("short_video_count")
    public final long shortVideoCount;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasPrivilege), Long.valueOf(this.shortVideoCount), Long.valueOf(this.monthPrice), Boolean.valueOf(this.isVipOpen)};
    }

    public final ShortVideoPrivilegeInfo copy(boolean z, long j, long j2, boolean z2) {
        return new ShortVideoPrivilegeInfo(z, j, j2, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShortVideoPrivilegeInfo) {
            return CheckNpe.checkEqual(((ShortVideoPrivilegeInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ShortVideoPrivilegeInfo:%s,%s,%s,%s", getObjects());
    }

    public final boolean getHasPrivilege() {
        return this.hasPrivilege;
    }

    public final long getMonthPrice() {
        return this.monthPrice;
    }

    public final long getShortVideoCount() {
        return this.shortVideoCount;
    }

    public final boolean isVipOpen() {
        return this.isVipOpen;
    }

    public ShortVideoPrivilegeInfo() {
        this(false, 0L, 0L, false);
    }

    public ShortVideoPrivilegeInfo(boolean z, long j, long j2, boolean z2) {
        this.hasPrivilege = z;
        this.shortVideoCount = j;
        this.monthPrice = j2;
        this.isVipOpen = z2;
    }
}
