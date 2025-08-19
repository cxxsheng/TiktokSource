package com.ss.android.ugc.aweme.profile.model;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.profile.model.CollectTabViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectTabStatus implements State {
    public final CollectTabViewModel.CollectPosition collectPosition;

    private Object[] getObjects() {
        return new Object[]{this.collectPosition};
    }

    public final CollectTabStatus copy(CollectTabViewModel.CollectPosition collectPosition) {
        Intrinsics.checkNotNullParameter(collectPosition, "collectPosition");
        return new CollectTabStatus(collectPosition);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CollectTabStatus) {
            return CheckNpe.checkEqual(((CollectTabStatus) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CollectTabStatus:%s", getObjects());
    }

    public final CollectTabViewModel.CollectPosition getCollectPosition() {
        return this.collectPosition;
    }

    public CollectTabStatus(CollectTabViewModel.CollectPosition collectPosition) {
        Intrinsics.checkNotNullParameter(collectPosition, "collectPosition");
        this.collectPosition = collectPosition;
    }
}
