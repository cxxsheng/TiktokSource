package com.ss.android.ugc.aweme.closefriends.digg;

import X.C1401930mTc;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentDiggData implements Serializable {
    public static final C1401930mTc Companion = new Object() { // from class: X.0mTc
    };
    public static final long serialVersionUID = 0;
    public final String aid;
    public final long createTime;
    public final long favoriteTime;

    private Object[] getObjects() {
        return new Object[]{this.aid, Long.valueOf(this.createTime), Long.valueOf(this.favoriteTime)};
    }

    public final MomentDiggData copy(String aid, long j, long j2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return new MomentDiggData(aid, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MomentDiggData) {
            return CheckNpe.checkEqual(((MomentDiggData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MomentDiggData:%s,%s,%s", getObjects());
    }

    public final String getAid() {
        return this.aid;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public final long getFavoriteTime() {
        return this.favoriteTime;
    }

    public MomentDiggData(String aid, long j, long j2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.aid = aid;
        this.createTime = j;
        this.favoriteTime = j2;
    }
}
