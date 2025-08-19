package com.ss.android.ugc.aweme.following.ui.viewmodel;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class SelfFollowerRelationSearchState implements State {
    public final int searchState;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.searchState)};
    }

    public final SelfFollowerRelationSearchState copy(int i) {
        return new SelfFollowerRelationSearchState(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelfFollowerRelationSearchState) {
            return CheckNpe.checkEqual(((SelfFollowerRelationSearchState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SelfFollowerRelationSearchState:%s", getObjects());
    }

    public final int getSearchState() {
        return this.searchState;
    }

    public SelfFollowerRelationSearchState() {
        this(0);
    }

    public SelfFollowerRelationSearchState(int i) {
        this.searchState = i;
    }
}
