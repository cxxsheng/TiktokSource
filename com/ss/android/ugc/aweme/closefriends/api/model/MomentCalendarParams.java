package com.ss.android.ugc.aweme.closefriends.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MomentCalendarParams {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final long LIZLLL;

    public MomentCalendarParams() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MomentCalendarParams)) {
            return false;
        }
        MomentCalendarParams momentCalendarParams = (MomentCalendarParams) obj;
        return this.LIZ == momentCalendarParams.LIZ && Intrinsics.areEqual(this.LIZIZ, momentCalendarParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, momentCalendarParams.LIZJ) && this.LIZLLL == momentCalendarParams.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = bool == null ? 0 : bool.hashCode();
        long j = this.LIZLLL;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentCalendarParams(isMomentCalendarUpload=");
        sb.append(this.LIZ);
        sb.append(", momentCalendarPicPath=");
        sb.append(this.LIZIZ);
        sb.append(", isCalendarRecheck=");
        sb.append(this.LIZJ);
        sb.append(", publishCalendarTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMomentCalendarPicPath() {
        return this.LIZIZ;
    }

    public final long getPublishCalendarTime() {
        return this.LIZLLL;
    }

    public final Boolean isCalendarRecheck() {
        return this.LIZJ;
    }

    public final boolean isMomentCalendarUpload() {
        return this.LIZ;
    }

    public MomentCalendarParams(int i) {
        this.LIZ = false;
        this.LIZIZ = "";
        this.LIZJ = null;
        this.LIZLLL = -1L;
    }
}
