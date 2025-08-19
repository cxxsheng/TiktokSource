package com.ss.android.ugc.aweme.closefriends.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentLandingParams {
    public final MomentTabState LIZ;
    public final boolean LIZIZ;
    public final MomentCalendarParams LIZJ;

    public MomentLandingParams() {
        this(null, false, null, 7, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MomentLandingParams) {
            return CheckNpe.checkEqual(((MomentLandingParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentLandingParams:%s,%s,%s", LIZ());
    }

    public final MomentTabState getDefaultTab() {
        return this.LIZ;
    }

    public final MomentCalendarParams getMomentCalendarParams() {
        return this.LIZJ;
    }

    public final boolean getNeedRememberLandingTab() {
        return this.LIZIZ;
    }

    public MomentLandingParams(MomentTabState defaultTab, boolean z, MomentCalendarParams momentCalendarParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        defaultTab = (i & 1) != 0 ? MomentTabState.NEW_MOMENT : defaultTab;
        z = (i & 2) != 0 ? false : z;
        momentCalendarParams = (i & 4) != 0 ? new MomentCalendarParams(0) : momentCalendarParams;
        Intrinsics.checkNotNullParameter(defaultTab, "defaultTab");
        Intrinsics.checkNotNullParameter(momentCalendarParams, "momentCalendarParams");
        this.LIZ = defaultTab;
        this.LIZIZ = z;
        this.LIZJ = momentCalendarParams;
    }
}
