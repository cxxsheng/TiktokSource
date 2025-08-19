package com.bytedance.caijing.sdk.infra.base.api.account;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AvoidRestartData {
    public final boolean avoidRestart;
    public final List<String> keepActivities;
    public final boolean keepTopActivity;
    public final boolean recreateMainActivity;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.avoidRestart), this.keepActivities, Boolean.valueOf(this.recreateMainActivity), Boolean.valueOf(this.keepTopActivity)};
    }

    public final AvoidRestartData copy(boolean z, List<String> keepActivities, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(keepActivities, "keepActivities");
        return new AvoidRestartData(z, keepActivities, z2, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AvoidRestartData) {
            return CheckNpe.checkEqual(((AvoidRestartData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AvoidRestartData:%s,%s,%s,%s", getObjects());
    }

    public final boolean getAvoidRestart() {
        return this.avoidRestart;
    }

    public final List<String> getKeepActivities() {
        return this.keepActivities;
    }

    public final boolean getKeepTopActivity() {
        return this.keepTopActivity;
    }

    public final boolean getRecreateMainActivity() {
        return this.recreateMainActivity;
    }

    public AvoidRestartData() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), false, false);
    }

    public AvoidRestartData(boolean z, List<String> keepActivities, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(keepActivities, "keepActivities");
        this.avoidRestart = z;
        this.keepActivities = keepActivities;
        this.recreateMainActivity = z2;
        this.keepTopActivity = z3;
    }
}
