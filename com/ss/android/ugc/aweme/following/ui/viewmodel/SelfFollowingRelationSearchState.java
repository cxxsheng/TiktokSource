package com.ss.android.ugc.aweme.following.ui.viewmodel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class SelfFollowingRelationSearchState implements State {
    public final int searchState;
    public final long timeStamp;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.searchState), Long.valueOf(this.timeStamp)};
    }

    public final SelfFollowingRelationSearchState copy(int i, long j) {
        return new SelfFollowingRelationSearchState(i, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelfFollowingRelationSearchState) {
            return CheckNpe.checkEqual(((SelfFollowingRelationSearchState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SelfFollowingRelationSearchState:%s,%s", getObjects());
    }

    public final int getSearchState() {
        return this.searchState;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public SelfFollowingRelationSearchState() {
        this(0, 0L);
    }

    public SelfFollowingRelationSearchState(int i, long j) {
        this.searchState = i;
        this.timeStamp = j;
    }
}
