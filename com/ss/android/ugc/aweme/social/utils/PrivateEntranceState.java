package com.ss.android.ugc.aweme.social.utils;

import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PrivateEntranceState implements State {
    public final PrivateTabViewModel.EntranceStatus entranceStatus;

    private Object[] getObjects() {
        return new Object[]{this.entranceStatus};
    }

    public final PrivateEntranceState copy(PrivateTabViewModel.EntranceStatus entranceStatus) {
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        return new PrivateEntranceState(entranceStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrivateEntranceState) {
            return CheckNpe.checkEqual(((PrivateEntranceState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrivateEntranceState:%s", getObjects());
    }

    public final PrivateTabViewModel.EntranceStatus getEntranceStatus() {
        return this.entranceStatus;
    }

    public PrivateEntranceState(PrivateTabViewModel.EntranceStatus entranceStatus) {
        Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
        this.entranceStatus = entranceStatus;
    }
}
