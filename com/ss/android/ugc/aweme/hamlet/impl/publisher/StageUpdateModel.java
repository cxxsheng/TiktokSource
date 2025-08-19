package com.ss.android.ugc.aweme.hamlet.impl.publisher;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class StageUpdateModel implements Serializable {
    public final String stage;
    public final String state;

    public final Object[] LIZ() {
        return new Object[]{this.stage, this.state};
    }

    public final StageUpdateModel copy(String stage, String state) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        return new StageUpdateModel(stage, state);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StageUpdateModel) {
            return CheckNpe.checkEqual(((StageUpdateModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StageUpdateModel:%s,%s", LIZ());
    }

    public final String getStage() {
        return this.stage;
    }

    public final String getState() {
        return this.state;
    }

    public StageUpdateModel(String stage, String state) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        this.stage = stage;
        this.state = state;
    }
}
