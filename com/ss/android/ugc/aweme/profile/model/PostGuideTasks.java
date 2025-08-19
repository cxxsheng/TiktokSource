package com.ss.android.ugc.aweme.profile.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class PostGuideTasks {
    public final int followCountFromRecommend;
    public final boolean isFollowTaskDone;
    public final boolean isProfileTaskDone;
    public final boolean isShootTaskDone;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.isFollowTaskDone), Boolean.valueOf(this.isShootTaskDone), Boolean.valueOf(this.isProfileTaskDone), Integer.valueOf(this.followCountFromRecommend)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PostGuideTasks) {
            return CheckNpe.checkEqual(((PostGuideTasks) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PostGuideTasks:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.followCountFromRecommend;
    }

    public final boolean LIZJ() {
        return this.isFollowTaskDone;
    }

    public final boolean LIZLLL() {
        return this.isProfileTaskDone;
    }

    public final boolean LJ() {
        return this.isShootTaskDone;
    }

    public final int LJFF() {
        return (this.isFollowTaskDone ? 1 : 0) + (this.isShootTaskDone ? 1 : 0) + (this.isProfileTaskDone ? 1 : 0);
    }
}
